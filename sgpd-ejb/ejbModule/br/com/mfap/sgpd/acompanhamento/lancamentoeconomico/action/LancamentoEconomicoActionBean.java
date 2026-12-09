package br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.action;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Date;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;
import javax.faces.model.SelectItem;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Conversation;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.facade.LancamentoEconomicoFacade;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.DadosRecursoProprio;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.DadosRecursoTerceiro;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoFisico;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoHumano;
import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.cadastro.classecontabil.facade.ClasseContabilFacade;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.cadastro.rubricaaneel.facade.RubricaAneelFacade;
import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisico;
import br.com.mfap.sgpd.lancamento.recursohumano.model.DistribuicaoRecursoHumano;
import br.com.mfap.sgpd.lancamento.resumo.ResumoLancamento;
import br.com.mfap.sgpd.lancamento.resumo.facade.ResumoFacade;
import br.com.mfap.sgpd.prj.core.ativo.facade.PrjProjetoAtivoFacade;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjValorRubricaCicloEntidade;
import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoParticipante;
import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoRecurso;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
 
@Stateful @Name("lancamentoEconomico") @Scope(ScopeType.CONVERSATION)
public class LancamentoEconomicoActionBean implements LancamentoEconomicoAction {
	@EJB
	private LancamentoEconomicoFacade facade;
	
	@EJB
	private ClasseContabilFacade classeContabilFacade;
	
	@EJB
	private ResumoFacade resumoFacade;

	@EJB
	private RubricaAneelFacade rubricaAneelFacade;

	@EJB
	private RubricaAneelFacade rubricaFacade;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo") @Out(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	@In
	private FacesMessages facesMessages;
	
	private List<CicloProjeto> cicloProjetoList;
	private CicloProjeto cicloProjeto;
	private List<Mes> mesList;
	private Mes mesSelected;
	
	private List<LancamentoRecursoHumano> recursoHumanoDiretoList;
	private List<LancamentoRecursoHumano> recursoHumanoTerceiroList;
	
	private List<LancamentoRecursoFisico> recursoFisicoDiretoList;
	private List<LancamentoRecursoFisico> recursoFisicoTerceiroList;
	
	private Map<PrjRubricaMenor, List<SelectItem>> hmCCRubricaProprio;
	private Map<PrjRubricaMenor, List<SelectItem>> hmCCRubricaTerceiro;
	
	private List<SelectItem> centroCustoList;
	private List<SelectItem> ordemList;
	private List<SelectItem> rubricaMenorList;
	
	//********************************************************************************************************
	private boolean exibeDiferenca;
	public boolean isExibeDiferenca() { return exibeDiferenca; }

	private boolean ExisteDiferenca() throws Exception {
		boolean lDiferenca = false;
		double totalPrj;
		double totalSgpd;
		List<ResumoLancamento> resumoList = new ArrayList<ResumoLancamento>();
		for(PrjProjetoEntidade e : projeto.getProjetoEntidadeList()) {
			totalPrj = 0;
			totalSgpd = 0;						
			for(PrjRubricaAneel rubricaAneel : rubricaAneelFacade.findAllRubricaAneel()) {
				PrjValorRubricaCicloEntidade vlr = resumoFacade.findValorRubricaCicloEntidade(rubricaAneel, e, cicloProjeto.getPrjCicloProjeto());				
				Double d = 0.0;
				if(rubricaAneel.getId().equals(1)) {
					d = resumoFacade.getValorDistribuicaoHumano(e, cicloProjeto.getPrjCicloProjeto());
				} else {
					d = resumoFacade.getValorDistribuicaoFisico(e, cicloProjeto.getPrjCicloProjeto(), rubricaAneel);
				}
				totalPrj += vlr == null ? 0.0 : vlr.getTotal();
				totalSgpd += d == null ? 0.0 : d;
			}
			resumoList.add(new ResumoLancamento(e, totalPrj, totalSgpd));			
		}
		for(ResumoLancamento r : resumoList) {
			totalSgpd = new BigDecimal(r.getValorSgpd()).setScale(2, BigDecimal.ROUND_HALF_DOWN).doubleValue();
			totalPrj = new BigDecimal(r.getValorPrj()).setScale(2, BigDecimal.ROUND_HALF_DOWN).doubleValue();
			if(totalPrj - totalSgpd != 0) {
				lDiferenca = true; //Existe diferenca
				break;
			}
		}		
		resumoList.clear();
		resumoList = null;
		return lDiferenca;
	}
//********************************************************************************************************
	
	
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
	
	public List<LancamentoRecursoHumano> getRecursoHumanoDiretoList() { return recursoHumanoDiretoList; }
	public List<LancamentoRecursoHumano> getRecursoHumanoTerceiroList() { return recursoHumanoTerceiroList; }
	
	public List<LancamentoRecursoFisico> getRecursoFisicoDiretoList() { return recursoFisicoDiretoList; }
	public List<LancamentoRecursoFisico> getRecursoFisicoTerceiroList() { return recursoFisicoTerceiroList; }
	
	public List<SelectItem> getCentroCustoList() {
		if(centroCustoList == null) {
			centroCustoList = new ArrayList<SelectItem>();
			centroCustoList.add(new SelectItem(cicloProjeto.getCcd(), cicloProjeto.getCcd().getNumero()));
			centroCustoList.add(new SelectItem(cicloProjeto.getCci(), cicloProjeto.getCci().getNumero()));
		}
		/*Calendar cal = Calendar.getInstance();
		SimpleDateFormat f = new SimpleDateFormat("dd/MMMM/yyyy hh:mm:ss");
		String fim = f.format(cal.getTime());
		
		facesMessages.add("DATA: " + fim + " CentroCusto: ");*/
		return centroCustoList;
	}
	
	public List<SelectItem> getOrdemList() {
		if(ordemList == null) {
			ordemList = new ArrayList<SelectItem>();
			ordemList.add(new SelectItem(cicloProjeto.getOds(), cicloProjeto.getOds().getNumero()));
			ordemList.add(new SelectItem(cicloProjeto.getOdi(), cicloProjeto.getOdi().getNumero()));
		}
		
		return ordemList;
	}
	
	public List<SelectItem> getRubricaMenorList() {
		if(rubricaMenorList == null) {
			rubricaMenorList = new ArrayList<SelectItem>();
			for(PrjRubricaMenor r : rubricaFacade.findRubricaByTipo("M")) {
				rubricaMenorList.add(new SelectItem(r, r.getDescricao()));
			}
		}
		
		return rubricaMenorList;
	}

	@Remove @Destroy
	public void destroy() { }
	
	public String diferencaOk() throws Exception {
		exibeDiferenca = false;
		return "lanc-resumo-find";
	}
	public String diferencaCancelar() throws Exception {
		exibeDiferenca = false;
		return "";
	}
	public String diferencaHumano() throws Exception {
		exibeDiferenca = false;
		return "cad-recursoshumanos-find";
	}
	public String diferencaFisico() throws Exception {
		exibeDiferenca = false;
		return "cad-recursosfisicos-find";
	}
	
	public String lancar() throws Exception {
		if(this.cicloProjeto == null || this.mesSelected == null) {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: E necessário escolher um ciclo e um mes antes de prosseguir");
			return "";
		} else {
			if (ExisteDiferenca()) {
				exibeDiferenca = true;
				//facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: Existem diferenças na distribuição dos recursos, impossível continuar");
				return "";				
			} else {
				exibeDiferenca = false;
			}
			
			hmCCRubricaProprio = null;
			hmCCRubricaTerceiro = null;
			centroCustoList = null;
			ordemList = null;
			rubricaMenorList = null;
			
			// Recurso Humano
			recursoHumanoDiretoList = new ArrayList<LancamentoRecursoHumano>();
			recursoHumanoTerceiroList = new ArrayList<LancamentoRecursoHumano>();
			
			for(PrjProjetoParticipante participante : projeto.getProjetoParticipanteList()) {
				for(PrjProjetoEntidade entidade : projeto.getProjetoEntidadeList()) {
					if(entidade.getEntidade().equals(participante.getEntidadeEmpregadora())) {
						LancamentoRecursoHumano lanc = facade.findLancamentoRecursoHumano(participante, cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero());
						if(lanc == null) {
							lanc = new LancamentoRecursoHumano(participante, cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero());
							//lanc.setOrdem(cicloProjeto.getOds());
							//lanc.setCentroCusto(cicloProjeto.getCcd());
						}
						lanc.setValorLancar(this.getValorRecursoHumanoMes(participante, cicloProjeto, mesSelected.getNumero()));
						
						if(entidade.getBProponente()) {
							recursoHumanoDiretoList.add(lanc);
						} else {
							recursoHumanoTerceiroList.add(lanc);
						}
						
						break;
					}
				}
			}
			
			// Recurso Fisico
			recursoFisicoDiretoList = new ArrayList<LancamentoRecursoFisico>();
			recursoFisicoTerceiroList = new ArrayList<LancamentoRecursoFisico>();
			
			// Direto
			DadosRecursoProprio drp;
			for(PrjProjetoRecurso recurso : projeto.getProjetoRecursoList()) {
				LancamentoRecursoFisico lanc = facade.findLancamentoRecursoFisico(recurso, cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero(), LancamentoEconomicoFacade.FISICO_DIRETO);
				if(lanc == null) {
					lanc = new LancamentoRecursoFisico(recurso, cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero(), LancamentoEconomicoFacade.FISICO_DIRETO);
					//lanc.setOrdem(cicloProjeto.getOds());
					//lanc.setCentroCusto(cicloProjeto.getCcd());
				}
				lanc.setValorLancar(this.getValorRecursoFisicoMes(recurso, mesSelected.getNumero(), true));
				
				/*ClasseContabil cc = findClasseContabilByRecurso(recurso, true);
				if(lanc.getClasseContabil() == null && cc != null && lanc.getValorLancar() != null && lanc.getValorLancar() > 0.0) {
					lanc.setClasseContabil(cc);
				}*/
				
				drp = getDadosRecursoProprio(cicloProjeto.getPrjCicloProjeto(),recurso);				
				lanc.setClasseContabilPadrao(drp.getClasseContabil());
				lanc.setRubricaMenorPadrao(drp.getRubrica());
				lanc.setOrdemPadrao(drp.getOrdem());
				lanc.setCentroCustoPadrao(drp.getCentroCusto());
				
				recursoFisicoDiretoList.add(lanc);
			}
			
			// Terceiro
			DadosRecursoTerceiro drt;
			for(PrjProjetoRecurso recurso : projeto.getProjetoRecursoList()) {
				LancamentoRecursoFisico lanc = facade.findLancamentoRecursoFisico(recurso, cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero(), LancamentoEconomicoFacade.FISICO_TERCEIRO);
				if(lanc == null) {
					lanc = new LancamentoRecursoFisico(recurso, cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero(), LancamentoEconomicoFacade.FISICO_TERCEIRO);
					//lanc.setOrdem(cicloProjeto.getOds());
					//lanc.setCentroCusto(cicloProjeto.getCcd());
				}
				lanc.setValorLancar(this.getValorRecursoFisicoMes(recurso, mesSelected.getNumero(), false));
				
				/*ClasseContabil cc = findClasseContabilByRecurso(recurso, false);
				if(lanc.getClasseContabil() == null && cc != null && lanc.getValorLancar() != null && lanc.getValorLancar() > 0.0) {
					lanc.setClasseContabil(cc);
				}*/
				
				drt = getDadosRecursoTerceiro(cicloProjeto.getPrjCicloProjeto(),recurso);				
				lanc.setClasseContabilPadrao(drt.getClasseContabil());
				lanc.setRubricaMenorPadrao(drt.getRubrica());
				lanc.setOrdemPadrao(drt.getOrdem());
				lanc.setCentroCustoPadrao(drt.getCentroCusto());
				
				recursoFisicoTerceiroList.add(lanc);
			}
			
			return "acomp-lanc_economico-edit";
		}
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	public DadosRecursoProprio getDadosRecursoProprio(PrjCicloProjeto prjCicloProjeto, PrjProjetoRecurso recursoFisico) {
		if (prjCicloProjeto == null) return(null);
		if (recursoFisico == null) return(null);		
		EntityManager em = getEM();
		String sSQL = "Select d.ID as Recurso,                               " +
                      "       (Select f2.ID                                  " +
	    	          "        From   Classe_Contabil f2                     " +
	    	          "        Where  rownum<=1 and                          " +
	    	          "               f2.id_aplicacao = 1 and                " +
	    	          "               d.id_rubrica_menor =                   " +
	    	          "              f2.id_rubrica_menor) as ClasseContabil, " + 
					  "       d.id_rubrica_menor as Rubrica,                 " +
		              "       e.ID as Ordem, c.ID as CentroCusto             " +
		              "From   prj_ciclo_projeto a,                           " +
		              "       ciclo_projeto b,                               " +
		              "       centro_custo c,                                " +
		              "       prj_projeto_recurso d,                         " +
		              "       ordem e                                        " +
		              "Where  a.ID = b.id_prj_ciclo_projeto and              " +
		              "       b.id_centro_custo_investimento = c.id and      " +
		              "       b.id_ordem_investimento = e.id and             " +
		              "       d.id_tipo_centro_custo = 1 and                 " +
		              "       a.ID = " + prjCicloProjeto.getId().toString() + " and /* Prj_Ciclo_Projeto */ " +
		              "       d.ID = " + recursoFisico.getId().toString() + "     /* prj_projeto_recurso */ " +
		              "UNION                                                 " +
		              "Select d.ID as Recurso,                               " +
                      "       (Select f2.ID                                  " +
	    	          "        From   Classe_Contabil f2                     " +
	    	          "        Where  rownum<=1 and                          " +
	    	          "               f2.id_aplicacao = 1 and                " +
	    	          "               d.id_rubrica_menor =                   " +
	    	          "              f2.id_rubrica_menor) as ClasseContabil, " + 
		              "       d.id_rubrica_menor as Rubrica,                 " +
		              "       e.ID as Ordem, c.ID as CentroCusto             " +
		              "From   prj_ciclo_projeto a,                           " +
		              "       ciclo_projeto b,                               " +
		              "       centro_custo c,                                " +
		              "       prj_projeto_recurso d,                         " +
		              "       ordem e                                        " +
		              "Where  a.ID = b.id_prj_ciclo_projeto and              " +
		              "       b.id_centro_custo_despesa = c.id and           " +
		              "       b.id_ordem_despesa = e.id and                  " + 
		              "       d.id_tipo_centro_custo = 2 and                 " +
		              "       a.ID = " + prjCicloProjeto.getId().toString() + " and /* Prj_Ciclo_Projeto */ " +
		              "       d.ID = " + recursoFisico.getId().toString() + "     /* prj_projeto_recurso */ ";
			Query q = em.createNativeQuery(sSQL, DadosRecursoProprio.class);
		List<DadosRecursoProprio> l = q.getResultList();
		if (l.size()>0) return (l.get(0));
		else return (null);
    }
	public DadosRecursoTerceiro getDadosRecursoTerceiro(PrjCicloProjeto prjCicloProjeto, PrjProjetoRecurso recursoFisico) {
		if (prjCicloProjeto == null) return(null);
		if (recursoFisico == null) return(null);		
		EntityManager em = getEM();
		String sSQL = "Select d.ID as Recurso,                               " +
                      "       (Select f2.ID                                  " +
	    	          "        From   Classe_Contabil f2                     " +
	    	          "        Where  rownum<=1 and                          " +
	    	          "               f2.id_aplicacao = 2 and                " +
	    	          "               d.id_rubrica_menor =                   " +
	    	          "              f2.id_rubrica_menor) as ClasseContabil, " + 
					  "       d.id_rubrica_menor as Rubrica,                 " +
		              "       e.ID as Ordem, c.ID as CentroCusto             " +
		              "From   prj_ciclo_projeto a,                           " +
		              "       ciclo_projeto b,                               " +
		              "       centro_custo c,                                " +
		              "       prj_projeto_recurso d,                         " +
		              "       ordem e                                        " +
		              "Where  a.ID = b.id_prj_ciclo_projeto and              " +
		              "       b.id_centro_custo_investimento = c.id and      " +
		              "       b.id_ordem_investimento = e.id and             " +
		              "       d.id_tipo_centro_custo = 1 and                 " +
		              "       a.ID = " + prjCicloProjeto.getId().toString() + " and /* Prj_Ciclo_Projeto */ " +
		              "       d.ID = " + recursoFisico.getId().toString() + "     /* prj_projeto_recurso */ " +
		              "UNION                                                 " +
		              "Select d.ID as Recurso,                               " +
                      "       (Select f2.ID                                  " +
	    	          "        From   Classe_Contabil f2                     " +
	    	          "        Where  rownum<=1 and                          " +
	    	          "               f2.id_aplicacao = 2 and                " +
	    	          "               d.id_rubrica_menor =                   " +
	    	          "              f2.id_rubrica_menor) as ClasseContabil, " + 
		              "       d.id_rubrica_menor as Rubrica,                 " +
		              "       e.ID as Ordem, c.ID as CentroCusto             " +
		              "From   prj_ciclo_projeto a,                           " +
		              "       ciclo_projeto b,                               " +
		              "       centro_custo c,                                " +
		              "       prj_projeto_recurso d,                         " +
		              "       ordem e                                        " +
		              "Where  a.ID = b.id_prj_ciclo_projeto and              " +
		              "       b.id_centro_custo_despesa = c.id and           " +
		              "       b.id_ordem_despesa = e.id and                  " + 
		              "       d.id_tipo_centro_custo = 2 and                 " +
		              "       a.ID = " + prjCicloProjeto.getId().toString() + " and /* Prj_Ciclo_Projeto */ " +
		              "       d.ID = " + recursoFisico.getId().toString() + "     /* prj_projeto_recurso */ ";
			Query q = em.createNativeQuery(sSQL, DadosRecursoTerceiro.class);
		List<DadosRecursoTerceiro> l = q.getResultList();
		if (l.size()>0) return (l.get(0));
		else return (null);
    }
	
	
	private ClasseContabil findClasseContabilByRecurso(PrjProjetoRecurso recurso, boolean isDireto) {
		for(DistribuicaoRecursoFisico drf : recurso.getDistribuicaoRecursoFisicoList()) {
			if(drf.getCicloProjeto().equals(cicloProjeto.getPrjCicloProjeto())) {
				if(drf.isBAdquirinte()) {
					if(isDireto && drf.getProjetoEntidade().equals(projeto.getEntidadeProponente())) {
						return drf.getClasseContabil();
					} else if(! isDireto && ! drf.getProjetoEntidade().equals(projeto.getEntidadeProponente())) {
						return drf.getClasseContabil();
					}
				}
			}
		}
		
		return null;
	}
	
	private double getValorRecursoHumanoMes(PrjProjetoParticipante recursoHumano, CicloProjeto cicloProjeto, Integer mes) {
		double vTotal= 0.0;
		double vMes = 0.0;
		
		// Buscando a quantidade nos meses
		for(int i=1; i<=12; i++) {
			for(PrjProjetoDesembolsoParticipante d : recursoHumano.getDesembolsoParticipanteList()) {
				if(d.getCronogramaFisico().getMes().equals(i) && d.getCronogramaFisico().getEtapa().getCiclo().getCicloProjeto().equals(cicloProjeto)) {
					vTotal += d.getQuantidade();
					
					if(d.getCronogramaFisico().getMes().equals(mes)) {
						vMes = d.getQuantidade();
					}
				}
			}
		}
		
		double valor = 0.0;
		for(DistribuicaoRecursoHumano dist : recursoHumano.getDistribuicaoRecursoHumanoList()) {
			if(dist.isBCusteadora() && dist.getProjetoEntidade().equals(projeto.getEntidadeProponente()) && dist.getPrjCicloProjeto().getCicloProjeto().equals(cicloProjeto)) {
				valor += dist.getValor() == null ? 0.0 : dist.getValor();
			}
		}
		
		if(vTotal == 0.0) {
			return 0.0;
		} else {
			return valor * vMes / vTotal;
		}
	}
	
	private double getValorRecursoFisicoMes(PrjProjetoRecurso recursoFisico, Integer mes, boolean isDireto) {
		double vTotal= 0.0;
		double vMes = 0.0;
		
		// Buscando a quantidade nos meses
		for(int i=1; i<=12; i++) {
			for(PrjProjetoDesembolsoRecurso d : recursoFisico.getDesembolsoRecursoList()) {
				if(d.getCronogramaFisico().getEtapa().getCiclo().equals(cicloProjeto.getPrjCicloProjeto())) {
					if(d.getCronogramaFisico().getMes().equals(i)) {
						vTotal += d.getQuantidade();
						
						if(d.getCronogramaFisico().getMes().equals(mes)) {
							vMes = d.getQuantidade();
						}
					}
				}
			}
		}
		
		double valor = 0.0;
		for(DistribuicaoRecursoFisico dist : recursoFisico.getDistribuicaoRecursoFisicoList()) {
			if(dist.isBAdquirinte()) {
				if(dist.getCicloProjeto().getCicloProjeto().equals(cicloProjeto)) {
					if(isDireto && dist.getProjetoEntidade().equals(projeto.getEntidadeProponente())) {
						valor += dist.getValor() == null ? 0.0 : dist.getValor();
					} else if(! isDireto && ! dist.getProjetoEntidade().equals(projeto.getEntidadeProponente())) {
						valor += dist.getValor() == null ? 0.0 : dist.getValor();
					}
				}
			}
		}
		
		if(vTotal == 0.0) {
			return 0.0;
		} else {
			return valor * vMes / vTotal;
		}
	}
	
	public double getTotalHumanoProprioPrevisto() {
		double d = 0.0;		
		if (recursoHumanoDiretoList != null) {
			for(LancamentoRecursoHumano l : recursoHumanoDiretoList) {
				if (l != null) {
					if (l.getValorLancar() != null) d += l.getValorLancar();
				}
			}		
		}
		return d;
	}
	
	public double getTotalHumanoProprioRealizado() {
		double d = 0.0;		
		if (recursoHumanoDiretoList != null) {
			for(LancamentoRecursoHumano l : recursoHumanoDiretoList) {
				if (l != null) {
					if (l.getValor() != null) d += l.getValor();
				}
			}
		}
		return d;
	}
	
	public double getTotalHumanoTerceiroPrevisto() {
		double d = 0.0;		
		if (recursoHumanoTerceiroList != null) {
			for(LancamentoRecursoHumano l : recursoHumanoTerceiroList) {
				if (l != null) {
					if (l.getValorLancar() != null) d += l.getValorLancar();
				}
			}
		}
		return d;
	}
	
	public double getTotalHumanoTerceiroRealizado() {
		double d = 0.0;		
		if (recursoHumanoTerceiroList != null) {
			for(LancamentoRecursoHumano l : recursoHumanoTerceiroList) {
				if (l != null) {
					if (l.getValor() != null) d += l.getValor();
				}
			}
		}
		return d;
	}
	
	public double getTotalFisicoProprioPrevisto() {
		double d = 0.0;		
		if (recursoFisicoDiretoList != null) {
			for(LancamentoRecursoFisico l : recursoFisicoDiretoList) {
				if (l != null) {
					if (l.getValorLancar() != null) d += l.getValorLancar();
				}
			}
		}
		return d;
	}
	
	public double getTotalFisicoProprioRealizado() {
		double d = 0.0;
		if (recursoFisicoDiretoList != null) {
			for(LancamentoRecursoFisico l : recursoFisicoDiretoList) {
				if (l != null) {
					if (l.getValor() != null) d += l.getValor();
				}
			}
		}
		return d;
	}
	
	public double getTotalFisicoTerceiroPrevisto() {
		double d = 0.0;
		if (recursoFisicoTerceiroList != null) {
			for(LancamentoRecursoFisico l : recursoFisicoTerceiroList) {
				if (l != null) {
					if (l.getValorLancar() != null) d += l.getValorLancar();
				}
			}
		}
		return d;
	}
	
	public double getTotalFisicoTerceiroRealizado() {
		double d = 0.0;		
		if (recursoFisicoTerceiroList != null) {
			for(LancamentoRecursoFisico l : recursoFisicoTerceiroList) {
				if (l != null) {
					if (l.getValor() != null) d += l.getValor();
				}
			}	
		}
		return d;
	}
	
	private boolean isRecursoFisicoProprio(PrjProjetoRecurso recurso) {
		boolean b = false;
		
		for(DistribuicaoRecursoFisico d : recurso.getDistribuicaoRecursoFisicoList()) {
			if(d.getProjetoEntidade().getBProponente()) {
				b = true;
				break;
			}
		}
		
		return b;
	}
	
	public List<ClasseContabil> getClasseContabilMaoDeObraPropriaList() {
		return classeContabilFacade.findByRubricaAndDescricao(null, new PrjRubricaMenor(98));
	}
	
	public List<ClasseContabil> getClasseContabilMaoDeObraTerceiroList() {
		return classeContabilFacade.findByRubricaAndDescricao(null, new PrjRubricaMenor(99));
	}
	
	public List<ClasseContabil> getAllClasseContabil() {
		return classeContabilFacade.findAll();
	}
	
	public Map getClasseContabilByRecursoProprio() {
		if(hmCCRubricaProprio == null) {
			hmCCRubricaProprio = new Hashtable<PrjRubricaMenor, List<SelectItem>>();
			
			for(PrjRubricaMenor r : rubricaFacade.findAll()) {
				List<ClasseContabil> l = classeContabilFacade.findByRubricaAndDescricao(null, r);
				List<SelectItem> ls = new ArrayList<SelectItem>();
				
				for(ClasseContabil cc : l) {
					if (cc.getAplicacao().getId()==1) 
					    ls.add(new SelectItem(cc, cc.getNumero()));
				}
				
				hmCCRubricaProprio.put(r, ls);
			}
		}
		
		return hmCCRubricaProprio;
	}
	
	public Map getClasseContabilByRecursoTerceiro() {
		if(hmCCRubricaTerceiro == null) {
			hmCCRubricaTerceiro = new Hashtable<PrjRubricaMenor, List<SelectItem>>();
			
			for(PrjRubricaMenor r : rubricaFacade.findAll()) {
				List<ClasseContabil> l = classeContabilFacade.findByRubricaAndDescricao(null, r);
				List<SelectItem> ls = new ArrayList<SelectItem>();
				
				for(ClasseContabil cc : l) {
					if (cc.getAplicacao().getId()==2)
						ls.add(new SelectItem(cc, cc.getNumero()));
				}
				
				hmCCRubricaTerceiro.put(r, ls);
			}
		}
		
		return hmCCRubricaTerceiro;
	}
	
	// Save e Cancel
	public String save() throws Exception {
		Boolean lRetorno = false;
		for(LancamentoRecursoHumano lrh : recursoHumanoDiretoList) {
			if  (lrh.getValor() <= 0.0) {
				lrh.setValor(0.0);
				lrh.setClasseContabil(null);
				lrh.setOrdem(null);
				lrh.setCentroCusto(null);
			} else if ((lrh.getValor()>0) && (
					(lrh.getClasseContabil() == null) ||
					(lrh.getOrdem() == null) ||
					(lrh.getCentroCusto() == null) 
				)) {				
				if (lrh.getRecursoHumano().getPessoa() == null)
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "C.Contábil, Ordem e C.Custo não foram definidos para a mão de obra própria: Recurso Humano");
				else
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "C.Contábil, Ordem e C.Custo não foram definidos para a mão de obra própria: " + lrh.getRecursoHumano().getPessoa().getNome());
				lRetorno = true;
			}
		}
		for(LancamentoRecursoHumano lrh : recursoHumanoTerceiroList) {			
			if  (lrh.getValor() <= 0.0) {
				lrh.setValor(0.0);
				lrh.setClasseContabil(null);
				lrh.setOrdem(null);
				lrh.setCentroCusto(null);
			} else if ((lrh.getValor()>0) && (
					(lrh.getClasseContabil() == null) ||
					(lrh.getOrdem() == null) ||
					(lrh.getCentroCusto() == null) 
				)) {				
				if (lrh.getRecursoHumano().getPessoa() == null)
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "C.Contábil, Ordem e C.Custo não foram definidos para a mão de obra de terceiros: Recurso Humano");   	
				else
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "C.Contábil, Ordem e C.Custo não foram definidos para a mão de obra de terceiros: " + lrh.getRecursoHumano().getPessoa().getNome());
				lRetorno = true;
			}
		}
		for(LancamentoRecursoFisico lrf : recursoFisicoDiretoList) {
			if  (lrf.getValor() <= 0.0) {
				lrf.setValor(0.0);
				lrf.setClasseContabil(null);
				lrf.setOrdem(null);
				lrf.setRubricaMenor(null);
				lrf.setCentroCusto(null);
			} else if ((lrf.getValor()>0) && (
					(lrf.getClasseContabil() == null) ||
					(lrf.getOrdem() == null) ||
					(lrf.getRubricaMenor() == null) ||
					(lrf.getCentroCusto() == null) 
				)) {				
				if (lrf.getRecursoFisico() == null)
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "C.Contábil, Rubrica, Ordem e C.Custo não foram definidos para a aplicação direta própria: Recurso Físico");
				else
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "C.Contábil, Rubrica, Ordem e C.Custo não foram definidos para a aplicação direta própria: " + lrf.getRecursoFisico().getDescricao());
				lRetorno = true;
			}
		}
		for(LancamentoRecursoFisico lrf : recursoFisicoTerceiroList) {
			if  (lrf.getValor() <= 0.0) {
				lrf.setValor(0.0);
				lrf.setClasseContabil(null);
				lrf.setOrdem(null);
				lrf.setRubricaMenor(null);
				lrf.setCentroCusto(null);
			} else if ((lrf.getValor()>0) && (
					(lrf.getClasseContabil() == null) ||
					(lrf.getOrdem() == null) ||
					(lrf.getRubricaMenor() == null) ||
					(lrf.getCentroCusto() == null) 
				)) {				
				if (lrf.getRecursoFisico() == null)
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "C.Contábil, Rubrica, Ordem e C.Custo não foram definidos para a aplicação direta de terceiros: Recurso Físico");
				else
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "C.Contábil, Rubrica, Ordem e C.Custo não foram definidos para a aplicação direta de terceiros: " + lrf.getRecursoFisico().getDescricao());
				lRetorno = true;
			}
		}
		if (lRetorno) return("");
		

		for(LancamentoRecursoHumano lrh : recursoHumanoDiretoList) {
			if(lrh.getId() == null) {
				facade.insert(lrh);
			} else {
				facade.update(lrh);
			}
		}
		
		for(LancamentoRecursoHumano lrh : recursoHumanoTerceiroList) {
			if(lrh.getId() == null) { 
				facade.insert(lrh);
			} else {
				facade.update(lrh);
			}
		}
		
		for(LancamentoRecursoFisico lrf : recursoFisicoDiretoList) {
			if(lrf.getId() == null) { 
				facade.insert(lrf);
			} else {
				facade.update(lrf);
			}
		}
		
		for(LancamentoRecursoFisico lrf : recursoFisicoTerceiroList) {
			if(lrf.getId() == null) { 
				facade.insert(lrf);
			} else {
				facade.update(lrf);
			}
		}
		
		facesMessages.add(FacesMessage.SEVERITY_INFO, "Dados alterados com sucesso");
		((EntityManager) Component.getInstance("em")).flush();
		return ""; //return cancel();*/
	}
	
	@End
	public String cancel() throws Exception {
		//(beforeRedirect=true)
		//this.reset();
		((EntityManager) Component.getInstance("em")).flush();		
		return "acomp-lanc_economico-find";
	}	
		
}
