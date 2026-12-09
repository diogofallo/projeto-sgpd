package br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.facade;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoFisico;
import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model.LancamentoRecursoHumano;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface LancamentoEconomicoFacade extends GenericFacade {
	static String FISICO_DIRETO = "DIRETO";
	static String FISICO_TERCEIRO = "TERCEIRO";
	
	LancamentoRecursoHumano findLancamentoRecursoHumano(PrjProjetoParticipante recursoHumano, PrjCicloProjeto prjCicloProjeto, Integer mes) throws Exception;
	LancamentoRecursoFisico findLancamentoRecursoFisico(PrjProjetoRecurso recursoFisico, PrjCicloProjeto prjCicloProjeto, Integer mes, String tipo) throws Exception;
}
