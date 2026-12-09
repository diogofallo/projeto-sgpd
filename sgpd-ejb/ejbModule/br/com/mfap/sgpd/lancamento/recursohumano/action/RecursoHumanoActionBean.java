package br.com.mfap.sgpd.lancamento.recursohumano.action;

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
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.Factory;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.Conversation;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.cadastro.classecontabil.facade.ClasseContabilFacade;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.lancamento.participanteprojeto.facade.ParticipanteProjetoFacade;
import br.com.mfap.sgpd.lancamento.recursohumano.facade.DistribuicaoRecursoHumanoFacade;
import br.com.mfap.sgpd.lancamento.recursohumano.model.DistribuicaoRecursoHumano;
import br.com.mfap.sgpd.prj.core.ativo.facade.PrjProjetoAtivoFacade;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;
import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoParticipante;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateful @Name("recursoHumano") @Scope(ScopeType.CONVERSATION)
public class RecursoHumanoActionBean implements RecursoHumanoAction {
	@EJB
	private DistribuicaoRecursoHumanoFacade facade;
	
	@EJB
	private ClasseContabilFacade classeContabilFacade;

	@EJB
	private ParticipanteProjetoFacade participanteProjetoFacade;
	
	@EJB
	private PrjProjetoAtivoFacade projetoAtivoFacade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo") @Out(scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	@DataModel("recursoHumanoResultList")
	private List<PrjProjetoParticipante> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="recursoHumanoSelected") @DataModelSelection("recursoHumanoResultList")
	private PrjProjetoParticipante selected;
	
	private boolean editable;
	
	private Double totalParticipantes;
	private Double totalSelectedByCiclo;
	
	private CicloProjeto cicloProjeto;
	private HashMap<Byte, String> hmLabelMes;
	
	private HashMap<CicloProjeto, List<DistribuicaoRecursoHumano>> hmDistribuicaoList;
	
	public PrjProjetoParticipante getSelected() { return selected; }
	public void setSelected(PrjProjetoParticipante selected) { this.selected = selected; }

	public boolean isEditable() { return editable; }
	
	public CicloProjeto getCicloProjeto() { return cicloProjeto; }
	public void setCicloProjeto(CicloProjeto cicloProjeto) {
		if(this.cicloProjeto == null || (! this.cicloProjeto.equals(cicloProjeto)))
			this.reset();
		
		this.cicloProjeto = cicloProjeto;
	}
	
	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	@Factory("recursoHumanoResultList")
	public void factory() {
		//resultList = participanteProjetoFacade.findProjetoParticipanteNotNullPessoa(projeto);
		resultList = participanteProjetoFacade.findProjetoParticipanteByProjetoAndFlag(projeto, null);
		
		if(projeto.getCicloList() != null && projeto.getCicloList().size() > 0) {
			if(projeto.getCicloList().get(0).getCicloProjeto() != null) {
				this.setCicloProjeto(projeto.getCicloList().get(0).getCicloProjeto());
			}
		}
		
		hmDistribuicaoList= null;
		this.reset();
	}

	public void select() { 
		hmDistribuicaoList = null;
		this.reset();
	}
	
	public String view() {
		editable = false;
		boolean allCiclos = true;
		
		for(PrjCicloProjeto c : projeto.getCicloList()) {
			if(c.getCicloProjeto() == null) {
				allCiclos = false;
				break;
			}
		}
		
		
		if(! allCiclos) {
			facesMessages.addFromResourceBundle(FacesMessage.SEVERITY_ERROR, "cicloprojeto.no_defined");
			return "";
		} else {
			return "cad-recursoshumanos-edit";
		}
	}
	
	public String edit() {
		editable = true;
		boolean allCiclos = true;
		
		for(PrjCicloProjeto c : projeto.getCicloList()) {
			if(c.getCicloProjeto() == null) {
				allCiclos = false;
				break;
			}
		}
		
		if(! allCiclos) {
			facesMessages.addFromResourceBundle(FacesMessage.SEVERITY_ERROR, "cicloprojeto.no_defined");
			return "";
		} else {
			
			return "cad-recursoshumanos-edit";
		}
	}
	
	@Destroy @Remove
	public void destroy() { }
	
	public void reset() {
		hmLabelMes = null;
		totalParticipantes = null;
		totalSelectedByCiclo = null;
	}
	
	// Exibicao
	public Double getTotalParticipantes() {
		if(totalParticipantes == null) {
			totalParticipantes = 0.0;
			for(PrjProjetoParticipante p : resultList) {
				totalParticipantes += p.getCustoTotal();
			}
		}
		
		return totalParticipantes;
	}

	// Metodos para os calculos
	public List<CicloProjeto> getCicloProjetoList() {
		List<CicloProjeto> l = new ArrayList<CicloProjeto>();
		for(PrjCicloProjeto c : projeto.getCicloList()) {
			l.add(c.getCicloProjeto());
		}
		
		return l;
	}
	
	public HashMap<Byte, String> getHmLabelMes() {
		if(hmLabelMes == null) {
			hmLabelMes = new HashMap<Byte, String>();
			Calendar c = Calendar.getInstance();
			SimpleDateFormat format = new SimpleDateFormat("MM/yyyy");
			
			for(int i=0; i<=11; i++) {
				c.setTime(cicloProjeto.getDataInicio());
				c.add(Calendar.MONTH, i);
				hmLabelMes.put((byte) (i + 1), format.format(c.getTime()));
			}
		}
		
		return hmLabelMes; 
	}

	// Distribuição
	public List<ClasseContabil> getClasseContabilList() {
		return classeContabilFacade.findByRubricaAndDescricao(null, selected.getRubricaMenor());
	}
	
	public List<DistribuicaoRecursoHumano> getDistribuicaoList() {
		if(hmDistribuicaoList == null) {
			hmDistribuicaoList = new HashMap<CicloProjeto, List<DistribuicaoRecursoHumano>>();
			
			for(PrjCicloProjeto pc : projeto.getCicloList()) {
				List<DistribuicaoRecursoHumano> l = new ArrayList<DistribuicaoRecursoHumano>();
				
				for(PrjProjetoEntidade e : projeto.getProjetoEntidadeList()) {
					DistribuicaoRecursoHumano d = facade.findByAk(e, selected, pc);
					if(d == null) {
						d = new DistribuicaoRecursoHumano();
						d.setParticipante(selected);
						d.setPrjCicloProjeto(pc);
						d.setProjetoEntidade(e);
					}
					
					l.add(d);
				}
				
				hmDistribuicaoList.put(pc.getCicloProjeto(), l);
			}
		}
		
		List<DistribuicaoRecursoHumano> l = hmDistribuicaoList.get(cicloProjeto);
		for(DistribuicaoRecursoHumano d : l) {
			if(! d.isBCusteadora()) {
				d.setValor(null);
				d.setClasseContabil(null);
			}
		}
		
		return l;
	}
	
	public double getTotalSelectedByCiclo() {
		if(totalSelectedByCiclo == null) {
			totalSelectedByCiclo = this.getTotalSelectedByCiclo(cicloProjeto);
		}
		
		return totalSelectedByCiclo;
	}
	
	private double getTotalSelectedByCiclo(CicloProjeto ciclo) {
		// buscando quantidade de meses em todos os ciclos
		double qtdeTodosCiclos = 0.0;
		if(selected.getDesembolsoParticipanteList() != null) {
			for(PrjProjetoDesembolsoParticipante d : selected.getDesembolsoParticipanteList()) {
				qtdeTodosCiclos += d.getQuantidade();
			}
		}
		
		// buscando quantidade de meses do ciclo selecionado
		double total = 0;
		double qtdeCiclo = 0;
		for(PrjEtapaProjeto e : ciclo.getPrjCicloProjeto().getEtapaList()) {
			for(PrjCronogramaFisico cf : e.getCronogramaFisicoList()) {
				for(PrjProjetoDesembolsoParticipante d : cf.getDesembolsoParticipanteList()) {
					if(d.getParticipante().equals(selected)) {
						qtdeCiclo += d.getQuantidade();
					}
				}
			}
			
			total = selected.getCustoTotal() / qtdeTodosCiclos * qtdeCiclo;
		}
		
		return total;
	}
	
	public double getTotalDistribuido() {
		return this.getTotalDistribuidoByCiclo(cicloProjeto);
	}
	
	private double getTotalDistribuidoByCiclo(CicloProjeto ciclo) {
		double d = 0.0;
		
		List<DistribuicaoRecursoHumano> distribuicaoList = hmDistribuicaoList.get(ciclo);
		if(distribuicaoList != null) {
			for(DistribuicaoRecursoHumano drh : distribuicaoList) {
				if(drh.isBCusteadora() && drh.getPrjCicloProjeto().equals(ciclo.getPrjCicloProjeto())) {
					d += (drh.getValor() == null ? 0.0 : drh.getValor());
				}
			}
		}
		
		return d;
	}
	
	public HashMap<Integer, Double> getHmTotalMes() {
		HashMap<Integer, Double> hmTotal = new HashMap<Integer, Double>();
		List<HashMap<PrjProjetoEntidade, Double>> l = getHmValorDistribuidoMesList();
		
		int i=0;
		for(HashMap<PrjProjetoEntidade, Double> hm : l) {
			double d = 0;
			for(PrjProjetoEntidade e : hm.keySet()) {
				d += hm.get(e) == null ? 0.0 : hm.get(e);
			}
			
			hmTotal.put(i, d);
			i++;
		}
		
		return hmTotal;
	}
	
	public List<HashMap<PrjProjetoEntidade, Double>> getHmValorDistribuidoMesList() {
		List<HashMap<PrjProjetoEntidade, Double>> l = new ArrayList<HashMap<PrjProjetoEntidade,Double>>();
			
		double total = 0;
		// Buscando a quantidade nos meses
		HashMap<Integer,Double> hm = new HashMap<Integer, Double>();
		for(int i=1; i<=12; i++) {
			if(selected.getDesembolsoParticipanteList() != null) {
				for(PrjProjetoDesembolsoParticipante d : selected.getDesembolsoParticipanteList()) {
					if(d.getCronogramaFisico().getMes().equals(i)) {
						if(d.getCronogramaFisico().getEtapa().getCiclo().getCicloProjeto().equals(cicloProjeto)) {
							if (hm.get(i) != null)
								hm.put(i, hm.get(i) + d.getQuantidade());
							else
								hm.put(i, d.getQuantidade());
							total += d.getQuantidade();
						}
					}
				}
			}
		}
		
		for(int i=1; i<=12; i++) {
			Double qtde = hm.get(i);
			
			HashMap<PrjProjetoEntidade, Double> hmAdd = new HashMap<PrjProjetoEntidade, Double>();
			List<DistribuicaoRecursoHumano> distribuicaoList = this.getDistribuicaoList();
			
			for(DistribuicaoRecursoHumano d : distribuicaoList) {
				if(qtde == null) {
					hmAdd.put(d.getProjetoEntidade(), 0.0);
				} else {
					Double valor = d.getValor() == null ? 0.0 : d.getValor();
					hmAdd.put(d.getProjetoEntidade(), valor / total * qtde);
				}
			}
			
			l.add(hmAdd);
		}
		
		return l;
	}
	
	// Save e Cancel
	public String save() throws Exception {
		for(CicloProjeto c : hmDistribuicaoList.keySet()) {
			boolean verificar = false;
			
			List<DistribuicaoRecursoHumano> l = hmDistribuicaoList.get(c);
			for(DistribuicaoRecursoHumano d : l) {
				if(d.isBCusteadora()) {
					verificar = true;
					break;
				}
			}
			
			if(verificar) {
				double tSelected = this.getTotalSelectedByCiclo(c);
				double tDistribuido = this.getTotalDistribuidoByCiclo(c);
				
				if(tDistribuido != tSelected) {
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "Os valores estão distribuidos de forma incorreta no ciclo: " + c.getCiclo().getSigla());
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "Total distribuido: {0, number, currency}", tDistribuido);
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "Total a distribuir: {0, number, currency}", tSelected);
					cicloProjeto = c;
					return "";
				}
				
				for(DistribuicaoRecursoHumano d : l) {
					if(d.isBCusteadora()) {
						if(d.getValor() == null || d.getValor() <= 0) {
							facesMessages.add(FacesMessage.SEVERITY_ERROR, "A entidade " + d.getProjetoEntidade().getEntidade().getSigla() + " é custeadora e não possui valor distribuido");
							return "";
						}
						
						if(d.getClasseContabil() == null) {
							facesMessages.add(FacesMessage.SEVERITY_ERROR, "Não foi definido a classe contabil para o lançamento da entidade " + d.getProjetoEntidade().getEntidade().getSigla());
							return "";
						}
						
					} else {
						d.setValor(null);
						d.setClasseContabil(null);						
					}
				}
			}
		}
		
		for(CicloProjeto c : hmDistribuicaoList.keySet()) {
			List<DistribuicaoRecursoHumano> l = hmDistribuicaoList.get(c);
			for(DistribuicaoRecursoHumano d : l) {
				if(! d.isBCusteadora()) {
					d.setValor(null);
				}
				
				if(d.getId() == null) {
					facade.insert(d);
				} else {
					facade.update(d);
				}
			}
		}
		
		facesMessages.addFromResourceBundle("default.edit.message.inserted");
		Conversation.instance().end();
		
		return cancel();
	}
	
	@End
	public String cancel() throws Exception {
		projeto = projetoAtivoFacade.findByPk(projeto.getId());
		
		selected = null;
		return "cad-recursoshumanos-find";
	}
}
