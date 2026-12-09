package br.com.mfap.sgpd.noticia.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.LazyToOneOption;

import br.com.mfap.sgpd.util.Utilits;

@Entity @Table(name="NOTICIA") @SequenceGenerator(name="seq", sequenceName="seq_id_noticia")
public class Noticia implements Serializable {
	@Id @Column(name="ID") @GeneratedValue(generator="seq")
	private Integer id;
	
	@Column(name="CODIGO")
	private String codigo;
	
	@Column(name="DATA_VALIDADE")
	private Date dataValidade;
	
	@Column(name="TITULO")
	private String titulo;
	
	/*@Lob @Basic(fetch=FetchType.LAZY) @Column(name="DESCRICAO")
	private Clob descricao;*/
	
	@Column(name="DESCRICAO")
	private String descricao;
	
	@Column(name="arquivo_nome")
	private String arquivoNome;
	
	@OneToMany(mappedBy="noticia", fetch=FetchType.LAZY, cascade=CascadeType.ALL)
	private List<NoticiaArquivo> noticiaArquivo;
	
	public Noticia() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getCodigo() { return codigo; }
	public void setCodigo(String codigo) { this.codigo = codigo; }

	public Date getDataValidade() { return dataValidade; }
	public void setDataValidade(Date dataValidade) { this.dataValidade = dataValidade; }

	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public String getArquivoNome() { return arquivoNome; }
	public void setArquivoNome(String arquivoNome) { this.arquivoNome = Utilits.formatFileName(arquivoNome); }
	
	public List<NoticiaArquivo> getNoticiaArquivo() { return noticiaArquivo; }
	public void setNoticiaArquivo(List<NoticiaArquivo> noticiaArquivo) { this.noticiaArquivo = noticiaArquivo; }

	public byte[] getArquivo() { 
		if(getNoticiaArquivo() == null || getNoticiaArquivo().size() == 0) {
			return null;
		} else {
			return getNoticiaArquivo().get(0).getArquivo();
		}
	}
	
	public void setArquivo(byte[] arquivo) {
		if(noticiaArquivo == null) {
			noticiaArquivo = new ArrayList<NoticiaArquivo>();
		}
		
		if(noticiaArquivo.size() == 0) {
			NoticiaArquivo na = new NoticiaArquivo();
			na.setNoticia(this);
			
			noticiaArquivo.add(na);
		}
		
		noticiaArquivo.get(0).setArquivo(arquivo); 
	}
}
