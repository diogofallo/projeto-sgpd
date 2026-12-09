package br.com.mfap.sgpd.lancamento.resumo.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.lancamento.resumo.ResumoLancamento;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;

@Local
public interface ResumoAction {
	String cancel();
	String view() throws Exception;
	
	PrjRubricaAneel getRubricaAneel();
	void setRubricaAneel(PrjRubricaAneel rubricaAneel);
	
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	List<CicloProjeto> getCicloProjetoList();
	
	List<ResumoLancamento> getResumoList();
	
	double getTotalPrj();
	double getTotalSgpd();
	
	void destroy();
}
