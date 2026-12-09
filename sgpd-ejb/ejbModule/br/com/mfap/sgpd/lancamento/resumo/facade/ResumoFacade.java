package br.com.mfap.sgpd.lancamento.resumo.facade;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjValorRubricaCicloEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;

@Local
public interface ResumoFacade {
	PrjValorRubricaCicloEntidade findValorRubricaCicloEntidade(PrjRubricaAneel rubricaAneel, PrjProjetoEntidade projetoEntidade, PrjCicloProjeto cicloProjeto);
	Double getValorDistribuicaoHumano(PrjProjetoEntidade projetoEntidade, PrjCicloProjeto prjCicloProjeto);
	Double getValorDistribuicaoFisico(PrjProjetoEntidade projetoEntidade, PrjCicloProjeto prjCicloProjeto, PrjRubricaAneel rubricaAneel);
}
