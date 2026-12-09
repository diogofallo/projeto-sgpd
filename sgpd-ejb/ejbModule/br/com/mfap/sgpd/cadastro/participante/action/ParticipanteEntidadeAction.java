package br.com.mfap.sgpd.cadastro.participante.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;

import javax.faces.event.ActionEvent;

import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpdEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;

@Local
public interface ParticipanteEntidadeAction {
	HashMap getHmFilter();
	void setHmFilter(HashMap hmFilter);
	
	List<PrjEntidade> getFindResultList();
	void setFindResultList(List<PrjEntidade> findResultList);

	PrjEntidade getFindEntidade();
	void setFindEntidade(PrjEntidade findEntidade);

	ParticipanteSgpdEntidade getParticipanteEntidade();
	void setParticipanteEntidade(ParticipanteSgpdEntidade participanteEntidade);

	void find();
	
	void selectEntidadeListener(ActionEvent evt);
	
	void selectParticipanteEntidadeListener(ActionEvent evt);
	
	String delete() throws Exception;
	
	String cancel();
	String save() throws Exception;

	String add();
	void destroy();
}
