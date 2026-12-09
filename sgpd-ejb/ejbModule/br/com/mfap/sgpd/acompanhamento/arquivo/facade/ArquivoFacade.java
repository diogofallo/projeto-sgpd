package br.com.mfap.sgpd.acompanhamento.arquivo.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.arquivo.model.Arquivo;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface ArquivoFacade extends GenericFacade<Arquivo> {
	List<Arquivo> findByOrigem(String origem, Integer idOrigem);
}
