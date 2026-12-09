package br.com.mfap.sgpd.acompanhamento;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Id;

public class Mes {
	@Id
	private String id;
	private Integer numero;
	private Date date;
	private String label;
	
	public Mes() { }
	
	public Mes(Integer numero, Date date, String label) {
		this.numero = numero;
		this.date = date;
		this.label = label;
	}

	public String getId() {
		try {
			if(date == null) {
				id = "" + numero;
			} else {
				id = new SimpleDateFormat("yyyy_MM").format(date) + "__" + numero;
			}
		} catch(Exception e) { }
		
		return id; 
	}

	public Integer getNumero() { return numero; }
	public void setNumero(Integer numero) { this.numero = numero; }

	public Date getDate() { return date; }
	public void setDate(Date date) { this.date = date; }

	public String getLabel() { return label; }
	public void setLabel(String label) { this.label = label; }
}
