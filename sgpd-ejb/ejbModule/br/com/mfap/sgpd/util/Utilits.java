package br.com.mfap.sgpd.util;

import java.io.File;
import java.lang.reflect.Field;
import java.util.Date;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIParameter;
import javax.persistence.Id;

import org.jboss.aspects.dbc.condition.parser.ForAllExpression;

public class Utilits {
	public static Object findByHash(List list, Integer hashCode) {
		if(list != null && hashCode != null) {
			for(Object o : list) {
				if(o.hashCode() == hashCode.intValue()) {
					return o;
				}
			}
		}
		
		return null;
	}
	
	public static Object findParamByName(UIComponent comp, String name) {
		if(comp.getChildCount() > 0) {
			for(Object o : comp.getChildren()) {
				if(o instanceof UIParameter) {
					UIParameter p = (UIParameter) o;
					if(p.getName().equals(name)) {
						return p.getValue();
					}
				}
			}
		}
		
		return null;
	}
	
	public static String findIdMethod(Class clazz) {
		for(Field f : clazz.getDeclaredFields()) {
			if(f.getAnnotation(Id.class) != null) {
				return f.getName();
			}
		}
		
		return null;
	}
	
	public static String formatFileName(String fileName) {
		String s = File.separator;
		
		if(fileName != null && fileName.contains(s)) {
			fileName = fileName.substring(fileName.lastIndexOf(s) + 1);
		}
		
		return fileName;
	}
	
	
	/**
	 * Estamos testando se as datas estão ordenadas em qual direção?
	 * @author Fernando Girotto.
	 */
	public enum DateOrder {CRESCENT, DECRESCENT};
	
	/**
	 * Testa se uma série de datas estão corretamente ordenadas.
	 * 
	 * @param ordering Qual ordem vamos testar?
	 * @param dates Datas que precisam ser testadas.
	 * @return true se as datas estiverem corretamente ordenadas.
	 */
	public static boolean areDatesOrdered(DateOrder ordering, Date ...dates) {
	
		boolean result = true;
		Date previous = null;
		
		for (Date date : dates) {
			if (date == null) continue;
			if (previous == null) previous = date;
			
			result &= (date.equals(previous))
					|| (date.after(previous) && ordering == DateOrder.CRESCENT)
					|| (date.before(previous) && ordering == DateOrder.DECRESCENT);

			previous = date;
		}
		return result;
	}
}
