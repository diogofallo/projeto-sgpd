package br.com.mfap.sgpd.prj.beneficio.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.beneficio.model.PrjBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjTipoBeneficio;

@Local
public interface PrjBeneficioAction {
	List<PrjTipoBeneficio> getTipoBeneficioList();
	
	HashMap<Integer, List<PrjBeneficio>> getHmBeneficio();
	HashMap<Integer, Boolean> getHmPertence();
	
	HashMap<Integer, String> getHmComplemento();
	HashMap<Integer, Integer> getHmQuantidade();
	
	void destroy();
}
