package br.com.mfap.sgpd.lancamento.recursohumano.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.lancamento.recursohumano.model.DistribuicaoRecursoHumano;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface DistribuicaoRecursoHumanoFacade extends GenericFacade<DistribuicaoRecursoHumano> {
	public List<PrjProjetoParticipante> findParticipanteByEntidade(PrjProjetoEntidade projetoEntidade);
	DistribuicaoRecursoHumano findByAk(PrjProjetoEntidade pe, PrjProjetoParticipante pp, PrjCicloProjeto c);
}
