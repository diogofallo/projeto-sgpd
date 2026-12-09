package br.com.mfap.sgpd.acompanhamento.capacitacao.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.acompanhamento.capacitacao.model.LancamentoCapacitacao;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
@Local
public interface CapacitacaoAction {
	List<CicloProjeto> getCicloProjetoList();
	
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	List<Mes> getMesList();
	Mes getMesSelected();
	void setMesSelected(Mes mesSelected);
	
	List<LancamentoCapacitacao> getLancamentoCapacitacaoList();
	
	double getTotalColabotadores();
	double getTotalHoras();
	double getTotalGeral();
	
	void destroy();
	
	String lancar() throws Exception;
	
	String cancel() throws Exception;
	String save() throws Exception;
	
	String savememoria() throws Exception;

}
