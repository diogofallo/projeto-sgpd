package br.com.mfap.sgpd.relatorio.ciclos_pd.action;


import java.io.IOException;
import java.util.List;
import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;

@Local
public interface RelatorioCiclosAction {

	List<Ciclo> getCicloList();
	Ciclo getCiclo();
	void setCiclo(Ciclo cicloSelected);
		
	public void AbrirRelatorioGeral() throws IOException;
	public void AbrirRelatorioMemoria() throws IOException;
	
	void destroy();	
}
