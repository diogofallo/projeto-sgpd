package br.com.mfap.sgpd.web.lov;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;
import javax.faces.event.ActionEvent;

@Local
public interface LovAction {
	HashMap getHmFilter();
	void setHmFilter(HashMap hmFilter);
	
	List getFilterList();
	
	void filter();
	void reset(ActionEvent evt) throws Exception;
	void destroy();
}
