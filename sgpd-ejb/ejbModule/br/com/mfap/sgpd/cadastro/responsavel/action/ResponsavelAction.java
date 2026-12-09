package br.com.mfap.sgpd.cadastro.responsavel.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.responsavel.model.Responsavel;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface ResponsavelAction extends GenericAction {
	List<Responsavel> getAll();
}
