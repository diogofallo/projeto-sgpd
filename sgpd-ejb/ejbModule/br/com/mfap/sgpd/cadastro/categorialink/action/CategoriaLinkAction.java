package br.com.mfap.sgpd.cadastro.categorialink.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface CategoriaLinkAction extends GenericAction {
	List<CategoriaLink> getAll();
}
