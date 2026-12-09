package br.com.mfap.sgpd.cadastro.ciclo.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity @Table(name="ciclo_processo") @SequenceGenerator(name="seq_id_ciclo_processo", sequenceName="seq_id_ciclo_processo")
public class ProcessoCiclo implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_ciclo_processo")
	private Integer id;
	
	@OneToOne @JoinColumn(name="id_ciclo")
	private Ciclo ciclo;
	
	@Column(name="dt_prim_submissao")
	private Date dataPrimeiraSubmissao;
	
	@Column(name="dt_seg_submissao")
	private Date dataSegundaSubmissao;
	
	@Column(name="prot_prim_submissao")
	private String protocoloPrimeiraSubmissao;
	
	@Column(name="prot_seg_submissao")
	private String protocoloSegundaSubmissao;
	
	public ProcessoCiclo() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public Ciclo getCiclo() { return ciclo; }
	public void setCiclo(Ciclo ciclo) { this.ciclo = ciclo; }

	public Date getDataPrimeiraSubmissao() { return dataPrimeiraSubmissao; }
	public void setDataPrimeiraSubmissao(Date dataPrimeiraSubmissao) { this.dataPrimeiraSubmissao = dataPrimeiraSubmissao; }

	public Date getDataSegundaSubmissao() { return dataSegundaSubmissao; }
	public void setDataSegundaSubmissao(Date dataSegundaSubmissao) { this.dataSegundaSubmissao = dataSegundaSubmissao; }

	public String getProtocoloPrimeiraSubmissao() { return protocoloPrimeiraSubmissao; }
	public void setProtocoloPrimeiraSubmissao(String protocoloPrimeiraSubmissao) { this.protocoloPrimeiraSubmissao = protocoloPrimeiraSubmissao; }

	public String getProtocoloSegundaSubmissao() { return protocoloSegundaSubmissao; }
	public void setProtocoloSegundaSubmissao(String protocoloSegundaSubmissao) { this.protocoloSegundaSubmissao = protocoloSegundaSubmissao; }
}
