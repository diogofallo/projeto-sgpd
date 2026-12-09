package br.com.mfap.sgpd.relatorio.entidade.action;


import java.io.IOException;
import java.util.List;
import javax.ejb.Local;
import javax.servlet.http.HttpServletResponse;

import net.sf.jasperreports.engine.JRException;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.cadastro.grupoprojeto.model.Projeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;

import br.com.mfap.sgpd.relatorio.entidade.model.RelatorioEntidadeDados;

@Local
public interface RelatorioEntidadeAction {

	List<Projeto> getGrupoList();
	Projeto getGrupoSelected();
	void setGrupoSelected(Projeto grupoSelected);
	
	List<PrjProjeto> getProjetoList();	
	PrjProjeto getProjetoSelected();
	void setProjetoSelected(PrjProjeto projetoSelected);
	
	List<PrjEntidade> getEntidadeList();
	PrjEntidade getEntidadeSelected();
	void setEntidadeSelected(PrjEntidade entidadeSelected);
	
	public void AbrirRelatorio() throws IOException;
	
	void destroy();	
}
