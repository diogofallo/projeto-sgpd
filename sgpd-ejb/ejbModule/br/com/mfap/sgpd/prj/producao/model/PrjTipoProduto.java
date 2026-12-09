package br.com.mfap.sgpd.prj.producao.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.pesquisa.model.PrjCategoriaPesquisa;

@Entity @Table(name="prj_tipo_produto")
public class PrjTipoProduto implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@ManyToOne @JoinColumn(name="id_categoria_pesquisa")
	private PrjCategoriaPesquisa categoriaPesquisa;
	
	@Column(name="complementar")
	private String complementar;
	
	public PrjTipoProduto() { }
	
	public PrjTipoProduto(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public PrjCategoriaPesquisa getCategoriaPesquisa() { return categoriaPesquisa; }
	public void setCategoriaPesquisa(PrjCategoriaPesquisa categoriaPesquisa) { this.categoriaPesquisa = categoriaPesquisa; }

	public String getComplementar() { return complementar; }
	public void setComplementar(String complementar) { this.complementar = complementar; }
}
