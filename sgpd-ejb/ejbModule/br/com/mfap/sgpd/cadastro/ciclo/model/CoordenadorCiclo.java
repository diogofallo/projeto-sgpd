package br.com.mfap.sgpd.cadastro.ciclo.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;

@Entity @Table(name="ciclo_coord") @SequenceGenerator(name="seq_id_ciclo_coord", sequenceName="seq_id_ciclo_coord")
public class CoordenadorCiclo implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_ciclo_coord")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_ciclo")
	private Ciclo ciclo;
	
	@OneToOne @JoinColumn(name="id_participante")
	private PrjPessoa pessoa;
	
	@Column(name="ativo")
	private String ativo;
	
	@Column(name="data_inicio")
	private Date dataInicio;
	
	@Column(name="data_fim")
	private Date dataFim;
	
	public CoordenadorCiclo() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public Ciclo getCiclo() { return ciclo; }
	public void setCiclo(Ciclo ciclo) { this.ciclo = ciclo; }

	public PrjPessoa getPessoa() { return pessoa; }
	public void setPessoa(PrjPessoa pessoa) { this.pessoa = pessoa; }

	public String getAtivo() { return ativo; }
	public void setAtivo(String ativo) { this.ativo = ativo; }

	public Date getDataInicio() { return dataInicio; }
	public void setDataInicio(Date dataInicio) { this.dataInicio = dataInicio; }

	public Date getDataFim() { return dataFim; }
	public void setDataFim(Date dataFim) { this.dataFim = dataFim; }
}
