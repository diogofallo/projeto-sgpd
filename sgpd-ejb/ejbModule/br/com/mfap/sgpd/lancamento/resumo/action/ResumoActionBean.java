package br.com.mfap.sgpd.lancamento.resumo.action;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.lancamento.resumo.ResumoLancamento;
import br.com.mfap.sgpd.lancamento.resumo.facade.ResumoFacade;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjValorRubricaCicloEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;

@Stateful @Name("resumo") @Scope(ScopeType.CONVERSATION)
public class ResumoActionBean implements ResumoAction {
	@EJB
	private ResumoFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	private CicloProjeto cicloProjeto;
	private PrjRubricaAneel rubricaAneel;
	
	private List<ResumoLancamento> resumoList;
	
	public ResumoActionBean() { }
	
	public CicloProjeto getCicloProjeto() { return cicloProjeto; }
	public void setCicloProjeto(CicloProjeto cicloProjeto) { this.cicloProjeto = cicloProjeto; }
	
	public PrjRubricaAneel getRubricaAneel() { return rubricaAneel; }
	public void setRubricaAneel(PrjRubricaAneel rubricaAneel) { this.rubricaAneel = rubricaAneel; }

	public List<CicloProjeto> getCicloProjetoList() {
		List<CicloProjeto> l = new ArrayList<CicloProjeto>();
		for(PrjCicloProjeto c : projeto.getCicloList()) {
			l.add(c.getCicloProjeto());
		}
		
		return l;
	}
	
	@Begin(join=true)
	public String view() throws Exception {
		if(rubricaAneel != null) {
			resumoList = new ArrayList<ResumoLancamento>();
			for(PrjProjetoEntidade e : projeto.getProjetoEntidadeList()) {
				PrjValorRubricaCicloEntidade vlr = facade.findValorRubricaCicloEntidade(rubricaAneel, e, cicloProjeto.getPrjCicloProjeto());
				Double d = 0.0;
				if(rubricaAneel.getId().equals(1)) {
					d = facade.getValorDistribuicaoHumano(e, cicloProjeto.getPrjCicloProjeto());
				} else {
					d = facade.getValorDistribuicaoFisico(e, cicloProjeto.getPrjCicloProjeto(), rubricaAneel);
				}
				
				resumoList.add(new ResumoLancamento(
						e,
						vlr == null ? 0.0 : vlr.getTotal(),
						d == null ? 0.0 : d
				));
			}
			

			double totalSgpd;
			double totalPrj;
			for(ResumoLancamento r : resumoList) {
				totalSgpd = new BigDecimal(r.getValorSgpd()).setScale(2, BigDecimal.ROUND_HALF_DOWN).doubleValue();
				totalPrj = new BigDecimal(r.getValorPrj()).setScale(2, BigDecimal.ROUND_HALF_DOWN).doubleValue();
				if(totalPrj - totalSgpd != 0) {
					facesMessages.addFromResourceBundle(FacesMessage.SEVERITY_ERROR, "resumo.diferenca");
					break;
				}
			}
			
			//double totalSgpd = new BigDecimal(this.getTotalSgpd()).setScale(2, BigDecimal.ROUND_HALF_DOWN).doubleValue();
			//double totalPrj = new BigDecimal(this.getTotalPrj()).setScale(2, BigDecimal.ROUND_HALF_DOWN).doubleValue();
			/*if(totalPrj - totalSgpd != 0) {
				facesMessages.addFromResourceBundle(FacesMessage.SEVERITY_ERROR, "resumo.diferenca");
			}*/
			
			return "lanc-resumo-humano";
		}
		
		return "";
	}
	
	public List<ResumoLancamento> getResumoList() { return resumoList; }
	
	public double getTotalPrj() {
		double d = 0.0;
		
		for(ResumoLancamento r : resumoList) {
			d += r.getValorPrj();
		}
		
		return d;
	}
	
	public double getTotalSgpd() {
		double d = 0.0;
		
		for(ResumoLancamento r : resumoList) {
			d += r.getValorSgpd();
		}
		
		return d;
	}

	@End
	public String cancel() {
		return "lanc-resumo-find";
	}
	
	@Destroy @Remove
	public void destroy() { }
}
