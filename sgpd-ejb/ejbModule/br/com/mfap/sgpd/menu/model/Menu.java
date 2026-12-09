package br.com.mfap.sgpd.menu.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.jboss.seam.annotations.Name;

import br.com.mfap.sgpd.cadastro.materialapoio.model.MaterialApoio;
import br.com.mfap.sgpd.grupopermissao.model.GrupoPermissao;

@Entity @Name("menu") @Table(name="MENU")
public class Menu implements Serializable {
	@Id @Column(name="ID")
	private Integer id;

	@Column(name="NOME")
	private String nome;

	@Column(name="ACTION")
	private String action;

	@Column(name="ORDEM")
	private Integer ordem;
	
	@ManyToOne @JoinColumn(name="ID_MENU_PAI")
	private Menu menuPai;

	@OneToMany(mappedBy="menuPai")
	private List<Menu> childrenList;
	
	@OneToMany(mappedBy="menu")
	private List<GrupoPermissao> permissaoList;
	
	@Transient
	private MaterialApoio materialApoio;

	@Transient
	private boolean selecionado;
	public boolean getSelecionado() { return this.selecionado; }
	public void setSelecionado(boolean selecionado) { this.selecionado = selecionado; }

	public Menu() { }

	public Integer getId() { return this.id; }
	public void setId(Integer id) { this.id = id; }

	public String getNome() { return this.nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String getAction() { return this.action; }
	public void setAction(String action) { this.action = action; }

	public Menu getMenuPai() { return this.menuPai; }
	public void setMenuPai(Menu menuPai) { this.menuPai = menuPai; }

	public List<Menu> getChildrenList() { return this.childrenList; }
	public void setChildrenList(List<Menu> chidrentList) { this.childrenList = chidrentList; }

	public List<GrupoPermissao> getPermissaoList() { return permissaoList; }
	public void setPermissaoList(List<GrupoPermissao> permissaoList) { this.permissaoList = permissaoList; }
	
	public Integer getOrdem() {	return ordem; }
	public void setOrdem(Integer ordem) { this.ordem = ordem; }
	
	public MaterialApoio getMaterialApoio() { return materialApoio; }
	public void setMaterialApoio(MaterialApoio materialApoio) { this.materialApoio = materialApoio; }

	public boolean equals(Object o) {
		if(o instanceof Menu) {
			Menu m = (Menu) o;
			return m.getId().equals(id);
		}
		
		return false;
	}
	
	public String toString() {
		return nome;
	}
}
