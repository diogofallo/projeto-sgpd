package br.com.mfap.sgpd.acompanhamento.lancamentofiscal.facade;

import javax.ejb.Local;

import br.com.mfap.sgpd.acompanhamento.lancamentofiscal.model.LancamentoFiscal;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface LancamentoFiscalFacade extends GenericFacade<LancamentoFiscal> {
	LancamentoFiscal findLancamentoFiscal(PrjRubricaMenor rubricaMenor, PrjCicloProjeto prjCicloProjeto, Integer mes);
}
