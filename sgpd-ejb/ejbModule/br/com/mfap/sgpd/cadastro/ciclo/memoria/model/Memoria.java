package br.com.mfap.sgpd.cadastro.ciclo.memoria.model;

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

import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.util.Utilits;

@Entity @Table(name="memoria") @SequenceGenerator(name="seq_id_memoria", sequenceName="seq_id_memoria")
public class Memoria implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_memoria")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_ciclo")
	private Ciclo ciclo;
	
	@ManyToOne @JoinColumn(name="id_tipo_categoria_memoria")
	private CategoriaMemoria categoriaMemoria;
	
	@Column(name="titulo")
	private String titulo;
	
	@Column(name="data")
	private Date data;
	
	@Column(name="arquivo_titulo")
	private String arquivoTitulo;
	
	@Lob @Basic(fetch=FetchType.LAZY) @Column(name="arquivo")
	private byte[] arquivo;
	
	public Memoria() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public Ciclo getCiclo() { return ciclo; }
	public void setCiclo(Ciclo ciclo) { this.ciclo = ciclo; }
	
	public CategoriaMemoria getCategoriaMemoria() { return categoriaMemoria; }
	public void setCategoriaMemoria(CategoriaMemoria categoriaMemoria) { this.categoriaMemoria = categoriaMemoria; }

	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }

	public Date getData() { return data; }
	public void setData(Date data) { this.data = data; }

	public String getArquivoTitulo() { return arquivoTitulo; }
	public void setArquivoTitulo(String arquivoTitulo) {
		this.arquivoTitulo = Utilits.formatFileName(arquivoTitulo); 
	}

	public byte[] getArquivo() { return arquivo; }
	public void setArquivo(byte[] arquivo) {
		if(arquivo != null)
			this.arquivo = arquivo; 
	}
	
	public Integer getHashCode() {
		return this.hashCode();
	}
	
	public boolean equals(Object o){
		if(o instanceof Memoria){
			if(this.getId() == null)
				return this.hashCode() == o.hashCode();
			else 
				return this.getId().equals(((Memoria)o).getId());
		}			
		
		return false;
	}
}
