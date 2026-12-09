package br.com.mfap.sgpd.acompanhamento.memorias.action;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.End;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.datamodel.DataModel;
import org.jboss.seam.annotations.datamodel.DataModelSelection;
import org.jboss.seam.core.FacesMessages;

import br.com.mfap.sgpd.acompanhamento.memorias.facade.ProjetoMemoriaFacade;
import br.com.mfap.sgpd.acompanhamento.memorias.model.ProjetoMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.TipoMemoria;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;


@Stateful @Name("projetoMemoria") @Scope(ScopeType.CONVERSATION)
public class ProjetoMemoriaActionBean implements ProjetoMemoriaAction{
	@EJB
	private ProjetoMemoriaFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@In(required=false, scope=ScopeType.SESSION, value="prj.ativo")
	private PrjProjeto prjProjeto;
	
	@DataModel(value="projetoMemoriaResultList")
	private List<ProjetoMemoria> resultList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION, value="projetoMemoriaSelected") @DataModelSelection("projetoMemoriaResultList")
	private ProjetoMemoria selected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public ProjetoMemoriaActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }

	@Begin(join=true)
	public void find() {
		String titulo = (String) hmFilter.get("titulo");
		TipoMemoria tipoMemoria = (TipoMemoria) hmFilter.get("tipoMemoria");
		CategoriaMemoria categoriaMemoria = (CategoriaMemoria) hmFilter.get("categoriaMemoria");
		
		resultList = facade.findByProjetoTituloTipoCategoria(prjProjeto, titulo, tipoMemoria, categoriaMemoria);
		selected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		hmFilter.put("tipoMemoria",selected.getCategoriaMemoria().getTipoMemoria());
		return "acomp-memorias-edit";
	}
	
	@Begin(join=true)
	public String add() {
		selected = new ProjetoMemoria();
		selected.setPrjProjeto(this.prjProjeto);
		selected.setData(new Date(System.currentTimeMillis()));
		
		hmFilter.put("tipoMemoria",this.getAllTipoMemoria().get(0));
		
		editable = true;
		return "acomp-memorias-edit";
	}
	
	public String edit() {
		editable = true;
		hmFilter.put("tipoMemoria",this.selected.getCategoriaMemoria().getTipoMemoria());
		return "acomp-memorias-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(selected);
		facesMessages.addFromResourceBundle("default.edit.message.deleted");
		clearView();
		
		return "acomp-memorias-find";
	}
	
	public String cancel() {
		//clearView();
		hmFilter.put("tipoMemoria",null);
		return "acomp-memorias-find";
	}
	
	
	@End
	public String save() throws Exception {
		if(selected.getId() == null) {			
			facade.insert(selected);
			facesMessages.addFromResourceBundle("default.edit.message.inserted");
		} else {
			facade.update(selected);
			facesMessages.addFromResourceBundle("default.edit.message.edited");
		}
		
		clearView();
		return "acomp-memorias-find";
	}

	private void clearView() {
		resultList = null;
		selected = null;
		hmFilter = new HashMap();
	}

	@Destroy @Remove
	public void destroy() { }
	
	public List<TipoMemoria> getAllTipoMemoria(){
		return facade.getAllTipoMemoria();
	}
	
	public List<CategoriaMemoria> getCategoriaMemoria(){
		return facade.getCategoriaMemoria((TipoMemoria) hmFilter.get("tipoMemoria"));
	}
}
