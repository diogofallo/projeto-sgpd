package br.com.mfap.sgpd.cadastro.ciclo.action;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;
import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.cadastro.ciclo.facade.CicloFacade;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.Memoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.TipoMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.cadastro.ciclo.model.CicloSubmissao;
import br.com.mfap.sgpd.cadastro.ciclo.model.CoordenadorCiclo;
import br.com.mfap.sgpd.cadastro.ciclo.model.DespachoCiclo;
import br.com.mfap.sgpd.cadastro.ciclo.model.ProcessoCiclo;
import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpd;
import br.com.mfap.sgpd.prj.pessoa.facade.PrjPessoaFacade;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.util.ComparatorFactory;
import br.com.mfap.sgpd.util.Utilits;
import br.com.mfap.sgpd.util.Utilits.DateOrder;
import br.com.mfap.sgpd.web.monthfiled.MonthFieldAction;

@Stateful @Name("ciclo") @Scope(ScopeType.CONVERSATION)
public class CicloActionBean implements CicloAction {
	@In
	private FacesMessages facesMessages;
	
	@EJB
	private CicloFacade facade;
	
	@EJB
	private PrjPessoaFacade pessoaFacade;
	
	@SuppressWarnings("unused")
	@DataModel(value="cicloResultList")
	private List<Ciclo> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="cicloSelected") @DataModelSelection("cicloResultList")
	private Ciclo selected;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="fromCoordenadorCiclo")
	private String FromCoordenadorCiclo;

	@In(required=false, scope=ScopeType.CONVERSATION, value="pessoaSelected")
	private PrjPessoa pessoaSelected;
	
	@In(required=false, scope=ScopeType.CONVERSATION, value="participanteSelected")
	private ParticipanteSgpd participanteSelected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	private HashMap hmDate;
	private List<TipoMemoria> tipoMemoriaList;
	private List<CategoriaMemoria> categoriaMemoriaList;
	
	@In(required=false, scope=ScopeType.CONVERSATION, value="pessoaSelectedLov")
	@Out(required=false, scope=ScopeType.CONVERSATION, value="pessoaSelectedLov")
	private PrjPessoa pessoaLov;
	
	private java.util.Date dataDeCoordenador;
	private java.util.Date dataAteCoordenador;
	
	public CicloActionBean() {
		FromCoordenadorCiclo = "true";
		Date dataBase = new Date(System.currentTimeMillis());
		
		hmDate = new HashMap<String, Integer>();
		hmDate.put("base_month", MonthFieldAction.getMonthValue(dataBase));
		hmDate.put("base_year", MonthFieldAction.getYearValue(dataBase));
		
		//MonthFieldAction.populateHashMap(hmDate, "search", dataBase);
		
		hmFilter = new HashMap();
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public HashMap getHmDate() { return hmDate; }
	public void setHmDate(HashMap hmDate) { this.hmDate = hmDate; }
	
	public PrjPessoa getPessoaLov() { return pessoaLov; }
	
	public void setPessoaLov(PrjPessoa pessoaLov) { this.pessoaLov = pessoaLov; }
	
	public java.util.Date getDataDeCoordenador() { return dataDeCoordenador; }
	public void setDataDeCoordenador(java.util.Date dataDeCoordenador) { this.dataDeCoordenador = dataDeCoordenador; }

	public java.util.Date getDataAteCoordenador() { return dataAteCoordenador; }
	public void setDataAteCoordenador(java.util.Date dataAteCoordenador) { this.dataAteCoordenador = dataAteCoordenador; }

	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public void find() {
		String sigla = (String) hmFilter.get("sigla");
		
		resultList = facade.findBySigla(sigla);
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		
		MonthFieldAction.populateHashMap(hmDate, "inicio_rol", selected.getDataInicioRol());
		MonthFieldAction.populateHashMap(hmDate, "fim_rol", selected.getDataFimRol());
		MonthFieldAction.populateHashMap(hmDate, "inicio_prg", selected.getDataInicioOficialPrograma());
		MonthFieldAction.populateHashMap(hmDate, "fim_prg", selected.getDataFimOficialPrograma());
		
		if(selected.getCicloSubmissao() == null) {
			selected.setCicloSubmissao(new CicloSubmissao());
			selected.getCicloSubmissao().setCiclo(selected);
		}
		
		editable = false;
		return "cad-ciclo-edit";
	}
	
	private Double getPercTotal() {
		BigDecimal d = new BigDecimal(0);
		
		d = d.add(new BigDecimal(selected.getPercEE().toString()))
			.add(new BigDecimal(selected.getPercEPE().toString()))
			.add(new BigDecimal(selected.getPercFNDCT().toString()))
			.add(new BigDecimal(selected.getPercPD().toString()));
		
		return d.doubleValue();
	}
	
	/** Valida se os campos foram corretamente preenchidos.*/
	private boolean verify() {
		boolean valid = true;
		
		valid &= verifyPercentuals();
		valid &= verifyPrincipalDates();
		valid &= verifySubmissionDates();
		
		// se estamos criando um ciclo novo, garante que a sigla ainda não existe.
		if (selected.getId() == null && facade.isSiglaDisponivel(selected.getSigla())) {
			facesMessages.addFromResourceBundle(FacesMessage.SEVERITY_ERROR,
					"ciclo.edit.sigla_exists", selected.getSigla());
			valid = false;
		}
		
		return valid;
	}
	
	/** Testa se as datas da tela principal estão em ordem correta.*/
	private boolean verifyPrincipalDates() {
		Date InicioRol = MonthFieldAction.dateFromHashMap(hmDate, "inicio_rol");
		Date FimRol = (MonthFieldAction.dateFromHashMap(hmDate, "fim_rol"));
		Date InicioOficialPrograma = (MonthFieldAction.dateFromHashMap(hmDate, "inicio_prg"));
		Date FimOficialPrograma = (MonthFieldAction.dateFromHashMap(hmDate, "fim_prg"));

		boolean valid = true; 
		if (!Utilits.areDatesOrdered(DateOrder.CRESCENT, InicioRol, FimRol)) {
			facesMessages.addToControlFromResourceBundle("inicio_rol", 
					"default.edit.message.unordered_date", "de início e fim de apur. ROL");
			valid = false;
		}
		
		if (!Utilits.areDatesOrdered(DateOrder.CRESCENT, InicioOficialPrograma, FimOficialPrograma)) {
			facesMessages.addToControlFromResourceBundle("inicio_prg", 
					"default.edit.message.unordered_date", "de início e final oficial do programa");
			valid = false;
		}
		
		return valid;
	}
	
	/**Verifica se as datas do formulário, aba de processo, estão em ordem correta.*/
	private boolean verifySubmissionDates() {
		boolean valid = true;
		
		if (!Utilits.areDatesOrdered(DateOrder.CRESCENT, 
				selected.getProcessoCiclo().getDataPrimeiraSubmissao(),
				selected.getProcessoCiclo().getDataSegundaSubmissao(),
				selected.getDespachoCiclo().getData())) {
			facesMessages.addFromResourceBundle("default.edit.message.unordered_date", "das subimissões e despacho");
			valid = false;
		}

		return valid;
	}

	/** Verifica se os percentuais da tela principal estão ok.*/
	private boolean verifyPercentuals() {
		boolean valid = true;
		if(selected.getPercEE() == null || selected.getPercEE() > 1) {
			//selected.setPercEE(0.0);
			facesMessages.addToControlFromResourceBundle("perc_ee", "ciclo.edit.invalid_value");
			valid = false;
		}
		
		if(selected.getPercEPE() == null || selected.getPercEPE() > 1) {
			//selected.setPercEPE(0.0);
			facesMessages.addToControlFromResourceBundle("perc_epe", "ciclo.edit.invalid_value");
			valid = false;
		}
		
		if(selected.getPercFNDCT() == null || selected.getPercFNDCT() > 1) {
			//selected.setPercFNDCT(0.0);
			facesMessages.addToControlFromResourceBundle("perc_fndct", "ciclo.edit.invalid_value");
			valid = false;
		}
		
		if(selected.getPercPD() == null || selected.getPercPD() > 1) {
			//selected.setPercPD(0.0);
			facesMessages.addToControlFromResourceBundle("perc_pd", "ciclo.edit.invalid_value");
			valid = false;
		}
		
		if(getPercTotal() != 1) {
			facesMessages.addFromResourceBundle("ciclo.edit.wrong_percent");
			if(valid) {
				facesMessages.add("Atenção: Valores incorretos nos campos de percentual");
			}
			valid = false;
		}
		
		return valid;
	}
	
	public String test() {
		return "cad-ciclo-teste";
	}
	
	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public String add() {
		Integer mes = Integer.parseInt(hmDate.get("base_month").toString());
		Integer ano = Integer.parseInt(hmDate.get("base_year").toString());
		
		Date dataBase = MonthFieldAction.getDateValue(mes, ano);
		Calendar c = Calendar.getInstance();
		
		Number n = facade.countByDate(dataBase);
		if(n.intValue() == 0) {
			selected = new Ciclo();
			selected.setDataBase(dataBase);
			
			String s = ("" + ano).substring(2);
			String s1 = ("" + (ano + 1)).substring(2);
			String s2 = ("" + (ano - 1)).substring(2);
			
			selected.setSigla(mes <= 5 ? (s2 + "/" + s) : (s + "/" + s1));
			
			c.setTime(dataBase);
			c.add(Calendar.MONTH, -14);
			selected.setDataInicioRol(new Date(c.getTimeInMillis()));
			MonthFieldAction.populateHashMap(hmDate, "inicio_rol", new Date(c.getTimeInMillis()));
			
			c.setTime(dataBase);
			c.add(Calendar.MONTH, -3);
			selected.setDataFimRol(new Date(c.getTimeInMillis()));
			MonthFieldAction.populateHashMap(hmDate, "fim_rol", new Date(c.getTimeInMillis()));
			
			c.setTime(dataBase);
			c.add(Calendar.MONTH, 4);
			selected.setDataInicioOficialPrograma(new Date(c.getTimeInMillis()));
			MonthFieldAction.populateHashMap(hmDate, "inicio_prg", new Date(c.getTimeInMillis()));
			
			c.setTime(dataBase);
			c.add(Calendar.MONTH, 15);
			selected.setDataFimOficialPrograma(new Date(c.getTimeInMillis()));
			MonthFieldAction.populateHashMap(hmDate, "fim_prg", new Date(c.getTimeInMillis()));
			
			selected.setPercEE(0.0);
			selected.setPercEPE(0.0);
			selected.setPercFNDCT(0.0);
			selected.setPercPD(0.0);
			
			selected.setCoordenadorCicloList(new ArrayList<CoordenadorCiclo>());
			
			selected.setProcessoCiclo(new ProcessoCiclo());
			selected.getProcessoCiclo().setCiclo(selected);
			
			selected.setDespachoCiclo(new DespachoCiclo());
			selected.getDespachoCiclo().setCiclo(selected);
			
			selected.setCicloSubmissao(new CicloSubmissao());
			selected.getCicloSubmissao().setCiclo(selected);
			
			editable = true;
			return "cad-ciclo-edit";
		} else {
			facesMessages.addFromResourceBundle(FacesMessage.SEVERITY_ERROR, "ciclo.new.message.exists", hmDate.get("base_year"));
			
			editable = false;
			return "";
		}
	}
	
	public String edit() {
		MonthFieldAction.populateHashMap(hmDate, "inicio_rol", selected.getDataInicioRol());
		MonthFieldAction.populateHashMap(hmDate, "fim_rol", selected.getDataFimRol());
		MonthFieldAction.populateHashMap(hmDate, "inicio_prg", selected.getDataInicioOficialPrograma());
		MonthFieldAction.populateHashMap(hmDate, "fim_prg", selected.getDataFimOficialPrograma());
		
		if(selected.getCicloSubmissao() == null) {
			selected.setCicloSubmissao(new CicloSubmissao());
			selected.getCicloSubmissao().setCiclo(selected);
		}
		
		editable = true;
		return "cad-ciclo-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-ciclo-find";
	}
	
	@End
	public String cancel() {
		clearView();
		return "cad-ciclo-find";
	}
	
	public String save() throws Exception {
		selected.setDataInicioRol(MonthFieldAction.dateFromHashMap(hmDate, "inicio_rol"));
		selected.setDataFimRol(MonthFieldAction.dateFromHashMap(hmDate, "fim_rol"));
		selected.setDataInicioOficialPrograma(MonthFieldAction.dateFromHashMap(hmDate, "inicio_prg"));
		selected.setDataFimOficialPrograma(MonthFieldAction.dateFromHashMap(hmDate, "fim_prg"));
		
		if(verify()) {
			if(selected.getId() == null) {
				facade.insert(selected);
				facesMessages.addFromResourceBundle("default.edit.message.inserted");
			} else {
				facade.update(selected);
				facesMessages.addFromResourceBundle("default.edit.message.edited");
			}
		}
		
		return "";
	}
	
	/* Coordenador */
	public CoordenadorCiclo getCoordenador() {
		for(CoordenadorCiclo c : selected.getCoordenadorCicloList()) {
			if(c.getAtivo().equals("S")) {
				return c;
			}
		}
		
		return null;
	}
	
	public List<CoordenadorCiclo> getCoordenadorHistoricoList() {
		List<CoordenadorCiclo> l = new ArrayList<CoordenadorCiclo>();
		for(CoordenadorCiclo c : selected.getCoordenadorCicloList()) {
			if(c.getAtivo().equals("N")) {
				l.add(c);
			}
		}
		
		Collections.sort(l, ComparatorFactory.coordenadorCiclo());
		
		return l;
	}
	
	public String editCoordAtual() {
		return "ciclo-edit-coord";
	}
	
	public String backCoord() {
		return "cad-ciclo-edit";
	}
	
	public String changeCoord() {
		pessoaLov = null;
		dataDeCoordenador = null;
		dataAteCoordenador = null;
		return "ciclo-edit-alterar_coord_ativo";
	}
	
	/**
	 * Grava as alterações de coordenador.
	 */
	public String saveChangeCoord() {
		//se não escolheu nenhum coordenador, precisamos fazer algo.
		CoordenadorCiclo coord = getCoordenador();
		if(coord == null || coord.getId() != null) {
			if(coord != null) {
				coord.setAtivo("N");
			}
			
			coord = new CoordenadorCiclo();
			coord.setPessoa(pessoaLov);
			coord.setDataInicio(dataDeCoordenador);
			coord.setDataFim(dataAteCoordenador);
			coord.setAtivo("S");
			coord.setCiclo(selected);
			
			selected.getCoordenadorCicloList().add(coord);
		} else {
			coord.setPessoa(pessoaLov);
		}
		pessoaLov = null;
		//pessoaLov2 = null;
		return backCoord();
	}
	
	public void selectCoordenador(ActionEvent evt) {
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		Object id = param.getValue().toString();
		pessoaLov = pessoaFacade.findByPk(id);
	}
	/* End Coordenador */
	
	
	/* Memória */
	public List<TipoMemoria> getTipoMemoriaAll() {
		if(tipoMemoriaList == null)
			tipoMemoriaList = facade.findTipoMemoriaAll();
		
		return tipoMemoriaList;
	}
	
	public TipoMemoria getTipoMemoriaById(Integer id) {
		return facade.findTipoMemoriaByPk(id);
	}
	
	public List<CategoriaMemoria> getCategoriaMemoriaByTipo(TipoMemoria tipoMemoria) {
		return facade.findCategodiraMemoriaByTipo(tipoMemoria);
	}
	
	public List<CategoriaMemoria> getCategoriaMemoriaAll() {
		if(categoriaMemoriaList == null)
			categoriaMemoriaList = facade.findCategodiraMemoriaAll();
		
		return categoriaMemoriaList;
	}
	
	private List<Memoria> listMemoriaByTipo(TipoMemoria tipo) {
		List<Memoria> l = new ArrayList<Memoria>();
		
		if(selected.getMemoriaList() != null) {
			for(Memoria m : selected.getMemoriaList()) {
				if(m.getCategoriaMemoria().getTipoMemoria().getId().equals(tipo.getId())) {
					l.add(m);
				}
			}
		}
		
		Collections.sort(l, ComparatorFactory.memoria()); 
		return l;
	}
	
	public HashMap<Integer, List<Memoria>> getMemoriaByTipo() {
		HashMap<Integer, List<Memoria>> hm = new HashMap<Integer, List<Memoria>>();
		
		for(TipoMemoria tm : tipoMemoriaList) {
			hm.put(tm.getId(), listMemoriaByTipo(tm));
		}
		
		return hm;
	}
	
	/* End Memória */

	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}
	
	@Destroy @Remove
	public void destroy() { }
}
