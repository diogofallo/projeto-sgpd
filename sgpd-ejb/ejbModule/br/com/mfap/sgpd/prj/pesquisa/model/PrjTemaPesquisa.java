package br.com.mfap.sgpd.prj.pesquisa.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Entity @Table(name="prj_tema_pesquisa")
public class PrjTemaPesquisa implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@OneToMany(mappedBy="temaPesquisa")
	private List<PrjProjeto> projetoList;
	
	public PrjTemaPesquisa() { }
	
	public PrjTemaPesquisa(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public List<PrjProjeto> getProjetoList() { return projetoList; }
	public void setProjetoList(List<PrjProjeto> projetoList) { this.projetoList = projetoList; }
}
