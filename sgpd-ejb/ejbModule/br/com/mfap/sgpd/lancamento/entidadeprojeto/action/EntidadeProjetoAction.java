package br.com.mfap.sgpd.lancamento.entidadeprojeto.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;
import javax.faces.event.ActionEvent;

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjFuncaoEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
@Local
public interface EntidadeProjetoAction {
	List<PrjProjetoEntidade> getAllPrj();
	void findAll();
	
	List<PrjEntidade> getEntidadeLovList();
	List<PrjFuncaoEntidade> getAllFuncaoEntidade();

	HashMap getHmLov();
	void setHmLov(HashMap hmLov);

	boolean isEditable();
	
	String add();
	String edit();
	String view();
	String delete() throws Exception;
	void select();
	void find();
	String save() throws Exception;
	String cancel();
	
	void selectEntidade(ActionEvent evt);
	void resetLov();
	
	void destroy();
}
