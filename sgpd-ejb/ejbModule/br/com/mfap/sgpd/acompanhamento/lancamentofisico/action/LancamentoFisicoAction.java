package br.com.mfap.sgpd.acompanhamento.lancamentofisico.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;

@Local
public interface LancamentoFisicoAction {
	List<CicloProjeto> getCicloProjetoList();
	
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	List<Mes> getMesList();
	Mes getMesSelected();
	void setMesSelected(Mes mesSelected);
	
	HashMap<PrjEtapaProjeto, PrjCronogramaFisico> getHmCronogramaFisico();
	
	void destroy();
	
	String lancar() throws Exception;
	
	String cancel() throws Exception;
	String save() throws Exception;
}
