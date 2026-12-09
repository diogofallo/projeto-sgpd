package br.com.mfap.sgpd.acompanhamento.lancamentofiscal.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.acompanhamento.lancamentofiscal.model.LancamentoFiscal;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;

@Local
public interface LancamentoFiscalAction {
	List<CicloProjeto> getCicloProjetoList();
	
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	List<Mes> getMesList();
	Mes getMesSelected();
	void setMesSelected(Mes mesSelected);
	
	List<LancamentoFiscal> getLancamentoFiscaList();
	
	double getTotalPrevisto();
	double getTotalRealizado();
	double getTotalAprovado();
	double getTotalAprovReal();
	double getTotalAprovPrev();
	
	void destroy();
	
	String lancar() throws Exception;
	
	String cancel() throws Exception;
	String save() throws Exception;
}
