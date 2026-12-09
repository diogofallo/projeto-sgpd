package br.com.mfap.sgpd.relatorio.td_pub.action;


import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.ejb.Local;

import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
//import br.com.mfap.sgpd.acompanhamento.Mes;

@Local
public interface RelatorioTd_PubAction {

	List<Projeto> getGrupoList();
	Projeto getGrupoSelected();
	void setGrupoSelected(Projeto grupoSelected);
	
	List<PrjProjeto> getProjetoList();	
	PrjProjeto getProjetoSelected();
	void setProjetoSelected(PrjProjeto projetoSelected);
	
	Date getDataInicial();
	void setDataInicial(Date dataInicialSelected);

	Date getDataFinal();
	void setDataFinal(Date dataFinalSelected);
	
	boolean getBTitularizacao();
	void setBTitularizacao(boolean bTitularizacao);
	
	boolean getBCapacitacao();
	void setBCapacitacao(boolean bCapacitacao);
	
	boolean getBPublicacao();
	void setBPublicacao(boolean bPublicacao);
	
	public void AbrirRelatorioGeral() throws IOException;
	
	void destroy();	
}
