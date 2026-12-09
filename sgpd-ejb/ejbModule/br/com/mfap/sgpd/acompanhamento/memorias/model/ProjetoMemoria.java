package br.com.mfap.sgpd.acompanhamento.memorias.model;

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

import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.CategoriaMemoria;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.util.Utilits;

@Entity @Table(name="projeto_memoria") @SequenceGenerator(name="seq_id_projeto_memoria", sequenceName="seq_id_projeto_memoria")
public class ProjetoMemoria implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_projeto_memoria")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto")
	private PrjProjeto prjProjeto;
	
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
	
	public ProjetoMemoria() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjeto getPrjProjeto() { return this.prjProjeto; }
	public void setPrjProjeto(PrjProjeto prjProjeto) { this.prjProjeto = prjProjeto; }
	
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
		if(o instanceof ProjetoMemoria){
			if(this.getId() == null)
				return this.hashCode() == o.hashCode();
			else 
				return this.getId().equals(((ProjetoMemoria)o).getId());
		}			
		
		return false;
	}
}
