package br.com.mfap.sgpd.acompanhamento.etapaprevista.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;
import javax.faces.event.ActionEvent;

import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;

@Local
public interface EtapaPrevistaAction {
	List<CicloProjeto> getCicloProjetoList();
	
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	HashMap<Byte, String> getHmLabelMes();
	List<HashMap<PrjEtapaProjeto, PrjCronogramaFisico>> getHmCronogramaFisicoList();
	HashMap<PrjEtapaProjeto, Double> getHmTotais();
	
	PrjEtapaProjeto getPrjEtapaProjetoSelected();
	void selectEtapa(ActionEvent evt);
	
	String lancar() throws Exception;
	
	String cancel() throws Exception;
	String save() throws Exception;
	
	void destroy();
}
