package br.com.mfap.sgpd.cadastro.materialapoio.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.materialapoio.model.MaterialApoio;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface MaterialApoioFacade extends GenericFacade<MaterialApoio> {
	List<MaterialApoio> findByDescricao(String descricao);
}
