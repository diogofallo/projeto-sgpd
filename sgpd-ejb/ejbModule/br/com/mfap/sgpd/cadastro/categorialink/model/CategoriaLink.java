package br.com.mfap.sgpd.cadastro.categorialink.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.link.model.Link;

@Entity @Table(name="categoria_link") @SequenceGenerator(name="seq_id_categoria_link", sequenceName="seq_id_categoria_link")
public class CategoriaLink implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_categoria_link")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@OneToMany(mappedBy="categoriaLink")
	private List<Link> linkList;
	
	public CategoriaLink() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public List<Link> getLinkList() { return linkList; }
	public void setLinkList(List<Link> linkList) { this.linkList = linkList; }
	
	public boolean getContemLinks() {
		return linkList.size() != 0;
	}
	
	public boolean equals(Object o) {
		if(o instanceof CategoriaLink) {
			CategoriaLink c = (CategoriaLink)o;
			if(c.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
