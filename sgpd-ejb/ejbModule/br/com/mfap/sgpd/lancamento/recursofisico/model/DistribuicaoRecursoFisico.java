package br.com.mfap.sgpd.lancamento.recursofisico.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;

@Entity @Table(name="distribuicao_recurso_fisico") @SequenceGenerator(name="seq_id_dist_recurso_fisico", sequenceName="seq_id_dist_recurso_fisico")
public class DistribuicaoRecursoFisico implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_dist_recurso_fisico")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_projeto_entidade")
	private PrjProjetoEntidade projetoEntidade;
	
	@ManyToOne @JoinColumn(name="id_recurso")
	private PrjProjetoRecurso recurso;
	
	@ManyToOne @JoinColumn(name="id_ciclo_projeto")
	private PrjCicloProjeto cicloProjeto;
	
	@ManyToOne @JoinColumn(name="id_classe_contabil")
	private ClasseContabil classeContabil;
	
	@Column(name="valor")
	private Double valor;
	
	@Column(name="adquirinte")
	private String adquirinte;
	
	public DistribuicaoRecursoFisico() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	
	public PrjProjetoEntidade getProjetoEntidade() { return projetoEntidade; }
	public void setProjetoEntidade(PrjProjetoEntidade projetoEntidade) { this.projetoEntidade = projetoEntidade; }

	public PrjProjetoRecurso getRecurso() { return recurso; }
	public void setRecurso(PrjProjetoRecurso recurso) { this.recurso = recurso; }

	public PrjCicloProjeto getCicloProjeto() { return cicloProjeto; }
	public void setCicloProjeto(PrjCicloProjeto cicloProjeto) { this.cicloProjeto = cicloProjeto; }
	
	public ClasseContabil getClasseContabil() { return classeContabil; }
	public void setClasseContabil(ClasseContabil classeContabil) { this.classeContabil = classeContabil; }

	public Double getValor() { return valor; }
	public void setValor(Double valor) { this.valor = valor; }

	public String getAdquirinte() { return adquirinte; }
	public void setAdquirinte(String adquirinte) { this.adquirinte = adquirinte; }
	
	public boolean isBAdquirinte() { return adquirinte != null && adquirinte.equals("S"); }
	public void setBAdquirinte(boolean adquirinte) { this.adquirinte = (adquirinte ? "S" : "N"); }
	
	public boolean equals(Object o) {
		if(o instanceof DistribuicaoRecursoFisico) {
			DistribuicaoRecursoFisico d = (DistribuicaoRecursoFisico) o;
			
			if(id == null) {
				if(d.getCicloProjeto().equals(cicloProjeto) && d.getProjetoEntidade().equals(projetoEntidade) && d.getRecurso().equals(recurso)) {
					return true;
				}
			} else {
				if(d.getId().equals(id)) {
					return true;
				}
			}
		}
		
		return false;
	}
}
