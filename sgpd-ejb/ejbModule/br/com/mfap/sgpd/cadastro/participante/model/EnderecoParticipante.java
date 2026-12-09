package br.com.mfap.sgpd.cadastro.participante.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.municipio.model.PrjUf;

@Entity @Table(name="endereco_participante") @SequenceGenerator(name="seq_id_endereco_participante", sequenceName="seq_id_endereco_participante")
public class EnderecoParticipante implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_endereco_participante")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_participante_sgpd")
	private ParticipanteSgpd participanteSgpd;
	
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
	
	public EnderecoParticipante() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public ParticipanteSgpd getParticipanteSgpd() { return participanteSgpd; }
	public void setParticipanteSgpd(ParticipanteSgpd participanteSgpd) { this.participanteSgpd = participanteSgpd; }

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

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
}
