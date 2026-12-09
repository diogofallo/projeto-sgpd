package br.com.mfap.sgpd.cadastro.grupoprojeto.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

@Entity @Table(name="projeto_prj_projeto") @SequenceGenerator(name="seq_id_projeto_prj_projeto", sequenceName="seq_id_projeto_prj_projeto")
public class ProjetoPrjProjeto implements Serializable{

	@Id @Column(name="id") @GeneratedValue(generator="seq_id_projeto_prj_projeto")
	private Integer id;

	@ManyToOne @JoinColumn(name = "ID_PRJ_PROJETO")
    private PrjProjeto prjProjeto;
    
	@ManyToOne @JoinColumn(name = "ID_PROJETO")
    private Projeto projeto;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public PrjProjeto getPrjProjeto() {
		return prjProjeto;
	}

	public void setPrjProjeto(PrjProjeto prjProjeto) {
		this.prjProjeto = prjProjeto;
	}

	public Projeto getProjeto() {
		return projeto;
	}

	public void setProjeto(Projeto projeto) {
		this.projeto = projeto;
	}
}
