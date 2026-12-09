package br.com.mfap.sgpd.relatorio.fisico.action;


import java.util.Date;
import java.util.List;
import javax.ejb.Local;

import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
//import br.com.mfap.sgpd.acompanhamento.Mes;

@Local
public interface RelatorioFisicoAction {

	List<Projeto> getGrupoList();
	Projeto getGrupoSelected();
	void setGrupoSelected(Projeto grupoSelected);
	
	List<PrjProjeto> getProjetoList();	
	PrjProjeto getProjetoSelected();
	void setProjetoSelected(PrjProjeto projetoSelected);
		
	void AbrirRelatorioGeral();
	
	void destroy();	
}
