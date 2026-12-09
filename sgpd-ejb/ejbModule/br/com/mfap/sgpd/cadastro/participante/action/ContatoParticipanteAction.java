package br.com.mfap.sgpd.cadastro.participante.action;

import java.util.ArrayList;

import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import br.com.mfap.sgpd.cadastro.participante.model.ContatoParticipante;
import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpd;
import br.com.mfap.sgpd.util.Utilits;

@Name("contatoParticipante") @Scope(ScopeType.CONVERSATION)
public class ContatoParticipanteAction {
	@In(scope=ScopeType.CONVERSATION, value="participanteSelected",required=false)
	private ParticipanteSgpd participanteSgpd;
	
	private ContatoParticipante contato;
	private boolean editable;
	
	public ContatoParticipanteAction() { }
	
	public ContatoParticipante getContato() { return contato; }
	public void setContato(ContatoParticipante contato) { this.contato = contato; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public void selectListener(ActionEvent evt) { 
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		contato = (ContatoParticipante) Utilits.findByHash(participanteSgpd.getContatoParticipanteList(), new Integer(param.getValue().toString()));
	}
	
	public String add() {
		contato = new ContatoParticipante();
		editable = true;
		
		return "cad-participante-contato";
	}
	
	public String edit() {
		editable = true;
		return "cad-participante-contato";
	}
	
	public String view() {
		editable = false;
		return "cad-participante-contato";
	}
	
	public void delete() {
		participanteSgpd.getContatoParticipanteList().remove(contato);
		contato = null;
	}
	
	public String save() {
		if(participanteSgpd.getContatoParticipanteList() == null) {
			participanteSgpd.setContatoParticipanteList(new ArrayList<ContatoParticipante>());
		}
		
		if(! participanteSgpd.getContatoParticipanteList().contains(contato)) {
			participanteSgpd.getContatoParticipanteList().add(contato);
			contato.setParticipanteSgpd(participanteSgpd);
		}
		contato = null;
		return "cad-participante-edit";
	}
	
	public String cancel() {
		contato = null;
		return "cad-participante-edit";
	}
}
