package br.com.mfap.sgpd.cadastro.rubricaaneel.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface RubricaAneelAction extends GenericAction {
	List<PrjRubricaMenor> getAll();
	List<PrjRubricaAneel> getAllRubricaAneel();
	void begin();
}
