package br.com.mfap.sgpd.web.converter;

import java.text.NumberFormat;
import java.util.Locale;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.ConverterException;

public class DoubleConverter implements Converter {
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String valor) throws ConverterException {  
		if(valor == null || valor.toString().trim().equals("")){  
			return 0.0d;
		} else {  
			try {
				valor = valor.replace(".", "").replace(",", ".");
				return new Double(valor);  
			}catch (Exception e) {  
				throw new ConverterException("Valor incorreto");
			}
		}
	}
   
	public String getAsString(FacesContext arg0, UIComponent arg1, Object valorTela) throws ConverterException {
		if(valorTela == null || valorTela.toString().trim().equals("")){  
			return "0,00";  
		} else {
			NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));  
			nf.setMinimumFractionDigits(2);
			
			return nf.format(Double.valueOf(valorTela.toString()));  
		}
	}
}
