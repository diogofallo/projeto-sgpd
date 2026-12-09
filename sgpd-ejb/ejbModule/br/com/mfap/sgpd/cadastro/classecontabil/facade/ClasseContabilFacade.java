package br.com.mfap.sgpd.cadastro.classecontabil.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.classecontabil.model.Aplicacao;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface ClasseContabilFacade extends GenericFacade<ClasseContabil> {
	List<ClasseContabil> findByRubricaAndDescricao(String descricao, PrjRubricaMenor rubricaMenor);
	
	List<Aplicacao> findAllAplicacao();
}
