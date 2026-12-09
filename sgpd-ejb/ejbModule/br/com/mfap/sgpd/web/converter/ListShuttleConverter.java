package br.com.mfap.sgpd.web.converter;

import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import org.richfaces.component.html.HtmlListShuttle;

public class ListShuttleConverter implements Converter {
	
	public String getAsString(FacesContext arg0, UIComponent component, Object value) {
		/*System.out.println("=== AsString");
		System.out.println("=== " + component.getClass() + " - " + component);
		System.out.println("=== " + value.getClass() + " - " + value);*/
		
		return value == null ? null : value.toString();
	}
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		HtmlListShuttle list = (HtmlListShuttle) component;
		
		if(list.getSourceValue() != null) {
			for(Object o : (List)list.getSourceValue()) {
				if(o.toString().equals(value)) {
					return o;
				}
			}
		}
		
		if(list.getTargetValue() != null) {
			for(Object o : (List)list.getTargetValue()) {
				if(o.toString().equals(value)) {
					return o;
				}
			}
		}
		
		return null;
	}
}
