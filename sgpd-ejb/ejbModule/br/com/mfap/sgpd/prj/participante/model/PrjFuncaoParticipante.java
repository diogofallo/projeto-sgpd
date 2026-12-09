package br.com.mfap.sgpd.prj.participante.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity @Table(name="prj_funcao_participante")
public class PrjFuncaoParticipante implements Serializable {
	@Id @Column(name="id")
	private Integer id;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="permite_categoria")
	private String permiteCategoria;
	
	@Column(name="numero_maximo")
	private Integer numeroMaximo;
	
	@Column(name="gerente")
	private String gerente;
	
	@Column(name="codigo")
	private String codigo;
	
	@Column(name="xml")
	private int xml;
	
	public PrjFuncaoParticipante() { }
	
	public PrjFuncaoParticipante(Integer id) {
		this.id = id;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getPermiteCategoria() { return permiteCategoria; }
	public void setPermiteCategoria(String permiteCategoria) { this.permiteCategoria = permiteCategoria; }

	public Integer getNumeroMaximo() { return numeroMaximo; }
	public void setNumeroMaximo(Integer numeroMaximo) { this.numeroMaximo = numeroMaximo; }

	public String getGerente() { return gerente; }
	public void setGerente(String gerente) { this.gerente = gerente; }
	
	public boolean getBPermiteCategoria() { return permiteCategoria != null && permiteCategoria.equals("S"); }
	public void setBPermiteCategoria(boolean permiteCategoria) { this.permiteCategoria = (permiteCategoria ? "S" : "N"); }
	
	public boolean getBGerente() { return gerente != null && gerente.equals("S"); }
	public void setBGerente(boolean gerente) { this.gerente = (gerente ? "S" : "N"); }
	
	public String getCodigo() { return codigo; }
	public void setCodigo(String codigo) { this.codigo = codigo; }

	public int getXml() { return xml; }
	public void setXml(Integer xml) { this.xml = xml; }
}
