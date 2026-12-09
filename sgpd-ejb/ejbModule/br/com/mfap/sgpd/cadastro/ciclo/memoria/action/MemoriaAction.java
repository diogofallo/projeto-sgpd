package br.com.mfap.sgpd.cadastro.ciclo.memoria.action;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import br.com.mfap.sgpd.cadastro.ciclo.action.CicloAction;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.Memoria;
import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.TipoMemoria;
import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.util.Utilits;

@Name("memoria") @Scope(ScopeType.CONVERSATION)
public class MemoriaAction {
	@In(required=false, scope=ScopeType.CONVERSATION, value="cicloSelected")
	private Ciclo ciclo;
	
	@In(required=false, scope=ScopeType.CONVERSATION, value="ciclo")
	private CicloAction cicloAction;
	
	private Memoria memoria;
	private boolean editable;
	
	private Integer idTipoMemoria;
	private TipoMemoria tipoMemoria;
	private List<CategoriaMemoria> categoriaMemoriaList;
	
	public MemoriaAction() { }
	
	public Memoria getMemoria() { return memoria; }
	public void setMemoria(Memoria memoria) { this.memoria = memoria; }

	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public Integer getIdTipoMemoria() { return idTipoMemoria; }
	public void setIdTipoMemoria(Integer idTipoMemoria) { this.idTipoMemoria = idTipoMemoria; }

	public TipoMemoria getTipoMemoria() { return tipoMemoria; }
	public void setTipoMemoria(TipoMemoria tipoMemoria) { this.tipoMemoria = tipoMemoria; }

	public List<CategoriaMemoria> getCategoriaMemoriaList() { return categoriaMemoriaList; }
	public void setCategoriaMemoriaList(List<CategoriaMemoria> categoriaMemoriaList) { this.categoriaMemoriaList = categoriaMemoriaList; }

	public void selectListener(ActionEvent evt) { 
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		memoria = (Memoria) Utilits.findByHash(ciclo.getMemoriaList(), new Integer(param.getValue().toString()));
	}
	
	public String add() {
		memoria = new Memoria();
		editable = true;
		
		tipoMemoria = cicloAction.getTipoMemoriaById(idTipoMemoria);
		categoriaMemoriaList = cicloAction.getCategoriaMemoriaByTipo(tipoMemoria);
		
		return "cad-ciclo-memoria";
	}
	
	public String edit() {
		editable = true;
		
		tipoMemoria = memoria.getCategoriaMemoria().getTipoMemoria();
		categoriaMemoriaList = cicloAction.getCategoriaMemoriaByTipo(tipoMemoria);
		
		return "cad-ciclo-memoria";
	}
	
	public String view() {
		editable = false;
		
		tipoMemoria = memoria.getCategoriaMemoria().getTipoMemoria();
		categoriaMemoriaList = cicloAction.getCategoriaMemoriaByTipo(tipoMemoria);
		
		return "cad-ciclo-memoria";
	}
	
	public void delete() {
		ciclo.getMemoriaList().remove(memoria);
		memoria = null;
	}
	
	public String save() {
		if(ciclo.getMemoriaList() == null) {
			ciclo.setMemoriaList(new ArrayList<Memoria>());
		}
		
		if(! ciclo.getMemoriaList().contains(memoria)) {
			ciclo.getMemoriaList().add(memoria);
			memoria.setCiclo(ciclo);
		}
		
		if(memoria.getArquivoTitulo() != null)
			memoria.setArquivoTitulo(new String(memoria.getArquivoTitulo().getBytes(), Charset.forName("UTF-8")));
		
		memoria = null;
		
		return "cad-ciclo-edit";
	}
	
	public String cancel() {
		memoria = null;
		return "cad-ciclo-edit";
	}
}
