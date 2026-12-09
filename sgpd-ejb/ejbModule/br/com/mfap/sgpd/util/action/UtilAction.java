package br.com.mfap.sgpd.util.action;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Local;
import javax.faces.convert.Converter;

import br.com.mfap.sgpd.web.advisor.MenuTreeStateAdvisor;
import br.com.mfap.sgpd.web.advisor.OpenedTreeStateAdvisor;

@Local
public interface UtilAction {
	Converter getSelectOneMenuConverter();
	Converter getListShuttleConverter();
	Converter getListConverter();
	Converter getDoubleConverter();
	Converter getIntConverter();
	
	OpenedTreeStateAdvisor getOpenedTreeStateAdvisor();
	MenuTreeStateAdvisor getMenuTreeStateAdvisor();
	
	HashMap getHmAux();
	
	List sort(List l);
	void destroy();
}
