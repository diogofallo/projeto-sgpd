package br.com.mfap.sgpd.relatorio.resumo.action;


import java.io.IOException;
import java.util.List;
import javax.ejb.Local;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Local
public interface RelatorioResumoAction {

	List<PrjProjeto> getProjetoList();	
	PrjProjeto getProjetoSelected();
	void setProjetoSelected(PrjProjeto projetoSelected);
	
		
	public void AbrirRelatorioGeral() throws IOException;
	public void AbrirRelatorioCiclos() throws IOException;
	
	void destroy();	
}
