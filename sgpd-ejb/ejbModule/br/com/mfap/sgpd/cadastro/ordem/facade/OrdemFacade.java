package br.com.mfap.sgpd.cadastro.ordem.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.template.GenericFacade;

@Local
public interface OrdemFacade extends GenericFacade<Ordem> {
	List<Ordem> findByDescricaoAndTipo(String descricao, TipoCentroCusto tipoCentroCusto);
	
	List<Ordem> findDespesa();
	List<Ordem> findInvestimento();
}
