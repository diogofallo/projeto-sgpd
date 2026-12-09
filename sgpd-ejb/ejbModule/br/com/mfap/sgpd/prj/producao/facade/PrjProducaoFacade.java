package br.com.mfap.sgpd.prj.producao.facade;

import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.pesquisa.model.PrjCategoriaPesquisa;
import br.com.mfap.sgpd.prj.producao.model.PrjTipoProduto;

@Local
public interface PrjProducaoFacade {
	public List<PrjTipoProduto> findByCategoria(PrjCategoriaPesquisa categoria);
}
