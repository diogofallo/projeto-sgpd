package br.com.mfap.sgpd.cadastro.entidade.action;

import java.util.ArrayList;

import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import br.com.mfap.sgpd.cadastro.entidade.model.ContatoFornecedor;
import br.com.mfap.sgpd.cadastro.entidade.model.DadosFornecedor;
import br.com.mfap.sgpd.util.Utilits;

@Name("contato") @Scope(ScopeType.CONVERSATION)
public class ContatoAction {
	@In(required=false, scope=ScopeType.CONVERSATION, value="dadosFornecedorSelected")
	private DadosFornecedor dadosFornecedor;
	
	private ContatoFornecedor contato;
	private boolean editable;
	
	public ContatoAction() { }
	
	public ContatoFornecedor getContato() { return contato; }
	public void setContato(ContatoFornecedor contato) { this.contato = contato; }

	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public void selectListener(ActionEvent evt) { 
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		contato = (ContatoFornecedor) Utilits.findByHash(dadosFornecedor.getContatoFornecedorList(), new Integer(param.getValue().toString()));
	}
	
	public String add() {
		contato = new ContatoFornecedor();
		editable = true;
		
		return "cad-contato_fornecedor";
	}
	
	public String edit() {
		editable = true;
		return "cad-contato_fornecedor";
	}
	
	public String view() {
		editable = false;
		return "cad-contato_fornecedor";
	}
	
	public void delete() {
		dadosFornecedor.getContatoFornecedorList().remove(contato);
		contato = null;
	}
	
	public String save() {
		if(dadosFornecedor.getContatoFornecedorList() == null) {
			dadosFornecedor.setContatoFornecedorList(new ArrayList<ContatoFornecedor>());
		}
		
		if(! dadosFornecedor.getContatoFornecedorList().contains(contato)) {
			dadosFornecedor.getContatoFornecedorList().add(contato);
			contato.setDadosFornecedor(dadosFornecedor);
		}
		
		contato = null;
		return "cad-dados_fornecedor-edit";
	}
	
	public String cancel() {
		contato = null;
		return "cad-dados_fornecedor-edit";
	}
}
