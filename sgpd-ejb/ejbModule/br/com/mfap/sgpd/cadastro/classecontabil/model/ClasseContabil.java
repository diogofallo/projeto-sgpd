package br.com.mfap.sgpd.cadastro.classecontabil.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;

@Entity @Table(name="classe_contabil") @SequenceGenerator(name="seq_id_classe_contabil", sequenceName="seq_id_classe_contabil")
public class ClasseContabil implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_classe_contabil")
	private Integer id;
	
	@Column(name="numero")
	private String numero;
	
	@Column(name="descricao")
	private String descricao;
	
	@ManyToOne @JoinColumn(name="id_rubrica_menor")
	private PrjRubricaMenor rubricaMenor;
	
	@ManyToOne @JoinColumn(name="id_aplicacao")
	private Aplicacao aplicacao;
	
	public ClasseContabil() { }
	
	public ClasseContabil(Integer id, String numero) {
		this.id = id;
		this.numero = numero;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	
	public String getNumero() { return numero; }
	public void setNumero(String numero) { this.numero = numero; }

	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }

	public PrjRubricaMenor getRubricaMenor() { return rubricaMenor; }
	public void setRubricaMenor(PrjRubricaMenor rubricaMenor) { this.rubricaMenor = rubricaMenor; }

	public Aplicacao getAplicacao() { return aplicacao; }
	public void setAplicacao(Aplicacao aplicacao) { this.aplicacao = aplicacao; }
	
	public boolean equals(Object o) {
		if(o instanceof ClasseContabil) {
			ClasseContabil cc = (ClasseContabil) o;
			if(cc.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
