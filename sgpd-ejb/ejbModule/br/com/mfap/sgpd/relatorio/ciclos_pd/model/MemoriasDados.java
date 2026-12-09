package br.com.mfap.sgpd.relatorio.ciclos_pd.model;

import java.util.Date;

public class MemoriasDados {
	private String tipomemoria;
	private String memoria;
	private String titulo;
	private Date data;
	private String arquivo;
	public String getTipomemoria() {
		return tipomemoria;
	}
	public void setTipomemoria(String tipomemoria) {
		this.tipomemoria = tipomemoria;
	}
	public String getMemoria() {
		return memoria;
	}
	public void setMemoria(String memoria) {
		this.memoria = memoria;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public Date getData() {
		return data;
	}
	public void setData(Date data) {
		this.data = data;
	}
	public String getArquivo() {
		return arquivo;
	}
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
	public MemoriasDados(String tipomemoria, String memoria, String titulo,
			Date data, String arquivo) {
		super();
		this.tipomemoria = tipomemoria;
		this.memoria = memoria;
		this.titulo = titulo;
		this.data = data;
		this.arquivo = arquivo;
	}
	public MemoriasDados() {
		this.tipomemoria = "";
		this.memoria = "";
		this.titulo = "";
		this.data = null;
		this.arquivo = "";
	}

}
