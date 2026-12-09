package br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;

@Entity
public class DadosRecursoTerceiro {
	@Id @Column(name="recurso")
	private int recurso;

	@ManyToOne @JoinColumn(name="classecontabil")
	private ClasseContabil classecontabil;
	
	@ManyToOne @JoinColumn(name="rubrica")
	private PrjRubricaMenor rubrica;

	@ManyToOne @JoinColumn(name="ordem")
	private Ordem ordem;
	
	@ManyToOne @JoinColumn(name="centrocusto")
	private CentroCusto centrocusto;
	
	public DadosRecursoTerceiro() { 
		this.recurso = 0;
		this.classecontabil = null;
		this.rubrica = null;
		this.ordem = null;
		this.centrocusto = null;		
	}
	
	public DadosRecursoTerceiro(int recurso, ClasseContabil classecontabil, PrjRubricaMenor rubrica, Ordem ordem, CentroCusto centrocusto) {
		this.recurso = recurso;
		this.classecontabil = classecontabil;
		this.rubrica = rubrica;
		this.ordem = ordem;
		this.centrocusto = centrocusto;
	}
	
	public int getRecurso() { return recurso; }
	public void setRecurso(int recurso) { this.recurso = recurso; }

	public ClasseContabil getClasseContabil() { return classecontabil; }
	public void setClasseContabil(ClasseContabil classecontabil) { this.classecontabil = classecontabil; }

	public PrjRubricaMenor getRubrica() { return rubrica; }
	public void setRubrica(PrjRubricaMenor rubrica) { this.rubrica = rubrica; }

	public Ordem getOrdem() { return ordem; }
	public void setOrdem(Ordem ordem) { this.ordem = ordem; }

	public CentroCusto getCentroCusto() { return centrocusto; }
	public void setCentroCusto(CentroCusto centrocusto) { this.centrocusto = centrocusto; }

}
