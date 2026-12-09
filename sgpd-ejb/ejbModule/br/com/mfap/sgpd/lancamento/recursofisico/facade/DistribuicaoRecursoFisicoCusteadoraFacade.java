package br.com.mfap.sgpd.lancamento.recursofisico.facade;

import javax.ejb.Local;

import br.com.mfap.sgpd.lancamento.recursofisico.model.DistribuicaoRecursoFisicoCusteadora;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface DistribuicaoRecursoFisicoCusteadoraFacade extends GenericFacade<DistribuicaoRecursoFisicoCusteadora> {
	DistribuicaoRecursoFisicoCusteadora findDistribuicao(PrjProjetoRecurso projetoRecurso, PrjProjetoEntidade projetoEntidade, PrjCicloProjeto prjCicloProjeto);
}
