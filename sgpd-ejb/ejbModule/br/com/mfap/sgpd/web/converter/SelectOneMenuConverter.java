package br.com.mfap.sgpd.web.converter;

import java.lang.reflect.Field;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UISelectItem;
import javax.faces.component.UISelectItems;
import javax.faces.component.html.HtmlSelectOneMenu;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.model.SelectItem;
import javax.persistence.Id;

public class SelectOneMenuConverter implements Converter {

	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		if(component != null && value != null) {
			HtmlSelectOneMenu selectOneMenu = (HtmlSelectOneMenu) component;
			
			for(Object c : selectOneMenu.getChildren()) {
				if(c instanceof UISelectItem) {
					UISelectItem item = (UISelectItem) c;
				
					if(item.getItemValue() != null) {
						for(Field f : item.getItemValue().getClass().getDeclaredFields()) {
							try {
								 Object o = f.getAnnotation(Id.class);
								 if(o != null) {
									 Object ret = item.getItemValue().getClass()
									 	.getMethod("get" + f.getName().toUpperCase().charAt(0) + f.getName().substring(1))
									 	.invoke(item.getItemValue());
									 
									 if(ret != null && ret.toString().equals(value)) {
										 return item.getItemValue(); 
									 }
								 }
							} catch(Exception e) { }
						}
					}
				}else if(c instanceof UISelectItems) {
					UISelectItems items = (UISelectItems) c;
					if(items.getValue() instanceof List) {
						List l = (List) items.getValue();
						for(Object obj : l) {
							Object item = ((SelectItem)obj).getValue();
							for(Field f : item.getClass().getDeclaredFields()) {
								try {
									 Object o = f.getAnnotation(Id.class);
									 if(o != null) {
										 Object ret = item.getClass()
										 	.getMethod("get" + f.getName().toUpperCase().charAt(0) + f.getName().substring(1))
										 	.invoke(item);
										 
										 if(ret != null && ret.toString().equals(value)) {
											 return item; 
										 }
									 }
								} catch(Exception e) { }
							}
						}
					}
				}
			}
		}
		
		return null;
	}

	public String getAsString(FacesContext context, UIComponent component, Object value) {
		if(value == null)
			return null;
		
		for(Field f : value.getClass().getDeclaredFields()) {
			try {
				 Object o = f.getAnnotation(Id.class);
				 if(o != null) {
					 return value.getClass()
					 	.getMethod("get" + f.getName().toUpperCase().charAt(0) + f.getName().substring(1))
					 	.invoke(value).toString();
				 }
			} catch(Exception e) { }
		}
		
		return null;
	}
	
}
