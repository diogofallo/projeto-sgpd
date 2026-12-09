package br.com.mfap.sgpd.cadastro.materialapoio.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.usuario.model.Usuario;
import br.com.mfap.sgpd.util.Utilits;

@Entity @Table(name="material_apoio") @SequenceGenerator(name="seq_id_material_apoio", sequenceName="seq_id_material_apoio")
public class MaterialApoio implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_material_apoio")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_usuario")
	private Usuario usuario;
	
	@Column(name="data")
	private Date data;
	
	@Column(name="descricao")
	private String descricao;
	
	@Column(name="arquivo_nome")
	private String arquivoNome;
	
	@Lob @Basic(fetch=FetchType.LAZY) @Column(name="arquivo", columnDefinition="BLOB")
	private byte[] arquivo;
	
	public MaterialApoio() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public Usuario getUsuario() { return usuario; }
	public void setUsuario(Usuario usuario) { this.usuario = usuario; }

	public Date getData() { return data; }
	public void setData(Date data) { this.data = data; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }
	
	public String getArquivoNome() { return arquivoNome; }
	public void setArquivoNome(String arquivoNome) { this.arquivoNome = Utilits.formatFileName(arquivoNome); }

	public byte[] getArquivo() { return arquivo; }
	public void setArquivo(byte[] arquivo) { this.arquivo = arquivo; }
}
