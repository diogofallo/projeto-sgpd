package br.com.mfap.sgpd.util.action;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.convert.Converter;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import br.com.mfap.sgpd.web.advisor.MenuTreeStateAdvisor;
import br.com.mfap.sgpd.web.advisor.OpenedTreeStateAdvisor;
import br.com.mfap.sgpd.web.converter.DoubleConverter;
import br.com.mfap.sgpd.web.converter.IntConverter;
import br.com.mfap.sgpd.web.converter.ListShuttleConverter;
import br.com.mfap.sgpd.web.converter.ListConverter;
import br.com.mfap.sgpd.web.converter.SelectOneMenuConverter;

@Stateful @Name("utilAction") @Scope(ScopeType.CONVERSATION)
public class UtilActionBean implements UtilAction {
	private HashMap hmAux;
	
	public HashMap getHmAux() {
		if(hmAux == null)
			hmAux = new HashMap();
		
		return hmAux;
	}

	public Converter getSelectOneMenuConverter() {
		return new SelectOneMenuConverter();
	}

	public Converter getListShuttleConverter() {
		return new ListShuttleConverter();
	}
	
	public Converter getListConverter() {
		return new ListConverter();
	}

	public OpenedTreeStateAdvisor getOpenedTreeStateAdvisor() {
		return new OpenedTreeStateAdvisor();
	}
	
	public MenuTreeStateAdvisor getMenuTreeStateAdvisor() {
		return new MenuTreeStateAdvisor();
	}
	
	public List sort(List l) {
		Collections.sort(l);
		
		return l;
	}
	
	public Converter getDoubleConverter() {
		return new DoubleConverter();
	}
	
	public Converter getIntConverter() {
		return new IntConverter();
	}
	
	@Destroy @Remove
	public void destroy() { }


}
