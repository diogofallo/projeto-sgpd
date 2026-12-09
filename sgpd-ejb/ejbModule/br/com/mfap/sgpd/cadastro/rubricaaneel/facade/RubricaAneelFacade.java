package br.com.mfap.sgpd.cadastro.rubricaaneel.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface RubricaAneelFacade extends GenericFacade<PrjRubricaMenor> {
	List<PrjRubricaMenor> findByDescricao(String descricao);
	List<PrjRubricaAneel> findAllRubricaAneel();
	List<PrjRubricaMenor> findRubricaByTipo(String tipo);
}
