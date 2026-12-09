package br.com.mfap.sgpd.lancamento.participanteprojeto.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;
import javax.faces.event.ActionEvent;
import javax.faces.model.SelectItem;

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;

@Local
public interface ParticipanteProjetoAction {
	List<PrjProjetoParticipante> getAllPrj();
	void findAllNotNullPessoa();
	
	List<PrjPessoa> getPessoaLovList();
	List<PrjEntidade> getEntidadeEmpregadoraList();
	
	List<PrjEntidade> getAllEntidadeEmpregadoraList();
	List<SelectItem> getAllFuncaoParticipante();
	List<SelectItem> getAllCategoriaParticipante();

	HashMap getHmLov();
	void setHmLov(HashMap hmLov);

	boolean isEditable();
	
	String add();
	String edit();
	String view();
	String delete() throws Exception;
	void select();
	void find();
	void recursohumano();
	String save() throws Exception;
	String cancel() throws Exception;
	
	void selectPessoa(ActionEvent evt);
	
	void destroy();
}
