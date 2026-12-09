package br.com.mfap.sgpd.web.converter;

import java.text.NumberFormat;
import java.util.Locale;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.ConverterException;

public class IntConverter implements Converter {

	public Object getAsObject(FacesContext arg0, UIComponent arg1, String valor)  throws ConverterException{
		if(valor == null || valor.trim().equals("")){
			return 0;
		}else{
			try{
				return Integer.parseInt(valor);
			}catch (NumberFormatException e) {
				enove.Util.addMessageInfo("Digite somente números nos campos de valores");
				return 0;
			}
		}
	}

	public String getAsString(FacesContext arg0, UIComponent arg1, Object valor) throws ConverterException{
		if(valor == null || valor.toString().trim().equals("")){  
			return "0";
		} else {
			NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));
			return nf.format(Integer.valueOf(valor.toString()));
		}
	}
}
