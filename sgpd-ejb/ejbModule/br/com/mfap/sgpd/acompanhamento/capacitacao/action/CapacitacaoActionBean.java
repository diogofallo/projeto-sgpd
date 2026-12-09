package br.com.mfap.sgpd.acompanhamento.capacitacao.action;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.acompanhamento.capacitacao.model.LancamentoCapacitacao;
import br.com.mfap.sgpd.acompanhamento.capacitacao.model.TipoCapacitacao;
import br.com.mfap.sgpd.acompanhamento.facade.LancamentoCapacitacaoFacade;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
 
@Stateful @Name("capacitacao") @Scope(ScopeType.CONVERSATION)
public class CapacitacaoActionBean implements CapacitacaoAction {
	@EJB
	private LancamentoCapacitacaoFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto projeto;
	
	private List<CicloProjeto> cicloProjetoList;
	private CicloProjeto cicloProjeto;
	private List<Mes> mesList;
	private Mes mesSelected;
	
	private List<LancamentoCapacitacao> lancamentoCapacitacaoList;
	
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
			lancamentoCapacitacaoList = null;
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

	public List<LancamentoCapacitacao> getLancamentoCapacitacaoList() {
		if(lancamentoCapacitacaoList == null) {
			lancamentoCapacitacaoList = new ArrayList<LancamentoCapacitacao>();
			List<TipoCapacitacao> tipoCapacitacaoList = facade.findAllTipoCapacitacao();
			
			for(TipoCapacitacao tc : tipoCapacitacaoList) {
				LancamentoCapacitacao lc = facade.findLancamentoCapacitacao(cicloProjeto.getPrjCicloProjeto(), mesSelected.getNumero(), tc);
				if(lc == null) {
					lc = new LancamentoCapacitacao();
					lc.setPrjCicloProjeto(cicloProjeto.getPrjCicloProjeto());
					lc.setMes(mesSelected.getNumero());
					lc.setTipoCapacitacao(tc);
				}
				
				lancamentoCapacitacaoList.add(lc);
			}
			
		}
		
		return lancamentoCapacitacaoList;
	}
	
	public double getTotalColabotadores() {
		double d = 0.0;
		for(LancamentoCapacitacao lc : this.getLancamentoCapacitacaoList()) {
			d += lc.getNumeroColaboradores() == null ? 0.0 : lc.getNumeroColaboradores();
		}
		
		return d;
	}
	
	public double getTotalHoras() {
		double d = 0.0;
		for(LancamentoCapacitacao lc : this.getLancamentoCapacitacaoList()) {
			d += lc.getNumeroHoras() == null ? 0.0 : lc.getNumeroHoras();
		}
		
		return d;
	}
	
	public double getTotalGeral() {
		double d = 0.0;
		for(LancamentoCapacitacao lc : this.getLancamentoCapacitacaoList()) {
			d += lc.getTotal() == null ? 0.0 : lc.getTotal();
		}
		
		return d;
	}

	@Remove @Destroy
	public void destroy() { }
	
	public String lancar() throws Exception {
		if(this.cicloProjeto == null || this.mesSelected == null) {
			facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atencão: E necessário escolher um ciclo e um mes antes de prossegui");
			return "";
		} else {
			
			return "acomp-capacitacao-edit";
		}
	}
	
	@End
	public String cancel() throws Exception {
		return "acomp-capacitacao-find";
	}
	
	@End
	public String save() throws Exception {
		for(LancamentoCapacitacao lc : this.getLancamentoCapacitacaoList()) {
			if(lc.getId() == null) {
				facade.insert(lc);
			} else {
				facade.update(lc);
			}
		}
		
		facesMessages.add(FacesMessage.SEVERITY_INFO, "Dados alterados com sucesso");
		return cancel();
	}

	public String savememoria() throws Exception {
		save();
		/*for(LancamentoCapacitacao lc : this.getLancamentoCapacitacaoList()) {
			if(lc.getId() == null) {
				facade.insert(lc);
			} else {
				facade.update(lc);
			}
		}*/		
		facesMessages.add(FacesMessage.SEVERITY_INFO, "Dados de Capacitação e Desenvolvimento alterados com sucesso");
		//return cancel();
		return "acomp-memorias-find";
	}
}
