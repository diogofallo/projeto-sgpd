package br.com.mfap.sgpd.relatorio.ciclos_pd.model;

public class MemoriasBuscas {
	private String memorias;
	private String memoriasproj;

	public MemoriasBuscas(String where) {
		this.memorias =
			"select c.descricao as tipomemoria, b.descricao as memoria, a.titulo, a.data, a.arquivo_titulo " +
			"from memoria a, tipo_categoria_memoria b, tipo_memoria c " +
			"where a.id_tipo_categoria_memoria = b.id and " +
			"	   b.id_tipo_memoria = c.id " +	where +
			"order by c.descricao, b.descricao";

	}
	
	public MemoriasBuscas() {
		this.memorias = "";
		this.memoriasproj = "";
	}

	public String getMemorias() {
		return memorias;
	}

	public void setMemorias(String where) {
		this.memorias = 
			"select c.descricao as tipomemoria, b.descricao as memoria, a.titulo, a.data, a.arquivo_titulo " +
			"from memoria a, tipo_categoria_memoria b, tipo_memoria c " +
			"where a.id_tipo_categoria_memoria = b.id and " +
			"	   b.id_tipo_memoria = c.id " +	where +
			"order by c.descricao, b.descricao";
	}
	
	public String getMemoriasproj() {
		return memoriasproj;
	}

	public void setMemoriasproj(String where) {
		this.memoriasproj = 
			"select c.descricao as tipomemoria, b.descricao as memoria, a.titulo, a.data, a.arquivo_titulo " +
			"from projeto_memoria a, tipo_categoria_memoria b, tipo_memoria c " +
			"where a.id_tipo_categoria_memoria = b.id and " +
			"	   b.id_tipo_memoria = c.id " +	where +
			"order by c.descricao, b.descricao";
	}

}
