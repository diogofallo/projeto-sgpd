package br.com.mfap.sgpd.cadastro.participante.action;

import java.util.ArrayList;

import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import br.com.mfap.sgpd.cadastro.participante.model.EnderecoParticipante;
import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpd;
import br.com.mfap.sgpd.util.Utilits;

@Name("enderecoParticipante") @Scope(ScopeType.CONVERSATION)
public class EnderecoParticipanteAction {
	@In(scope=ScopeType.CONVERSATION, value="participanteSelected", required=false)
	private ParticipanteSgpd participanteSgpd;
	
	private EnderecoParticipante endereco;
	private boolean editable;
	
	public EnderecoParticipanteAction() { }
	
	public EnderecoParticipante getEndereco() { return endereco; }
	public void setEndereco(EnderecoParticipante endereco) { this.endereco = endereco; }

	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public void selectListener(ActionEvent evt) { 
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		endereco = (EnderecoParticipante) Utilits.findByHash(participanteSgpd.getEnderecoParticipanteList(), new Integer(param.getValue().toString()));
	}
	
	public String add() {
		endereco = new EnderecoParticipante();
		editable = true;
		
		return "cad-participante-endereco";
	}
	
	public String edit() {
		editable = true;
		return "cad-participante-endereco";
	}
	
	public String view() {
		editable = false;
		return "cad-participante-endereco";
	}
	
	public void delete() {
		participanteSgpd.getEnderecoParticipanteList().remove(endereco);
		endereco = null;
	}
	
	public String save() {
		if(participanteSgpd.getEnderecoParticipanteList() == null) {
			participanteSgpd.setEnderecoParticipanteList(new ArrayList<EnderecoParticipante>());
		}
		
		if(! participanteSgpd.getEnderecoParticipanteList().contains(endereco)) {
			participanteSgpd.getEnderecoParticipanteList().add(endereco);
			endereco.setParticipanteSgpd(participanteSgpd);
		}
		endereco = null;
		return "cad-participante-edit";
	}
	
	public String cancel() {
		endereco = null;
		return "cad-participante-edit";
	}
}
