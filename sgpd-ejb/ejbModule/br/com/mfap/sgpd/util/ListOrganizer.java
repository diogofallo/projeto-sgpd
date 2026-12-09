package br.com.mfap.sgpd.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class ListOrganizer {
	public static List organizeList(List source, List target) {
		if(source == null || target == null) {
			return null;
		} else {
			List ret = new ArrayList();
			
			for(Object oSource : source) {
				boolean add = true;
				for(Object oTarget : target) {
					if(oTarget.equals(oSource)) {
						add = false;
						break;
					}
				}
				
				if(add)
					ret.add(oSource);
			}
			
			return ret;
		}
	}
	public static List cloneList(List source){
		
		if(source==null)
			return null;
		
		List result = new ArrayList();
		for(Object o : source){
			result.add(o);
		}
		return result;
	}
	public static List markedRemove(List before, List after){
		List l = ListOrganizer.cloneList(before);
		if(l != null && after != null)
			l.removeAll(after);
		
		return l;
	}
	public static List markedAdd(List before, List after){
		List l = ListOrganizer.cloneList(after);
		if(l != null && before != null)
			l.removeAll(before);
		
		return l;
	}
	public static void removeNullIds(List lista) throws Exception{
		ArrayList remove = new ArrayList();
		for(Object o : lista){
			Method mt = o.getClass().getMethod("getId");
			if(mt.invoke(o) == null){
				remove.add(o);
			}				
		}
		
		for(Object o : remove){
			lista.remove(o);
		}
	}
}
