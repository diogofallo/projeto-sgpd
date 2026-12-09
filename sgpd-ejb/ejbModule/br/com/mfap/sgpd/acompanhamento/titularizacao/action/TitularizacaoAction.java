package br.com.mfap.sgpd.acompanhamento.titularizacao.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.acompanhamento.titularizacao.model.PrjTituloCapacitacao;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface TitularizacaoAction extends GenericAction {
	String lancar() throws Exception;
	
	List<CicloProjeto> getCicloProjetoList();
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	List<Mes> getMesList();
	Mes getMesSelected();
	void setMesSelected(Mes mesSelected);
	
	List<PrjTituloCapacitacao> getAllTitulo();
	List<PrjPessoa> getAllParticipante();
	List<PrjEntidade> getAllEntidade();
	
	void refreshResultList();	
	String getEspecificacaoComplementar();
}
