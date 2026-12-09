package br.com.mfap.sgpd.prj.area.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;

import br.com.mfap.sgpd.prj.area.model.PrjArea;

@Local
public interface PrjAreaAction {
	List<PrjArea> getRoots();

	HashMap<Integer, Boolean> getHmExiste();
	HashMap<Integer, Boolean> getHmPredominante(); 
	
	void reset();
	void destroy();
}
