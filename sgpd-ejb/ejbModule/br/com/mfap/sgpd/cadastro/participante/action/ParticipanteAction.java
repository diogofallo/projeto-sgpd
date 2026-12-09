package br.com.mfap.sgpd.cadastro.participante.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface ParticipanteAction extends GenericAction {
	boolean isEditableParticipante();
	boolean isEditableBrasileiro();
	public String save2() throws Exception;
}
