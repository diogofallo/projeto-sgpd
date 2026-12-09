package br.com.mfap.sgpd.acompanhamento.lancamentoeconomico.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.classecontabil.model.ClasseContabil;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;

@Entity @Table(name="lancamento_recurso_humano") @SequenceGenerator(name="seq_id_lancamento_rec_hum", sequenceName="seq_id_lancamento_rec_hum")
public class LancamentoRecursoHumano {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_lancamento_rec_hum")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_recurso_humano")
	private PrjProjetoParticipante recursoHumano;
	
	@ManyToOne @JoinColumn(name="id_prj_ciclo_projeto")
	private PrjCicloProjeto prjCicloProjeto;
	
	@ManyToOne @JoinColumn(name="id_classe_contabil")
	private ClasseContabil classeContabil;
	
	@ManyToOne @JoinColumn(name="id_ordem")
	private Ordem ordem;
	
	@ManyToOne @JoinColumn(name="id_centro_custo")
	private CentroCusto centroCusto;
	
	@Column(name="mes")
	private Integer mes;
	
	@Column(name="valor")
	private Double valor;
	
	@Transient
	private Double valorLancar;
	
	public LancamentoRecursoHumano() { }
	
	public LancamentoRecursoHumano(PrjProjetoParticipante recursoHumano, PrjCicloProjeto prjCicloProjeto, Integer mes) {
		this.recursoHumano = recursoHumano;
		this.prjCicloProjeto = prjCicloProjeto;
		this.mes = mes;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjProjetoParticipante getRecursoHumano() { return recursoHumano; }
	public void setRecursoHumano(PrjProjetoParticipante recursoHumano) { this.recursoHumano = recursoHumano; }

	public PrjCicloProjeto getPrjCicloProjeto() { return prjCicloProjeto; }
	public void setPrjCicloProjeto(PrjCicloProjeto prjCicloProjeto) { this.prjCicloProjeto = prjCicloProjeto; }
	
	public ClasseContabil getClasseContabil() { return classeContabil; }
	public void setClasseContabil(ClasseContabil classeContabil) { this.classeContabil = classeContabil; }

	public Integer getMes() { return mes; }
	public void setMes(Integer mes) { this.mes = mes; }

	public Double getValor() { return valor; }
	public void setValor(Double valor) { this.valor = valor; }

	public Double getValorLancar() { return valorLancar; }
	public void setValorLancar(Double valorLancar) { this.valorLancar = valorLancar; }

	public Ordem getOrdem() { return ordem; }
	public void setOrdem(Ordem ordem) { this.ordem = ordem; }

	public CentroCusto getCentroCusto() { return centroCusto; }
	public void setCentroCusto(CentroCusto centroCusto) { this.centroCusto = centroCusto; }
}
