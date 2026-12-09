package br.com.mfap.sgpd.cadastro.classecontabil.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.classecontabil.model.Aplicacao;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface ClasseContabilAction extends GenericAction {
	List<Aplicacao> getAllAplicacao();
}