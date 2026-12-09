package br.com.mfap.sgpd.relatorio.td_pub.model;


public class RelatorioPublicacaoDados {
	
	private String projeto;
	private String periodo;
	private String tipo;
	private String evento;
	private String local;
	private String artigo;
	private String arquivo_nome;
	
	public RelatorioPublicacaoDados(String periodo, String tipo, String evento,
			String local, String artigo, String projeto, String arquivo_nome) {
		
		this.projeto = projeto;
		this.periodo = periodo;
		this.tipo = tipo;
		this.evento = evento;
		this.local = local;
		this.artigo = artigo;
		this.arquivo_nome = arquivo_nome;
		
	}
	
	public RelatorioPublicacaoDados() {
		
	}
	
	
	public String getProjeto() {
		return projeto;
	}

	public void setProjeto(String projeto) {
		this.projeto = projeto;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getEvento() {
		return evento;
	}

	public void setEvento(String evento) {
		this.evento = evento;
	}

	public String getLocal() {
		return local;
	}

	public void setLocal(String local) {
		this.local = local;
	}

	public String getArtigo() {
		return artigo;
	}

	public void setArtigo(String artigo) {
		this.artigo = artigo;
	}

	public String getArquivo_nome() {
		return arquivo_nome;
	}

	public void setArquivo_nome(String arquivo_nome) {
		this.arquivo_nome = arquivo_nome;
	}

	
}
