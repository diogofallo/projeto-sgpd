package br.com.mfap.sgpd.cadastro.centrocusto.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface CentroCustoFacade extends GenericFacade<CentroCusto> {
	List<CentroCusto> findByDescricaoAndTipo(String descricao, TipoCentroCusto tipoCentroCusto);
	
	List<TipoCentroCusto> findAllTipo();
	
	List<CentroCusto> findDespesa();
	List<CentroCusto> findInvestimento();
}
