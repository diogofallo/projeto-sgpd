package br.com.mfap.sgpd.cadastro.entidade.action;

import java.util.ArrayList;

import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import br.com.mfap.sgpd.cadastro.entidade.model.EnderecoFornecedor;
import br.com.mfap.sgpd.cadastro.entidade.model.DadosFornecedor;
import br.com.mfap.sgpd.util.Utilits;

@Name("endereco") @Scope(ScopeType.CONVERSATION)
public class EnderecoAction {
	@In(required=false, scope=ScopeType.CONVERSATION, value="dadosFornecedorSelected")
	private DadosFornecedor dadosFornecedor;
	
	private EnderecoFornecedor endereco;
	private boolean editable;
	
	public EnderecoAction() { }
	
	public EnderecoFornecedor getEndereco() { return endereco; }
	public void setEndereco(EnderecoFornecedor endereco) { this.endereco = endereco; }

	public boolean isEditable() { return editable; }
	public void setEditable(boolean editable) { this.editable = editable; }
	
	public void selectListener(ActionEvent evt) { 
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		endereco = (EnderecoFornecedor) Utilits.findByHash(dadosFornecedor.getEnderecoFornecedorList(), new Integer(param.getValue().toString()));
	}
	
	public String add() {
		endereco = new EnderecoFornecedor();
		editable = true;
		
		return "cad-endereco_fornecedor";
	}
	
	public String edit() {
		editable = true;
		return "cad-endereco_fornecedor";
	}
	
	public String view() {
		editable = false;
		return "cad-endereco_fornecedor";
	}
	
	public void delete() {		
		dadosFornecedor.getEnderecoFornecedorList().remove(endereco);
		endereco.setId(null);
		endereco = null;
	}
	
	public String save() {
		if(dadosFornecedor.getEnderecoFornecedorList() == null) {
			dadosFornecedor.setEnderecoFornecedorList(new ArrayList<EnderecoFornecedor>());
		}
		
		if(! dadosFornecedor.getEnderecoFornecedorList().contains(endereco)) {
			dadosFornecedor.getEnderecoFornecedorList().add(endereco);
			endereco.setDadosFornecedor(dadosFornecedor);
		}
		
		endereco = null;
		return "cad-dados_fornecedor-edit";
	}
	
	public String cancel() {
		endereco = null;
		return "cad-dados_fornecedor-edit";
	}
}
