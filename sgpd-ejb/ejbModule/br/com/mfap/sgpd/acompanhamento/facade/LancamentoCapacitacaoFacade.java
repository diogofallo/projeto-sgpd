package br.com.mfap.sgpd.acompanhamento.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.capacitacao.model.LancamentoCapacitacao;
import br.com.mfap.sgpd.acompanhamento.capacitacao.model.TipoCapacitacao;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface LancamentoCapacitacaoFacade extends GenericFacade<LancamentoCapacitacao> {
	List<TipoCapacitacao> findAllTipoCapacitacao();
	LancamentoCapacitacao findLancamentoCapacitacao(PrjCicloProjeto prjCicloProjeto, Integer mes, TipoCapacitacao tipoCapacitacao);
}
