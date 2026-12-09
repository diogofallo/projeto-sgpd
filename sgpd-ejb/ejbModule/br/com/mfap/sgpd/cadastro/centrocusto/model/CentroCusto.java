package br.com.mfap.sgpd.cadastro.centrocusto.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.responsavel.model.Responsavel;

@Entity @Table(name="centro_custo") @SequenceGenerator(name="seq_id_centro_custo", sequenceName="seq_id_centro_custo")
public class CentroCusto implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_centro_custo")
	private Integer id;
	
	@Column(name="numero")
	private String numero;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="data_abertura")
	private Date dataAbertura;
	
	@Column(name="data_encerramento")
	private Date dataEncerramento;
	
	@ManyToOne @JoinColumn(name="id_tipo_centro_custo")
	private TipoCentroCusto tipoCentroCusto;
	
	@ManyToOne @JoinColumn(name="id_responsavel")
	private Responsavel responsavel;
	
	public CentroCusto() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNumero() { return numero; }
	public void setNumero(String numero) { this.numero = numero; }

	public String getNumerodescricao() { 
		return (numero + " (" + descricao + ")"); 
	}
	public void setNumerodescricao(String numerodescricao) { }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public Date getDataAbertura() { return dataAbertura; }
	public void setDataAbertura(Date dataAbertura) { this.dataAbertura = dataAbertura; }

	public Date getDataEncerramento() { return dataEncerramento; }
	public void setDataEncerramento(Date dataEncerramento) { this.dataEncerramento = dataEncerramento; }

	public TipoCentroCusto getTipoCentroCusto() { return tipoCentroCusto; }
	public void setTipoCentroCusto(TipoCentroCusto tipoCentroCusto) { this.tipoCentroCusto = tipoCentroCusto; }

	public Responsavel getResponsavel() { return responsavel; }
	public void setResponsavel(Responsavel responsavel) { this.responsavel = responsavel; }
	
	public boolean equals(Object o) {
		if(o instanceof CentroCusto) {
			CentroCusto c = (CentroCusto)o;
			if(c.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
