package br.com.mfap.sgpd.cadastro.participante.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import br.com.mfap.sgpd.cadastro.entidade.facade.DadosFornecedorFacade;
import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpd;
import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpdEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.util.Utilits;


@Stateful @Name("participanteEntidade") @Scope(ScopeType.CONVERSATION)
public class ParticipanteEntidadeActionBean implements ParticipanteEntidadeAction {
	@EJB
	private DadosFornecedorFacade facade;
	
	private List<PrjEntidade> findResultList;
	private PrjEntidade findEntidade;
	
	private ParticipanteSgpdEntidade participanteEntidade;
	
	@In(scope=ScopeType.CONVERSATION, value="participanteSelected",required=false)
	private ParticipanteSgpd participanteSgpd;
	
	private HashMap hmFilter;
	
	public ParticipanteEntidadeActionBean() {
		hmFilter = new HashMap();
	}

	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public List<PrjEntidade> getFindResultList() { return findResultList; }
	public void setFindResultList(List<PrjEntidade> findResultList) { this.findResultList = findResultList; }

	public PrjEntidade getFindEntidade() { return findEntidade; }
	public void setFindEntidade(PrjEntidade findEntidade) { this.findEntidade = findEntidade; }

	public ParticipanteSgpdEntidade getParticipanteEntidade() { return participanteEntidade; }
	public void setParticipanteEntidade(ParticipanteSgpdEntidade participanteEntidade) { this.participanteEntidade = participanteEntidade; }

	public void find() {
		String razaoSocial = (String) hmFilter.get("razao_social");
		
		findResultList = facade.findEntidadeByRazaoSocial(razaoSocial);
		findEntidade = null;
		participanteEntidade = null;
	}
	
	public void selectEntidadeListener(ActionEvent evt) { 
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		findEntidade = (PrjEntidade) Utilits.findByHash(findResultList, new Integer(param.getValue().toString()));
	}
	
	public void selectParticipanteEntidadeListener(ActionEvent evt) { 
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		participanteEntidade = (ParticipanteSgpdEntidade) Utilits.findByHash(participanteSgpd.getParticipanteSgpdEntidadeList(), new Integer(param.getValue().toString()));
	}
	
	public String delete() throws Exception {
		participanteSgpd.getParticipanteSgpdEntidadeList().remove(participanteEntidade);
		participanteEntidade = null;
		
		return "cad-participante-edit";
	}
	
	public String cancel() {
		return "cad-participante-edit";
	}
	
	public String save() throws Exception {
		if(participanteSgpd.getParticipanteSgpdEntidadeList() == null) 
			participanteSgpd.setParticipanteSgpdEntidadeList(new ArrayList<ParticipanteSgpdEntidade>());
		
		ParticipanteSgpdEntidade pse = new ParticipanteSgpdEntidade();
		pse.setParticipanteSgpd(participanteSgpd);
		pse.setPrjEntidade(findEntidade);
		
		participanteSgpd.getParticipanteSgpdEntidadeList().add(pse);
		
		return "cad-participante-edit";
	}

	public String add() {
		findEntidade = null;
		participanteEntidade = null;
		findResultList = null;
		
		return "cad-participante-entidade";
	}
	
	@Destroy @Remove
	public void destroy() { }
}
