package br.com.mfap.sgpd.acompanhamento.arquivo.action;

import javax.ejb.Local;
import javax.faces.event.ActionEvent;

import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface ArquivoAction extends GenericAction {
	void actionSelect(ActionEvent evt);
	
	String back();
}
