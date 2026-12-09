package br.com.mfap.sgpd.acompanhamento.publicacao.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.Mes;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface PublicacaoAction extends GenericAction {
	String lancar() throws Exception;
	
	List<CicloProjeto> getCicloProjetoList();
	
	CicloProjeto getCicloProjeto();
	void setCicloProjeto(CicloProjeto cicloProjeto);
	
	List<Mes> getMesList();
	Mes getMesSelected();
	void setMesSelected(Mes mesSelected);
	
	void refreshResultList();
}
