package br.com.mfap.sgpd.acompanhamento.titularizacao.action;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.Factory;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.acompanhamento.titularizacao.facade.TitularizacaoFacade;
import br.com.mfap.sgpd.acompanhamento.titularizacao.model.PrjTituloCapacitacao;
import br.com.mfap.sgpd.acompanhamento.titularizacao.model.Titularizacao;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.beneficio.facade.PrjBeneficioFacade;
import br.com.mfap.sgpd.prj.beneficio.model.PrjBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjProjetoBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjTipoBeneficio;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateful @Name("titularizacao") @Scope(ScopeType.CONVERSATION)
public class TitularizacaoActionBean implements TitularizacaoAction {
	@EJB
	private TitularizacaoFacade facade;
	
	@EJB
	private PrjBeneficioFacade beneficioFacade;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	private boolean editable;
	
	@DataModel("titularizacaoResultList")
	private List<Titularizacao> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="titularizacaoSelected") @DataModelSelection("titularizacaoResultList")
	private Titularizacao selected;
	
	@In
	private FacesMessages facesMessages;
	
	private List<CicloProjeto> cicloProjetoList;
	private CicloProjeto cicloProjeto;
	private List<Mes> mesList;
	private Mes mesSelected;
	
	public TitularizacaoActionBean() {
		editable = true;
	}
	
	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public List<CicloProjeto> getCicloProjetoList() {
		if(cicloProjetoList == null) {
			cicloProjetoList = new ArrayList<CicloProjeto>();
			for(PrjCicloProjeto c : projeto.getCicloList()) {
				cicloProjetoList.add(c.getCicloProjeto());
			}
			
			cicloProjeto = cicloProjetoList.get(0);
		}
		
		return cicloProjetoList;
	}

	public CicloProjeto getCicloProjeto() { return cicloProjeto; }
	public void setCicloProjeto(CicloProjeto cicloProjeto) {
		if(this.cicloProjeto == null || (! this.cicloProjeto.equals(cicloProjeto))) {
			mesList = null;
			mesSelected = null;
			resultList = null;
		}
		
		this.cicloProjeto = cicloProjeto;
	}
	
	public Mes getMesSelected() { return mesSelected; }
	public void setMesSelected(Mes mesSelected) { this.mesSelected = mesSelected; }

	public List<Mes> getMesList() {
		if(mesList == null) {
			mesList = new ArrayList<Mes>();
			if(cicloProjeto != null) {
				Calendar c = Calendar.getInstance();
				SimpleDateFormat f = new SimpleDateFormat("MMMM/yyyy");
				String fim = f.format(cicloProjeto.getDataFim());
				int i = 0;
				do {
					c.setTime(cicloProjeto.getDataInicio());
					c.add(Calendar.MONTH, i);
					
					mesList.add(new Mes(i + 1, c.getTime(), f.format(c.getTime())));
					
					i++;
				} while(! fim.equals(f.format(c.getTime())));
			} 
		}
		
		return mesList; 
	}
	
	public HashMap getHmFilter() { return null; }
	public void setHmFilter(HashMap hmFilter) { }
	public void find() { }
	
	public String lancar() throws Exception {
		if(this.cicloProjeto == null || this.mesSelected == null) {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: E necessário escolher um ciclo e um mes antes de prosseguir");
			return "";
		} else {
			
			return "acomp-titularizacao-find";
		}
	}
	
	@Factory("titularizacaoResultList")
	public void refreshResultList() {
		resultList = facade.findByCiclo(getCicloProjeto().getPrjCicloProjeto());
		selected = null;
	}
	
	public boolean isEditable() {
		return editable;
	}
	
	public void setEditable(boolean editable) {
		this.editable = editable;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "acomp-titularizacao-edit";
	}
	
	public String add() {
		selected = new Titularizacao();
		selected.setPrjCicloProjeto(this.getCicloProjeto().getPrjCicloProjeto());
		//selected.setMes(this.getMesSelected().getNumero());
		
		editable = true;
		return "acomp-titularizacao-edit";
	}
	
	public String edit() {
		editable = true;
		return "acomp-titularizacao-edit";
	}
	
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		refreshResultList();
		
		return "acomp-titularizacao-find";
	}
	
	public String cancel() {
		refreshResultList();
		return "acomp-titularizacao-find";
	}
	
	public String save() throws Exception {
		if(selected.getId() == null) {
			facade.insert(selected);
			facesMessages.addFromResourceBundle("default.edit.message.inserted");
		} else {
			facade.update(selected);
			facesMessages.addFromResourceBundle("default.edit.message.edited");
		}
		
		refreshResultList();
		return "acomp-titularizacao-find";
	}


	@Remove @Destroy
	public void destroy() { }

	public String getEspecificacaoComplementar() {
		try {
			PrjBeneficio tipo = new PrjBeneficio(4);
			PrjProjetoBeneficio b = beneficioFacade.findProjetoBeneficio(tipo, projeto);
			
			return b.getComplemento();
		} catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
  //##############################################################################################################################
	
	public List<PrjTituloCapacitacao> getAllTitulo() {
		return facade.findAllTitulo();
	}
	
	public List<PrjPessoa> getAllParticipante() {
		if(projeto != null){
			return facade.findAllParticipante(projeto);
		}else {
			return null;
		}
	}
	
	public List<PrjEntidade> getAllEntidade() {
		return facade.findAllEntidade();
	}
	
  //##############################################################################################################################
}
