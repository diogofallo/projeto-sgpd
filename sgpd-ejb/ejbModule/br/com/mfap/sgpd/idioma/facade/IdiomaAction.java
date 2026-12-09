package br.com.mfap.sgpd.idioma.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.idioma.model.Idioma;

@Local
public interface IdiomaAction {
	public List<Idioma> getAll();
}
