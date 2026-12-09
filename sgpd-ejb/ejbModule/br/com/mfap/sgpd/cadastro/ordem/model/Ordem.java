package br.com.mfap.sgpd.cadastro.ordem.model;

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

import br.com.mfap.sgpd.cadastro.centrocusto.model.TipoCentroCusto;
import br.com.mfap.sgpd.cadastro.responsavel.model.Responsavel;

@Entity @Table(name="ordem") @SequenceGenerator(name="seq_id_ordem", sequenceName="seq_id_ordem")
public class Ordem implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_ordem")
	private Integer id;
	
	@Column(name="numero")
	private String numero;
	
	@ManyToOne @JoinColumn(name="id_tipo_centro_custo")
	private TipoCentroCusto tipoCentroCusto;
	
	@ManyToOne @JoinColumn(name="id_responsavel")
	private Responsavel responsavel;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="data_abertura")
	private Date dataAbertura;
	
	@Column(name="data_encerramento")
	private Date dataEncerramento;
	
	public Ordem() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNumero() { return numero; }
	public void setNumero(String numero) { this.numero = numero; }

	public String getNumerodescricao() { 
		return (numero + " (" + descricao + ")"); 
	}
	public void setNumerodescricao(String numerodescricao) { }

	public TipoCentroCusto getTipoCentroCusto() { return tipoCentroCusto; }
	public void setTipoCentroCusto(TipoCentroCusto tipoCentroCusto) { this.tipoCentroCusto = tipoCentroCusto; }
	
	public Responsavel getResponsavel() { return responsavel; }
	public void setResponsavel(Responsavel responsavel) { this.responsavel = responsavel; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public Date getDataAbertura() { return dataAbertura; }
	public void setDataAbertura(Date dataAbertura) { this.dataAbertura = dataAbertura; }

	public Date getDataEncerramento() { return dataEncerramento; }
	public void setDataEncerramento(Date dataEncerramento) { this.dataEncerramento = dataEncerramento; }
	
	public boolean equals(Object obj) {
		if(obj instanceof Ordem) {
			Ordem o = (Ordem) obj;
			if(o.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
