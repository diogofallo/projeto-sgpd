package br.com.mfap.sgpd.cadastro.centrocusto.action;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;
import br.com.mfap.sgpd.template.GenericAction;

@Local
public interface CentroCustoAction extends GenericAction {
	List<TipoCentroCusto> getAllTipoCentroCusto();
	List<CentroCusto> getAllCentroCusto();
}
