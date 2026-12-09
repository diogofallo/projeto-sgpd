package br.com.mfap.sgpd.acompanhamento.capacitacao.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;

@Entity @Table(name="lancamento_capacitacao") @SequenceGenerator(name="seq_id_lancamento_capacitacao", sequenceName="seq_id_lancamento_capacitacao")
public class LancamentoCapacitacao {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_lancamento_capacitacao")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_tipo_capacitacao")
	private TipoCapacitacao tipoCapacitacao;
	
	@ManyToOne @JoinColumn(name="id_prj_ciclo_projeto")
	private PrjCicloProjeto prjCicloProjeto;
	
	@Column(name="mes")
	private Integer mes;
	
	@Column(name="numero_colaboradores")
	private Double numeroColaboradores;
	
	@Column(name="numero_horas")
	private Double numeroHoras;
	
	public LancamentoCapacitacao() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public TipoCapacitacao getTipoCapacitacao() { return tipoCapacitacao; }
	public void setTipoCapacitacao(TipoCapacitacao tipoCapacitacao) { this.tipoCapacitacao = tipoCapacitacao; }

	public PrjCicloProjeto getPrjCicloProjeto() { return prjCicloProjeto; }
	public void setPrjCicloProjeto(PrjCicloProjeto prjCicloProjeto) { this.prjCicloProjeto = prjCicloProjeto; }

	public Integer getMes() { return mes; }
	public void setMes(Integer mes) { this.mes = mes; }

	public Double getNumeroColaboradores() { return numeroColaboradores; }
	public void setNumeroColaboradores(Double numeroColaboradores) { this.numeroColaboradores = numeroColaboradores; }

	public Double getNumeroHoras() { return numeroHoras; }
	public void setNumeroHoras(Double numeroHoras) { this.numeroHoras = numeroHoras; }
	
	public Double getTotal() {
		if(numeroColaboradores == null || numeroHoras == null)
			return null;
		
		return numeroColaboradores * numeroHoras;
	}
}
