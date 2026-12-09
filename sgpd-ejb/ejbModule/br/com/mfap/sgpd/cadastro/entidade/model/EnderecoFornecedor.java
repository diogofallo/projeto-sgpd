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

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.jboss.seam.annotations.ReadOnly;

import br.com.mfap.sgpd.prj.municipio.model.PrjUf;

@Entity @Table(name="endereco_fornecedor") @SequenceGenerator(name="seq_id_endereco_fornecedor", sequenceName="seq_id_endereco_fornecedor")
public class EnderecoFornecedor implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_endereco_fornecedor")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_dados_fornecedor")
	private DadosFornecedor dadosFornecedor;
	
	@Column(name="logradouro")
	private String logradouro;
	
	@Column(name="numero")
	private String numero;
	
	@Column(name="bairro")
	private String bairro;
	
	@Column(name="cep")
	private String cep;
	
	@Column(name="caixa_postal")
	private String caixaPostal;
	
	@Column(name="municipio")
	private String municipio;
	
	@ManyToOne @JoinColumn(name="uf")
	private PrjUf uf;
	
	public EnderecoFornecedor() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public DadosFornecedor getDadosFornecedor() { return dadosFornecedor; }
	public void setDadosFornecedor(DadosFornecedor dadosFornecedor) { this.dadosFornecedor = dadosFornecedor; }

	public String getLogradouro() { return logradouro; }
	public void setLogradouro(String logradouro) { this.logradouro = logradouro; }

	public String getNumero() { return numero; }
	public void setNumero(String numero) { this.numero = numero; }

	public String getBairro() { return bairro; }
	public void setBairro(String bairro) { this.bairro = bairro; }

	public String getCep() { return cep; }
	public void setCep(String cep) { this.cep = cep; }

	public String getCaixaPostal() { return caixaPostal; }
	public void setCaixaPostal(String caixaPostal) { this.caixaPostal = caixaPostal; }

	public String getMunicipio() { return municipio; }
	public void setMunicipio(String municipio) { this.municipio = municipio; }

	public PrjUf getUf() { return uf; }
	public void setUf(PrjUf uf) { this.uf = uf; }
	
	public Integer getHashCode() {
		return this.hashCode();
	}
	
	public boolean equals(Object obj){
		if(obj == null || !( obj instanceof EnderecoFornecedor))
			return false;
		else if ((obj instanceof EnderecoFornecedor) &&
				((EnderecoFornecedor)obj).getId()==null &&
				this.getId()==null &&
				this.hashCode() == obj.hashCode())
			return true;
		else if((obj instanceof EnderecoFornecedor) && 
				((EnderecoFornecedor)obj).getId()!=null &&
				((EnderecoFornecedor)obj).getId().equals(this.getId()))
			return true;
		else 
			return false;
			
	}
}
