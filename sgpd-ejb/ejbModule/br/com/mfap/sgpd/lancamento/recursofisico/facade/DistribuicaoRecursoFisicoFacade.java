package br.com.mfap.sgpd.lancamento.recursofisico.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisico;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface DistribuicaoRecursoFisicoFacade extends GenericFacade<DistribuicaoRecursoFisico> {
	 List<DistribuicaoRecursoFisico> findDistribuicaoByRecurso(PrjProjetoRecurso recurso) throws Exception;
}
