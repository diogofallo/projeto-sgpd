package br.com.mfap.sgpd.web.monthfiled;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.sql.Date;
import java.util.List;

import javax.faces.model.SelectItem;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;

import br.com.mfap.sgpd.usuario.model.Usuario;

@Name("monthField")
public class MonthFieldAction {
	@In(required=false, scope=ScopeType.SESSION)
	private Usuario usuario;
	
	public List<SelectItem> getShortMonths() {
		List<SelectItem> l = new ArrayList<SelectItem>();
		
		if(usuario != null) {
			Calendar c = Calendar.getInstance();
			for(int i=0; i<=11; i++) {
				c.set(Calendar.MONTH, i);
				SelectItem s = new SelectItem(i, c.getDisplayName(Calendar.MONTH, Calendar.SHORT, usuario.getIdioma().getLocale()));
				l.add(s);
			}
		}
		
		return l;
	}
	
	public HashMap getMapShortMonths() {
		HashMap hm = new HashMap();
		
		if(usuario != null) {
			Calendar c = Calendar.getInstance();
			for(int i=0; i<=11; i++) {
				c.set(Calendar.MONTH, i);
				hm.put(i, c.getDisplayName(Calendar.MONTH, Calendar.SHORT, usuario.getIdioma().getLocale()));
			}
		}
		
		return hm;
	}
	
	public static Date getDateValue(Integer month, Integer year) {
		Calendar c = Calendar.getInstance();
		c.set(Calendar.DAY_OF_MONTH, 1);
		c.set(Calendar.MONTH, month);
		c.set(Calendar.YEAR, year);
		
		return new Date(c.getTime().getTime());
	}
	
	public static Integer getMonthValue(Date date) {
		Calendar c = Calendar.getInstance();
		c.setTime(date);
		
		return c.get(Calendar.MONTH);
	}
	
	public static Integer getYearValue(Date date) {
		Calendar c = Calendar.getInstance();
		c.setTime(date);
		
		return c.get(Calendar.YEAR);
	}
	
	public static void populateHashMap(HashMap hm, String nome, Date data) {
		Calendar c = Calendar.getInstance();
		c.setTime(data);
		
		hm.put(nome + "_month", c.get(Calendar.MONTH));
		hm.put(nome + "_year", c.get(Calendar.YEAR));
	}
	
	public static Date dateFromHashMap(HashMap hm, String nome) {
		Integer month = Integer.parseInt(hm.get(nome + "_month").toString());
		Integer year = Integer.parseInt(hm.get(nome + "_year").toString());
		
		return getDateValue(month, year);
	}
}
