package br.com.mfap.sgpd.acompanhamento.titularizacao.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;

@Entity @Table(name="prj_titulo_capacitacao") 
public class PrjTituloCapacitacao implements Serializable {
	@Id @Column(name="id") 
	private String id;
	
	@Column(name="codigo")
	private String codigo;
	
	@Column(name="descricao")
	private String descricao;
	
	public PrjTituloCapacitacao() { }

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	public boolean equals(Object o) {
		if(o instanceof PrjTituloCapacitacao) {
			PrjTituloCapacitacao e = (PrjTituloCapacitacao) o;
			if(e.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
