package br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Query;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.facade.LancamentoEconomicoFacade;
import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;
import br.com.mfap.sgpd.relatorio.financeiro.model.Fisico;

@Entity @Table(name="lancamento_recurso_fisico") @SequenceGenerator(name="seq_id_lancamento_rec_fis", sequenceName="seq_id_lancamento_rec_fis")
public class LancamentoRecursoFisico implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_lancamento_rec_fis")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_recurso_fisico")
	private PrjProjetoRecurso recursoFisico;
	
	@ManyToOne @JoinColumn(name="id_prj_ciclo_projeto")
	private PrjCicloProjeto prjCicloProjeto;
	
	@ManyToOne @JoinColumn(name="id_classe_contabil")
	private ClasseContabil classeContabil;
	
	@Column(name="mes")
	private Integer mes;
	
	@Column(name="valor")
	private Double valor;
	
	@Column(name="tipo")
	private String tipo;
	
	@Transient
	private boolean lPreencherClasseContabil; 

	@Transient
	private boolean lPreencherRubrica; 

	@Transient
	private boolean lPreencherOrdem; 

	@Transient
	private boolean lPreencherCentroCusto; 
	
	@ManyToOne @JoinColumn(name="id_rubrica_menor")
	private PrjRubricaMenor rubricaMenor;
	
	@ManyToOne @JoinColumn(name="id_ordem")
	private Ordem ordem;
	
	@ManyToOne @JoinColumn(name="id_centro_custo")
	private CentroCusto centroCusto;
	
	@Transient
	private Double valorLancar;
	
	@Transient
	private ClasseContabil classeContabilPadrao;
	public ClasseContabil getClasseContabilPadrao() { return classeContabilPadrao; }
	public void setClasseContabilPadrao(ClasseContabil classeContabilPadrao) { this.classeContabilPadrao = classeContabilPadrao; }
	
	@Transient
	private PrjRubricaMenor rubricaMenorPadrao;
	public PrjRubricaMenor getRubricaMenorPadrao() { return rubricaMenorPadrao; }
	public void setRubricaMenorPadrao(PrjRubricaMenor rubricaMenorPadrao) { this.rubricaMenorPadrao = rubricaMenorPadrao; }

	@Transient
	private Ordem ordemPadrao;
	public Ordem getOrdemPadrao() { return ordemPadrao; }
	public void setOrdemPadrao(Ordem ordemPadrao) { this.ordemPadrao = ordemPadrao; }
	
	@Transient
	private CentroCusto centroCustoPadrao;
	public CentroCusto getCentroCustoPadrao() { return centroCusto; }
	public void setCentroCustoPadrao(CentroCusto centroCustoPadrao) { this.centroCustoPadrao = centroCustoPadrao; }
	
	public LancamentoRecursoFisico() {
		this.lPreencherClasseContabil = false;
		this.lPreencherRubrica = false;
		this.lPreencherOrdem = false;
		this.lPreencherCentroCusto = false;
	}
	
	public LancamentoRecursoFisico(PrjProjetoRecurso recursoFisico, PrjCicloProjeto prjCicloProjeto, Integer mes, String tipo) {
		this.recursoFisico = recursoFisico;
		this.prjCicloProjeto = prjCicloProjeto;
		this.mes = mes;
		this.tipo = tipo;
		this.lPreencherClasseContabil = false;
		this.lPreencherRubrica = false;
		this.lPreencherOrdem = false;
		this.lPreencherCentroCusto = false;
	}
	
	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjetoRecurso getRecursoFisico() { return recursoFisico; }
	public void setRecursoFisico(PrjProjetoRecurso recursoFisico) { this.recursoFisico = recursoFisico; }

	public PrjCicloProjeto getPrjCicloProjeto() { return prjCicloProjeto; }
	public void setPrjCicloProjeto(PrjCicloProjeto prjCicloProjeto) { this.prjCicloProjeto = prjCicloProjeto; }
	
	public ClasseContabil getClasseContabil() {
		if (lPreencherClasseContabil) {
			lPreencherClasseContabil = false;
			this.classeContabil = this.classeContabilPadrao;
		}
		return classeContabil;
	}
	public void setClasseContabil(ClasseContabil classeContabil) { this.classeContabil = classeContabil; }

	public Integer getMes() { return mes; }
	public void setMes(Integer mes) { this.mes = mes; }

	public Double getValor() { return valor; }
	public void setValor(Double valor) { 
		if ((valor>0) && (this.valor != valor)){
			if (this.classeContabil == null) lPreencherClasseContabil = true;
			if (this.rubricaMenor == null) lPreencherRubrica = true;
			if (this.ordem == null) lPreencherOrdem = true;
			if (this.centroCusto == null) lPreencherCentroCusto = true;
		}
		this.valor = valor;
	}
	
	public String getTipo() { return tipo; }
	public void setTipo(String tipo) { this.tipo = tipo; }
	
	public PrjRubricaMenor getRubricaMenor() { 
		if (lPreencherRubrica) {
			lPreencherRubrica = false;
		    this.rubricaMenor = this.rubricaMenorPadrao;
		} 		
		return rubricaMenor; 
	}
	public void setRubricaMenor(PrjRubricaMenor rubricaMenor) { this.rubricaMenor = rubricaMenor; }

	public Ordem getOrdem() {
		if (lPreencherOrdem) {
			lPreencherOrdem = false;
		    this.ordem = this.ordemPadrao;
		} 		
		return ordem; 
	}
	public void setOrdem(Ordem ordem) { this.ordem = ordem; }

	public CentroCusto getCentroCusto() { 
		if (lPreencherCentroCusto) {
			lPreencherCentroCusto = false;
		    this.centroCusto = this.centroCustoPadrao;
		}
		return centroCusto; 
	}
	public void setCentroCusto(CentroCusto centroCusto) { this.centroCusto = centroCusto; }

	public Double getValorLancar() { return valorLancar; }
	public void setValorLancar(Double valorLancar) { this.valorLancar = valorLancar; }
}
