package br.com.mfap.sgpd.prj.entidade.model;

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
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Entity @Table(name="prj_projeto_entidade") @SequenceGenerator(name="seq_id_prj_projeto_entidade", sequenceName="seq_id_prj_projeto_entidade")
public class PrjProjetoEntidade implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_projeto_entidade")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto projeto;
	
	@ManyToOne @JoinColumn(name="id_entidade")
	private PrjEntidade entidade;
	
	@ManyToOne @JoinColumn(name="id_funcao_entidade")
	private PrjFuncaoEntidade funcaoEntidade;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="proponente")
	private String proponente;
	
	@Column(name="flag")
	private String flag;
	
	@ManyToOne @JoinColumn(name="uf")
	private PrjUf uf;
	
	public PrjProjetoEntidade() { 
		flag = "PRJ";
	}
	
	public PrjProjetoEntidade(PrjProjeto projeto, PrjEntidade entidade, PrjFuncaoEntidade funcaoEntidade, String descricao, String proponente) {
		this();
		this.projeto = projeto;
		this.entidade = entidade;
		this.funcaoEntidade = funcaoEntidade;
		this.descricao = descricao;
		this.proponente = proponente;
	}
	
	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getProjeto() { return projeto; }
	public void setProjeto(PrjProjeto projeto) { this.projeto = projeto; }

	public PrjEntidade getEntidade() { return entidade; }
	public void setEntidade(PrjEntidade entidade) { this.entidade = entidade; }

	public PrjFuncaoEntidade getFuncaoEntidade() { return funcaoEntidade; }
	public void setFuncaoEntidade(PrjFuncaoEntidade funcaoEntidade) { this.funcaoEntidade = funcaoEntidade; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getProponente() { return proponente; }
	public void setProponente(String proponente) { this.proponente = proponente; }

	public boolean getBProponente() { return proponente != null && proponente.equals("S"); }
	public void getBProponente(boolean proponente) { this.proponente = (proponente ? "S" : "N"); }

	public String getFlag() { return flag; }
	public void setFlag(String flag) { this.flag = flag; }

	public PrjUf getUf() { return uf; }
	public void setUf(PrjUf uf) { this.uf = uf; }
	
	public boolean equals(Object o) {
		if(o instanceof PrjProjetoEntidade) {
			PrjProjetoEntidade e = (PrjProjetoEntidade) o;
			if(e.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
