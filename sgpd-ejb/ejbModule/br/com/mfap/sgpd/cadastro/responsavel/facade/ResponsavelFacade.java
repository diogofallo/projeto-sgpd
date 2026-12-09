package br.com.mfap.sgpd.cadastro.responsavel.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.responsavel.model.Responsavel;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface ResponsavelFacade extends GenericFacade<Responsavel> {
	List<Responsavel> findByNome(String nome);
}
