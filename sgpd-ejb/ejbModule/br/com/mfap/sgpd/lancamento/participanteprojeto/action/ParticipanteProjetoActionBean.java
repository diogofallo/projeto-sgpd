package br.com.mfap.sgpd.lancamento.participanteprojeto.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.application.FacesMessage;
import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;
import javax.faces.model.SelectItem;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.Factory;
import org.jboss.seam.annotations.FlushModeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoHumano;
import br.com.mfap.sgpd.lancamento.participanteprojeto.facade.ParticipanteProjetoFacade;
import br.com.mfap.sgpd.lancamento.recursohumano.model.DistribuicaoRecursoHumano;
import br.com.mfap.sgpd.prj.core.ativo.facade.PrjProjetoAtivoFacade;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjCategoriaParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjFuncaoParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Stateful @Name("participanteProjeto") @Scope(ScopeType.CONVERSATION)
public class ParticipanteProjetoActionBean implements ParticipanteProjetoAction {
	@EJB
	private ParticipanteProjetoFacade facade;
	
	@EJB
	private PrjProjetoAtivoFacade projetoAtivoFacade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo") @Out(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto ativo;
	
	@DataModel(value="participanteProjetoResultList")
	private List<PrjProjetoParticipante> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="participanteProjetoSelected") @DataModelSelection("participanteProjetoResultList")
	private PrjProjetoParticipante selected;
	
	private HashMap hmLov;
	
	private List<PrjPessoa> pessoaLovList;
	private List<PrjEntidade> entidadeEmpregadoraList;
	
	private List<SelectItem> allFuncaoParticipante;
	private List<SelectItem> allCategoriaParticipante;
	
	private boolean editable;
	
	public ParticipanteProjetoActionBean() { 
		hmLov = new HashMap();
	}
	
	public List<PrjProjetoParticipante> getAllPrj() {
		return facade.findProjetoParticipanteByProjetoAndFlag(ativo, "PRJ");
	}
	
	public List<PrjPessoa> getPessoaLovList() { return pessoaLovList; }
	public List<PrjEntidade> getEntidadeEmpregadoraList() {
		return entidadeEmpregadoraList; 
	}
	public List<PrjEntidade> getAllEntidadeEmpregadoraList() {
		if(entidadeEmpregadoraList == null) {
			entidadeEmpregadoraList = facade.findEntidadePossibleByPessoa(selected.getPessoa(), ativo);
		}
		return entidadeEmpregadoraList; 
	}

	public HashMap getHmLov() { return hmLov; }
	public void setHmLov(HashMap hmLov) { this.hmLov = hmLov; }
	
	public boolean isEditable() { return editable; }

	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	@Factory("participanteProjetoResultList")
	public void findAllNotNullPessoa() {
		//resultList = facade.findProjetoParticipanteNotNullPessoa(ativo);
		resultList = facade.findProjetoParticipanteByProjetoAndFlag(ativo, null);
	}
	
	public List<SelectItem> getAllFuncaoParticipante() {
		if(allFuncaoParticipante == null) {
			allFuncaoParticipante = new ArrayList<SelectItem>();
			
			List<PrjFuncaoParticipante> l = facade.findAllFuncaoParticipante();
			for(PrjFuncaoParticipante fp : l) {
				allFuncaoParticipante.add(new SelectItem(fp, fp.getDescricao()));
			}
		}
		
		return allFuncaoParticipante;
	}
	
	public List<SelectItem> getAllCategoriaParticipante() {
		if(allCategoriaParticipante == null) {
			allCategoriaParticipante = new ArrayList<SelectItem>(); 
			
			List<PrjCategoriaParticipante> l = facade.findAllCategoriaParticipante();
			for(PrjCategoriaParticipante cp : l) {
				allCategoriaParticipante.add(new SelectItem(cp, cp.getDescricao()));
			}
		}
		
		return allCategoriaParticipante;
	}
	
	public String add() {
		selected = new PrjProjetoParticipante();
		selected.setFlag("SGPD");
		selected.setProjeto(ativo);
		
		editable = true;
		entidadeEmpregadoraList = null;
		
		return "lanc-participante-edit";
	}
	
	public String edit() {
		editable = true;
		entidadeEmpregadoraList = facade.findEntidadePossibleByPessoa(selected.getPessoa(), ativo);
		return "lanc-participante-edit";
	}
	
	public String view() {
		editable = false;
		return "lanc-participante-edit";
	}
	
	@End
	public String delete() throws Exception {
		//ativo.getProjetoParticipanteList().remove(selected);

		List<LancamentoRecursoHumano> l = selected.getLancamentoRecursoHumanoList();
		if(l != null && l.size() > 0) {
			for(LancamentoRecursoHumano lanc : l) {
				if(! lanc.getValor().equals(0.0)) {
					facesMessages.add(FacesMessage.SEVERITY_ERROR, "Atenção: O Participante possui lançamentos, zere os lançamentos antes de excluir o participante");
					return "";
				}
			}
		}
		
		facade.delete(selected);
		this.refresh();
		
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		
		return "";
	}
	
	public void select() { }
	
	public void selectPessoa(ActionEvent evt) {
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		Object id = param.getValue().toString();
		for(PrjPessoa p : pessoaLovList) {
			if(p.getId().equals(id)) {
				selected.setPessoa(p);
				break;
			}
		}
		
		entidadeEmpregadoraList = facade.findEntidadePossibleByPessoa(selected.getPessoa(), ativo);
	}
	
	public void find() {
		String nome = (String) hmLov.get("nome");
		String cpf = (String) hmLov.get("cpf");
		
		if(cpf != null)
			cpf = cpf.replace(".", "").replace("-", "");
		
		pessoaLovList = facade.findPessoaPossible(ativo, nome, cpf);
	}

	public void recursohumano() {
		selected = new PrjProjetoParticipante();
		selected.setFlag("SGPD");
		selected.setProjeto(ativo);
		
		editable = true;
		entidadeEmpregadoraList = null;
	}
	
	@End
	public String save() throws Exception {
		//ativo.getProjetoParticipanteList().add(selected);
		facade.insert(selected);
		this.refresh();
		
		facesMessages.addFromResourceBundle("default.edit.message.inserted");
		
		return "lanc-participante-find";
	}
	
	public String cancel() throws Exception {
		this.refresh();
		return "lanc-participante-find";
	}
	
	private void refresh() throws Exception {
		resultList = null;
		selected = null;
		pessoaLovList = null;
		entidadeEmpregadoraList = null;
		allFuncaoParticipante = null;
		allCategoriaParticipante = null;
		
		ativo = projetoAtivoFacade.findByPk(ativo.getId());
		projetoAtivoFacade.refresh(ativo);
	}
	
	@Remove @Destroy
	public void destroy() { }
}
