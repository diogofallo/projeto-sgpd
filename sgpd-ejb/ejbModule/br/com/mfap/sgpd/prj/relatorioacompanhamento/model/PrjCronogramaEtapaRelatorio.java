package br.com.mfap.sgpd.prj.relatorioacompanhamento.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="prj_cronograma_etapa_relatorio") @SequenceGenerator(name="seq_id_prj_cronog_etapa_rel", sequenceName="seq_id_prj_cronog_etapa_rel")
public class PrjCronogramaEtapaRelatorio implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_cronog_etapa_rel")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_etapa_relatorio")
	private PrjEtapaRelatorio etapaRelatorio;
	
	@Column(name="mes")
	private Integer mes;
	
	public PrjCronogramaEtapaRelatorio() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjEtapaRelatorio getEtapaRelatorio() { return etapaRelatorio; }
	public void setEtapaRelatorio(PrjEtapaRelatorio etapaRelatorio) { this.etapaRelatorio = etapaRelatorio; }

	public Integer getMes() { return mes; }
	public void setMes(Integer mes) { this.mes = mes; }
}
