package br.com.mfap.sgpd.XML.gestao.programa.programaped.model;

public class ListaGeralStr {
	
	private String id;
	private String nome;
	private String razaosocial;
	private String cnpj;
	private String codigo;
	private int status;
	
	
	


	public ListaGeralStr(String id, String nome, String razaosocial,
			String cnpj, String codigo, int status) {
	
		this.id = id;
		this.nome = nome;
		this.razaosocial = razaosocial;
		this.cnpj = cnpj;
		this.codigo = codigo;
		this.status = status;
	}



	public ListaGeralStr() {
	}
	
	

	public String getRazaosocial() {
		return razaosocial;
	}

	public void setRazaosocial(String razaosocial) {
		this.razaosocial = razaosocial;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	

}
