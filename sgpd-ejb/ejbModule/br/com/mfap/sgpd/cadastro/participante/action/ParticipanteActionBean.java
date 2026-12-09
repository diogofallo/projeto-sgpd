package br.com.mfap.sgpd.cadastro.participante.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.cadastro.participante.facade.ParticipanteFacade;
import br.com.mfap.sgpd.cadastro.participante.model.ContatoParticipante;
import br.com.mfap.sgpd.cadastro.participante.model.EnderecoParticipante;
import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpd;
import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpdEntidade;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.util.ListOrganizer;
import br.com.mfap.sgpd.web.monthfiled.MonthFieldAction;


@Stateful @Name("participante") @Scope(ScopeType.CONVERSATION)
public class ParticipanteActionBean implements ParticipanteAction {
	@EJB
	private ParticipanteFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel(value="pessoaResultList")
	private List<PrjPessoa> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="pessoaSelectedLov")
	private PrjPessoa pessoaLov;

	@Out(required=false, scope=ScopeType.CONVERSATION, value="pessoaSelected") @DataModelSelection("pessoaResultList")
	private PrjPessoa pessoa;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="participanteSelected")
	private ParticipanteSgpd selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	@In(required=false, scope=ScopeType.CONVERSATION, value="fromCoordenadorCiclo")
	private String FromCoordenadorCiclo;

	public ParticipanteActionBean() {
		hmFilter = new HashMap();
		editable = true;
	}

	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public boolean isEditableParticipante() {
		if(editable && selected != null && selected.getPrjPessoa() != null && 
		selected.getPrjPessoa().getFlag() != null && selected.getPrjPessoa().getFlag().equals("SGPD"))
			return true;
		
		return false;
	}

	public boolean isEditableBrasileiro() {
		if(editable && selected != null && selected.getPrjPessoa() != null && 
		selected.getPrjPessoa().getFlag() != null) //&& selected.getPrjPessoa().getFlag().equals("SGPD"))
			return true;
		 
		return false;
	}

	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public void find() {
		String nome = (String) hmFilter.get("nome");
		String cpf = (String) hmFilter.get("cpf");
		
		if(cpf != null)
			cpf = cpf.replace(".", "").replace("-", "");
		
		resultList = facade.findPessoaByNomeAndCpf(nome, cpf);
		pessoa = null;
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		selected = facade.findByPessoa(pessoa);
		if(selected == null) {
			selected = new ParticipanteSgpd();
			selected.setPrjPessoa(pessoa);
		}
		
		if(selected.getContatoParticipanteList() == null)
			selected.setContatoParticipanteList(new ArrayList<ContatoParticipante>());
		if(selected.getEnderecoParticipanteList() == null)
			selected.setEnderecoParticipanteList(new ArrayList<EnderecoParticipante>());
		if(selected.getParticipanteSgpdEntidadeList() == null)
			selected.setParticipanteSgpdEntidadeList(new ArrayList<ParticipanteSgpdEntidade>());

		return "cad-participante-edit";
	}
	
	public String edit() {
		selected = facade.findByPessoa(pessoa);
		if(selected == null) {
			selected = new ParticipanteSgpd();
			selected.setPrjPessoa(pessoa);
		}
		
		if(selected.getContatoParticipanteList() == null)
			selected.setContatoParticipanteList(new ArrayList<ContatoParticipante>());
		if(selected.getEnderecoParticipanteList() == null)
			selected.setEnderecoParticipanteList(new ArrayList<EnderecoParticipante>());
		if(selected.getParticipanteSgpdEntidadeList() == null)
			selected.setParticipanteSgpdEntidadeList(new ArrayList<ParticipanteSgpdEntidade>());
		
		editable = true;
		return "cad-participante-edit";
	}
	
	@End
	public String delete() throws Exception {
		
		if(pessoa.getFlag()!=null && pessoa.getFlag().equals("PRJ"))
		{
			facesMessages.add("Não é possível remover uma pessoa originária do PRJ.");
			return "cad-participante-find";
		}
		
		facade.delete(facade.findByPessoa(pessoa));
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "cad-participante-find";
	}
	
	public String cancel() {
		try
		{
			if(this.selected.getId() != null){
				
				ListOrganizer.removeNullIds(this.selected.getContatoParticipanteList());
				ListOrganizer.removeNullIds(this.selected.getEnderecoParticipanteList());
				ListOrganizer.removeNullIds(this.selected.getParticipanteSgpdEntidadeList());
				
				facade.refresh(this.selected);
			}
		}
		
		catch(Exception e){
			e.printStackTrace();
		}
		if (FromCoordenadorCiclo == null) FromCoordenadorCiclo = "false";
		if (FromCoordenadorCiclo == "true")
			return "ciclo-edit-alterar_coord_ativo";
		else	
			return "cad-participante-find";
	}
	
	@End
	public String save() throws Exception {
		if(selected.getId() == null) {
			if(selected.getPrjPessoa().getId() == null)
				selected.getPrjPessoa().setId(selected.getPrjPessoa().getCpf());
			
			facade.insert(selected);
			facesMessages.addFromResourceBundle("default.edit.message.inserted");
		} else {
			facade.update(selected);
			facesMessages.addFromResourceBundle("default.edit.message.edited");
		}
		
		clearView();
		return "cad-participante-find";
	}

	public String save2() throws Exception {
		if(selected.getId() == null) {
			if(selected.getPrjPessoa().getId() == null)
				selected.getPrjPessoa().setId(selected.getPrjPessoa().getCpf());
			
			facade.insert(selected);
			facesMessages.addFromResourceBundle("default.edit.message.inserted");
		} else {
			facade.update(selected);
			facesMessages.addFromResourceBundle("default.edit.message.edited");
		}		
		pessoaLov = selected.getPrjPessoa();
		return "ciclo-edit-alterar_coord_ativo";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		pessoa = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }

	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public String add() {
		PrjPessoa p = new PrjPessoa();
		p.setFlag("SGPD");
		
		selected = new ParticipanteSgpd();
		selected.setPrjPessoa(p);
		selected.setContatoParticipanteList(new ArrayList<ContatoParticipante>());
		selected.setEnderecoParticipanteList(new ArrayList<EnderecoParticipante>());
		selected.setParticipanteSgpdEntidadeList(new ArrayList<ParticipanteSgpdEntidade>());
		
		editable = true;
		
		return "cad-participante-edit";
	}


}
