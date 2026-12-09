package br.com.mfap.sgpd.cadastro.cicloprojeto.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.centrocusto.model.CentroCusto;
import br.com.mfap.sgpd.cadastro.ciclo.model.Ciclo;
import br.com.mfap.sgpd.cadastro.ordem.model.Ordem;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;

@Entity @Table(name="ciclo_projeto") @SequenceGenerator(name="seq_id_ciclo_projeto", sequenceName="seq_id_ciclo_projeto")
public class CicloProjeto implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_ciclo_projeto")
	private Integer id;
	
	@OneToOne @JoinColumn(name="ID_PRJ_CICLO_PROJETO")
	private PrjCicloProjeto prjCicloProjeto;
	
	@ManyToOne @JoinColumn(name="ID_CICLO")
	private Ciclo ciclo;
	
	@Column(name="DATA_INICIO")
	private Date dataInicio;
	
	@Column(name="DATA_FIM")
	private Date dataFim;
	
	@Column(name="NUMERO_CONTRATO")
	private String NumeroContrato;

	@Column(name="numero_aneel")
	private String numeroAneel;
	
	@ManyToOne @JoinColumn(name="id_ordem_investimento")
	private Ordem odi;
	
	@ManyToOne @JoinColumn(name="id_ordem_despesa")
	private Ordem ods;

	@ManyToOne @JoinColumn(name="id_centro_custo_investimento")
	private CentroCusto cci;

	@ManyToOne @JoinColumn(name="id_centro_custo_despesa")
	private CentroCusto ccd;
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public PrjCicloProjeto getPrjCicloProjeto() {
		return prjCicloProjeto;
	}

	public void setPrjCicloProjeto(PrjCicloProjeto prjCicloProjeto) {
		this.prjCicloProjeto = prjCicloProjeto;
	}

	public Ciclo getCiclo() {
		return ciclo;
	}

	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Date getDataFim() {
		return dataFim;
	}

	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}

	public String getNumeroContrato() { return NumeroContrato; }
	public void setNumeroContrato(String NumeroContrato) { this.NumeroContrato = NumeroContrato; }

	public String getNumeroAneel() { return numeroAneel; }

	public void setNumeroAneel(String numeroAneel) { this.numeroAneel = numeroAneel; }
	
	public Ordem getOdi() {
		return odi;
	}

	public void setOdi(Ordem odi) {
		this.odi = odi;
	}

	public Ordem getOds() {
		return ods;
	}

	public void setOds(Ordem ods) {
		this.ods = ods;
	}

	public CentroCusto getCci() {
		return cci;
	}

	public void setCci(CentroCusto cci) {
		this.cci = cci;
	}

	public CentroCusto getCcd() {
		return ccd;
	}

	public void setCcd(CentroCusto ccd) {
		this.ccd = ccd;
	}

	public boolean equals(Object o) {
		if(o instanceof CicloProjeto) {
			CicloProjeto c = (CicloProjeto)o;
			if(c.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
	
	public int hashCode() {
		if(id == null)
			return super.hashCode();
		else
			return id.hashCode();
	}
}
