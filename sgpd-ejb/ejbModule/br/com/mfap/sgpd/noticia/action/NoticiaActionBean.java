package br.com.mfap.sgpd.noticia.action;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.event.ActionEvent;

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

import br.com.mfap.sgpd.noticia.facade.NoticiaFacade;
import br.com.mfap.sgpd.noticia.model.Noticia;

@Stateful
@Name("noticiaAction") @Scope(ScopeType.CONVERSATION)
public class NoticiaActionBean implements NoticiaAction {
	@EJB
	private NoticiaFacade facade;
	
	@In
	private FacesMessages facesMessages;
	
	@DataModel
	private List<Noticia> noticiaList;
	
	@Out(required=false, scope=ScopeType.CONVERSATION) @DataModelSelection("noticiaList")
	private Noticia noticiaSelected;
	
	private HashMap hmFilter;
	private boolean editable;
	
	public NoticiaActionBean() { 
		hmFilter = new HashMap();
		editable = true;
	}
	
	public HashMap getHmFilter() { return hmFilter; }
	public void setHmFilter(HashMap hmFilter) { this.hmFilter = hmFilter; }
	
	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public List<Noticia> getNoticiasValidas() {
		return facade.findValidas();
	}

	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public void find() {
		String searchCodigo = (String) hmFilter.get("codigo");
		Date searchDataDe = (Date) hmFilter.get("dataDe");
		Date searchDataAte = (Date) hmFilter.get("dataAte");
		String searchTitulo = (String) hmFilter.get("titulo");
		
		noticiaList = facade.findNoticias(searchCodigo, searchTitulo, searchDataDe, searchDataAte);
		noticiaSelected = null;
	}
	
	public void select() { }
	
	public String view() {
		editable = false;
		return "adm-noticias-edit";
	}
	
	@Begin(join=true, flushMode=FlushModeType.MANUAL)
	public String add() {
		noticiaSelected = new Noticia();
		
		editable = true;
		return "adm-noticias-edit";
	}
	
	public String edit() {
		editable = true;
		return "adm-noticias-edit";
	}
	
	@End
	public String delete() throws Exception {
		facade.delete(noticiaSelected);
		facesMessages.addFromResourceBundle("noticia.edit.message.deleted", noticiaSelected.getCodigo());
		clearView();
		
		return "adm-noticias";
	}
	
	@End(beforeRedirect=true)
	public String cancel() {
		return "adm-noticias";
	}
	
	@End
	public String save() throws Exception {
		if(noticiaSelected.getId() == null) {
			facade.insert(noticiaSelected);
			facesMessages.addFromResourceBundle("noticia.edit.message.inserted", noticiaSelected.getCodigo());
		} else {
			facade.update(noticiaSelected);
			facesMessages.addFromResourceBundle("noticia.edit.message.edited", noticiaSelected.getCodigo());
		}
		
		clearView();
		return "adm-noticias";
	}

	public void clearView() {
		noticiaList = null;
		//noticiaSelected = null;
		hmFilter = new HashMap();
	}
	
	public void actionRemoveFile(ActionEvent evt) {
		noticiaSelected.setArquivo(null);
		noticiaSelected.setArquivoNome(null);
	}
	
	@Destroy @Remove
	public void destroy() { }
}
