package br.com.mfap.sgpd.cadastro.entidade.action;

import java.util.List;

import br.com.mfap.sgpd.prj.entidade.model.PrjTipoEntidade;
import br.com.mfap.sgpd.template.GenericAction;

public interface DadosFornecedorAction extends GenericAction {
	boolean isEditableEntidade();
	List<PrjTipoEntidade> getAllTipoEntidade();
}
