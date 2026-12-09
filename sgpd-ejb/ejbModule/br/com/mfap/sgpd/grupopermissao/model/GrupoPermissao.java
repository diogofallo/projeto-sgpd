package br.com.mfap.sgpd.grupopermissao.model;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.grupo.model.Grupo;
import br.com.mfap.sgpd.menu.model.Menu;

@Entity
@Table(name="GRUPO_PERMISSAO") @SequenceGenerator(name="seq", sequenceName="seq_id_grupo_permissao")
public class GrupoPermissao implements Serializable {
	@Id @GeneratedValue(generator="seq")
	private Integer id;

	private String alterar;

	@ManyToOne @JoinColumn(name="ID_MENU")
	private Menu menu;

	private String visualizar;

	private String inserir;

	@ManyToOne @JoinColumn(name="ID_GRUPO")
	private Grupo grupo;

	private String remover;

	public GrupoPermissao() { }

	public Integer getId() { return this.id; }
	public void setId(Integer id) { this.id = id; }

	public Menu getMenu() { return this.menu; }
	public void setMenu(Menu menu) { this.menu = menu; }
	
	public Grupo getGrupo() { return this.grupo; }
	public void setGrupo(Grupo grupo) { this.grupo = grupo; }
	
	public String getAlterar() { return this.alterar; }
	public void setAlterar(String alterar) { this.alterar = alterar; }

	public String getInserir() { return this.inserir; }
	public void setInserir(String inserir) { this.inserir = inserir; }

	public String getRemover() { return this.remover; }
	public void setRemover(String remover) { this.remover = remover; }
	
	public String getVisualizar() { return this.visualizar; }
	public void setVisualizar(String visualizar) { this.visualizar = visualizar; }
	
	public boolean isBAlterar() { return (this.alterar != null && this.alterar.equals("S")); }
	public void setBAlterar(boolean bAlterar) { this.alterar = (bAlterar ? "S" : "N"); }

	public boolean getBInserir() { return (this.inserir != null && this.inserir.equals("S")); }
	public void setBInserir(boolean bInserir) { this.inserir = (bInserir ? "S" : "N"); }

	public boolean getBRemover() { return (this.remover != null && this.remover.equals("S")); }
	public void setBRemover(boolean bRemover) { this.remover = (bRemover ? "S" : "N"); }
	
	public boolean getBVisualizar() { return (this.visualizar != null && this.visualizar.equals("S")); }
	public void setBVisualizar(boolean bVisualizar) { this.visualizar = (bVisualizar ? "S" : "N"); }
}
