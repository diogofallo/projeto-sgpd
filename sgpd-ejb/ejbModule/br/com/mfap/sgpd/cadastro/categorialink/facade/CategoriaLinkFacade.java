package br.com.mfap.sgpd.cadastro.categorialink.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface CategoriaLinkFacade extends GenericFacade<CategoriaLink> {
	List<CategoriaLink> findByDescricao(String descricao);
	boolean CategoriaTemSites(CategoriaLink categoria);
}
