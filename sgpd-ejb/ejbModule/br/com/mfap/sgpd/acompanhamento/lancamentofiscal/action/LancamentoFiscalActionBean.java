package br.com.mfap.sgpd.acompanhamento.lancamentofiscal.action;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;
import javax.persistence.EntityManager;

import org.jboss.seam.Component;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Conversation;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.action.LancamentoEconomicoAction;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoFisico;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoHumano;
import br.com.mfap.sgpd.acompanhamento.lancamentofiscal.facade.LancamentoFiscalFacade;
import br.com.mfap.sgpd.acompanhamento.lancamentofiscal.model.LancamentoFiscal;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.cadastro.rubricaaneel.facade.RubricaAneelFacade;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
 
@Stateful @Name("lancamentoFiscal") @Scope(ScopeType.CONVERSATION)
public class LancamentoFiscalActionBean implements LancamentoFiscalAction {
	@EJB
	private LancamentoFiscalFacade facade;
	
	@EJB
	private RubricaAneelFacade rubricaAneelFacade;
	
	@In(create=true)
	private LancamentoEconomicoAction lancamentoEconomico;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	@In
	private FacesMessages facesMessages;
	
	private List<CicloProjeto> cicloProjetoList;
	private CicloProjeto cicloProjeto;
	private List<Mes> mesList;
	private Mes mesSelected;
	
	private List<LancamentoFiscal> lancamentoFiscaList;
	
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
	
	public List<LancamentoFiscal> getLancamentoFiscaList() { return lancamentoFiscaList; }
	
	private double getCalculo(String nome) {
		double d = 0.0;
		
		for(LancamentoFiscal lf : lancamentoFiscaList) {
			if(nome.equals("previsto")) 
				d += lf.getValorPrevisto() == null ? 0.0 : lf.getValorPrevisto();
			if(nome.equals("realizado")) 
				d += lf.getValorRealizado() == null ? 0.0 : lf.getValorRealizado();
			if(nome.equals("aprovado")) 
				d += lf.getValorAprovado() == null ? 0.0 : lf.getValorAprovado();
			if(nome.equals("aprov-real")) {
				double d1 = lf.getValorAprovado() == null ? 0.0 : lf.getValorAprovado();
				double d2 = lf.getValorRealizado() == null ? 0.0 : lf.getValorRealizado();
				d += d1 - d2;
			}
			if(nome.equals("aprov-prev")) {
				double d1 = lf.getValorAprovado() == null ? 0.0 : lf.getValorAprovado();
				double d2 = lf.getValorPrevisto() == null ? 0.0 : lf.getValorPrevisto();
				d += d1 - d2;
			}
		}
		
		return d;
	}
	
	public double getTotalPrevisto() {
		return getCalculo("previsto");
	}
	
	public double getTotalRealizado() {
		return getCalculo("realizado");
	}
	
	public double getTotalAprovado() {
		return getCalculo("aprovado");
	}
	
	public double getTotalAprovReal() {
		return getCalculo("aprov-real");
	}
	
	public double getTotalAprovPrev() {
		return getCalculo("aprov-prev");
	}

	@Remove @Destroy
	public void destroy() { }
	
	public String lancar() throws Exception {
		if(this.cicloProjeto == null || this.mesSelected == null) {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: E necessário escolher um ciclo e um mes antes de prossegui");
			return "";
		} else {
			lancamentoFiscaList = new ArrayList<LancamentoFiscal>();
			HashMap<PrjRubricaMenor, LancamentoFiscal> hm = new HashMap<PrjRubricaMenor, LancamentoFiscal>();
			
			lancamentoEconomico.setCicloProjeto(cicloProjeto);
			lancamentoEconomico.setMesSelected(mesSelected);

			// se a action retorna "", é porque "Existem diferenças na distribuição dos recursos..."
			if ("".equals(lancamentoEconomico.lancar())) {
				return "";
			}
				
			List<LancamentoRecursoHumano> l = lancamentoEconomico.getRecursoHumanoDiretoList();
			for(LancamentoRecursoHumano lrh : l) {
				PrjRubricaMenor r = lrh.getRecursoHumano().getRubricaMenor();
				if(r == null) { // Participantes Adicionais
					r = rubricaAneelFacade.findByPk(98);
				}
				LancamentoFiscal lanc = hm.get(r);
				if(lanc == null) {
					lanc = facade.findLancamentoFiscal(r, cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero());
					if(lanc == null) {
						lanc = new LancamentoFiscal();
						lanc.setRubricaMenor(r);
						lanc.setPrjCicloProjeto(cicloProjeto.getPrjCicloProjeto());
						lanc.setMes(mesSelected.getNumero());
						lanc.setValorPrevisto(0.0);
						lanc.setValorRealizado(0.0);
						lanc.setValorAprovado(0.0);
					}
					
					hm.put(r, lanc);
				}
				lanc.setValorPrevisto((lanc.getValorPrevisto() == null ? 0.0 : lanc.getValorPrevisto()) + (lrh.getValorLancar() == null ? 0.0 : lrh.getValorLancar()));
				lanc.setValorRealizado((lanc.getValorRealizado() == null ? 0.0 : lanc.getValorRealizado()) + (lrh.getValor() == null ? 0.0 : lrh.getValor()));
			}
			
			l = lancamentoEconomico.getRecursoHumanoTerceiroList();
			for(LancamentoRecursoHumano lrh : l) {
				PrjRubricaMenor r = lrh.getRecursoHumano().getRubricaMenor();
				if(r == null) { // Participantes Adicionais
					r = rubricaAneelFacade.findByPk(99);
				}
				LancamentoFiscal lanc = hm.get(r);
				if(lanc == null) {
					lanc = facade.findLancamentoFiscal(r, cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero());
					if(lanc == null) {
						lanc = new LancamentoFiscal();
						lanc.setRubricaMenor(r);
						lanc.setPrjCicloProjeto(cicloProjeto.getPrjCicloProjeto());
						lanc.setMes(mesSelected.getNumero());
						lanc.setValorPrevisto(0.0);
						lanc.setValorRealizado(0.0);
						lanc.setValorAprovado(0.0);
					}
					
					hm.put(r, lanc);
				}
				lanc.setValorPrevisto((lanc.getValorPrevisto() == null ? 0.0 : lanc.getValorPrevisto()) + (lrh.getValorLancar() == null ? 0.0 : lrh.getValorLancar()));
				lanc.setValorRealizado((lanc.getValorRealizado() == null ? 0.0 : lanc.getValorRealizado()) + (lrh.getValor() == null ? 0.0 : lrh.getValor()));
			}
			
			List<LancamentoRecursoFisico> l2 = lancamentoEconomico.getRecursoFisicoDiretoList();
			for(LancamentoRecursoFisico lrf : l2) {
				LancamentoFiscal lanc = hm.get(lrf.getRecursoFisico().getRubricaMenor());
				if(lanc == null) {
					lanc = facade.findLancamentoFiscal(lrf.getRecursoFisico().getRubricaMenor(), cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero());
					if(lanc == null) {
						lanc = new LancamentoFiscal();
						lanc.setRubricaMenor(lrf.getRecursoFisico().getRubricaMenor());
						lanc.setPrjCicloProjeto(cicloProjeto.getPrjCicloProjeto());
						lanc.setMes(mesSelected.getNumero());
						lanc.setValorPrevisto(0.0);
						lanc.setValorRealizado(0.0);
						lanc.setValorAprovado(0.0);
					}
					
					hm.put(lrf.getRecursoFisico().getRubricaMenor(), lanc);
				}
				lanc.setValorPrevisto((lanc.getValorPrevisto() == null ? 0.0 : lanc.getValorPrevisto()) + (lrf.getValorLancar() == null ? 0.0 : lrf.getValorLancar()));
				lanc.setValorRealizado((lanc.getValorRealizado() == null ? 0.0 : lanc.getValorRealizado()) + (lrf.getValor() == null ? 0.0 : lrf.getValor()));
			}
			
			l2 = lancamentoEconomico.getRecursoFisicoTerceiroList();
			for(LancamentoRecursoFisico lrf : l2) {
				LancamentoFiscal lanc = hm.get(lrf.getRecursoFisico().getRubricaMenor());
				if(lanc == null) {
					lanc = facade.findLancamentoFiscal(lrf.getRecursoFisico().getRubricaMenor(), cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero());
					if(lanc == null) {
						lanc = new LancamentoFiscal();
						lanc.setRubricaMenor(lrf.getRecursoFisico().getRubricaMenor());
						lanc.setPrjCicloProjeto(cicloProjeto.getPrjCicloProjeto());
						lanc.setMes(mesSelected.getNumero());
						lanc.setValorPrevisto(0.0);
						lanc.setValorRealizado(0.0);
						lanc.setValorAprovado(0.0);
					}
					
					hm.put(lrf.getRecursoFisico().getRubricaMenor(), lanc);
				}
				lanc.setValorPrevisto((lanc.getValorPrevisto() == null ? 0.0 : lanc.getValorPrevisto()) + (lrf.getValorLancar() == null ? 0.0 : lrf.getValorLancar()));
				lanc.setValorRealizado((lanc.getValorRealizado() == null ? 0.0 : lanc.getValorRealizado()) + (lrf.getValor() == null ? 0.0 : lrf.getValor()));
			}
			
			for(PrjRubricaMenor r : hm.keySet()) {
				lancamentoFiscaList.add(hm.get(r));
			}
			
			return "acomp-lanc_fiscal-edit";
		}
	}
	
	// Save e Cancel
	@End //Adicionado em 06/01/2009
	public String save() throws Exception {
		for(LancamentoFiscal lf : lancamentoFiscaList) {
			if(lf.getId() == null) {
				facade.insert(lf);
			} else {
				facade.update(lf);
			}
		}
		facesMessages.add(FacesMessage.SEVERITY_INFO, "Dados alterados com sucesso");
		((EntityManager) Component.getInstance("em")).flush();
		//return ""; 
		return cancel(); // Modificado em 06/01/2009
	}

	@End
	public String cancel() throws Exception {
		//(beforeRedirect=true)
		//this.reset();
		((EntityManager) Component.getInstance("em")).flush();		
		return "acomp-lanc_fiscal-find";
	}
	
}
