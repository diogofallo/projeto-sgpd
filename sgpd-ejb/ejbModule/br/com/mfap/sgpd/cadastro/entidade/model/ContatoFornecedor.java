package br.com.mfap.sgpd.cadastro.entidade.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="contato_fornecedor") @SequenceGenerator(name="seq_id_contato_fornecedor", sequenceName="seq_id_contato_fornecedor")
public class ContatoFornecedor implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_contato_fornecedor")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_dados_fornecedor")
	private DadosFornecedor dadosFornecedor;
	
	@Column(name="nome")
	private String nome;
	
	@Column(name="tipo")
	private String tipo;
	
	@Column(name="telefone")
	private String telefone;
	
	@Column(name="ramal")
	private String ramal;
	
	@Column(name="email")
	private String email;
	
	@Column(name="url")
	private String url;
	
	public ContatoFornecedor() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public DadosFornecedor getDadosFornecedor() { return dadosFornecedor; }
	public void setDadosFornecedor(DadosFornecedor dadosFornecedor) { this.dadosFornecedor = dadosFornecedor; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String getTipo() { return tipo; }
	public void setTipo(String tipo) { this.tipo = tipo; }

	public String getTelefone() { return this.telefone; }
	public void setTelefone(String telefone) { this.telefone = telefone; }

	public String getRamal() { return ramal; }
	public void setRamal(String ramal) { this.ramal = ramal; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
	
	public Integer getHashCode() {
		return this.hashCode();
	}
}
