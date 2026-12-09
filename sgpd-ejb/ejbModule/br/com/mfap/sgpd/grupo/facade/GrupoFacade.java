package br.com.mfap.sgpd.grupo.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface GrupoFacade extends GenericFacade<Grupo> {
	List<Grupo> findByName(String name);
}
