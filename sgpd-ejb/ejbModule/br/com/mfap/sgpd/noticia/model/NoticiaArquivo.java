package br.com.mfap.sgpd.noticia.model;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="noticia_arquivo") @SequenceGenerator(name="seq_id_noticia_arquivo", sequenceName="seq_id_noticia_arquivo")
public class NoticiaArquivo {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_noticia_arquivo")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_noticia")
	private Noticia noticia;
	
	@Lob @Basic(fetch=FetchType.LAZY) @Column(name="arquivo")
	private byte[] arquivo;
	
	public NoticiaArquivo() { }

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Noticia getNoticia() {
		return noticia;
	}

	public void setNoticia(Noticia noticia) {
		this.noticia = noticia;
	}

	public byte[] getArquivo() {
		return arquivo;
	}

	public void setArquivo(byte[] arquivo) {
		this.arquivo = arquivo;
	}
}
