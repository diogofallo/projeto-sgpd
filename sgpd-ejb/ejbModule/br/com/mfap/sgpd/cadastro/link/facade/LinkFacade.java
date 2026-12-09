package br.com.mfap.sgpd.cadastro.link.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.categorialink.model.CategoriaLink;
import br.com.mfap.sgpd.cadastro.link.model.Link;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface LinkFacade extends GenericFacade<Link> {
	List<Link> findByTituloAndCategoria(String titulo, CategoriaLink categoria);
}
