package br.com.mfap.sgpd.grupo.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.jboss.seam.annotations.Name;

import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;


@Entity @Name("grupo") 
@Table(name="grupo") @SequenceGenerator(name="seq", sequenceName="seq_id_grupo")
public class Grupo implements Serializable {
	@Id @GeneratedValue(generator="seq")
	private Integer id;
	
	@Column(name="nome")
	private String nome;
	
	@OneToMany(mappedBy="grupo", fetch=FetchType.EAGER)
	private List<GrupoPermissao> permissaoList;

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }
	
	public List<GrupoPermissao> getPermissaoList() { return permissaoList; }
	public void setPermissaoList(List<GrupoPermissao> permissaoList) { this.permissaoList = permissaoList; }
	
	public boolean equals(Object o) {
		if(o instanceof Grupo) {
			Grupo g = (Grupo) o;
			if(g.getId().equals(this.id))
				return true;
		}
		
		return false;
	}
	
	public String toString() {
		return nome;
	}
}
