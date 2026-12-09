package br.com.mfap.sgpd.acompanhamento.arquivo.model;

import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.util.Utilits;

@Entity @Table(name="acompanhamento_arquivos") @SequenceGenerator(name="seq_id_acompanhamento_arquivos", sequenceName="seq_id_acompanhamento_arquivos")
public class Arquivo {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_acompanhamento_arquivos")
	private Integer id;
	
	@Column(name="origem")
	private String origem;
	
	@Column(name="id_origem")
	private Integer idOrigem;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="data")
	private Date data;
	
	@Column(name="arquivo_nome")
	private String arquivoNome;
	
	@Lob @Basic(fetch=FetchType.LAZY) @Column(name="arquivo")
	private byte[] arquivo;
	
	public Arquivo() { }

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getOrigem() {
		return origem;
	}

	public void setOrigem(String origem) {
		this.origem = origem;
	}

	public Integer getIdOrigem() {
		return idOrigem;
	}

	public void setIdOrigem(Integer idOrigem) {
		this.idOrigem = idOrigem;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public String getArquivoNome() {
		return arquivoNome;
	}

	public void setArquivoNome(String arquivoNome) {
		this.arquivoNome = Utilits.formatFileName(arquivoNome);
	}

	public byte[] getArquivo() {
		return arquivo;
	}

	public void setArquivo(byte[] arquivo) {
		this.arquivo = arquivo;
	}
}
