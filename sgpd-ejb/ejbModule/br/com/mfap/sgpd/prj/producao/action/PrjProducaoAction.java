package br.com.mfap.sgpd.prj.producao.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.producao.model.PrjTipoProduto;

@Local
public interface PrjProducaoAction {
	HashMap<Integer, Boolean> getHmPertence();
	
	List<PrjTipoProduto> getProjetoProducaoByCategoria();
}
