package br.com.mfap.sgpd.web.converter;

import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import org.richfaces.component.html.HtmlOrderingList;

public class ListConverter implements Converter {
	
	public String getAsString(FacesContext arg0, UIComponent component, Object value) {
		/*System.out.println("=== AsString");
		System.out.println("=== " + component.getClass() + " - " + component);
		System.out.println("=== " + value.getClass() + " - " + value);*/
		
		return value == null ? null : value.toString();
	}
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		HtmlOrderingList list = (HtmlOrderingList) component;
		
		if(list.getValue() != null) {
			for(Object o : (List)list.getValue()) {
				if(o.toString().equals(value)) {
					return o;
				}
			}
		}
		
		return null;
	}
}
