package br.com.mfap.sgpd.cadastro.ciclo.model;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Cascade;

import br.com.mfap.sgpd.cadastro.ciclo.memoria.model.Memoria;
import br.com.mfap.sgpd.cadastro.cicloprojeto.model.CicloProjeto;

@Entity @Table(name="ciclo") @SequenceGenerator(name="seq_id_ciclo", sequenceName="seq_id_ciclo")
public class Ciclo implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_ciclo")
	private Integer id;
	
	@Column(name="data_base")
	private Date dataBase;
	
	@Column(name="sigla")
	private String sigla;
	
	@Column(name="dt_ini_rol")
	private Date dataInicioRol;
	
	@Column(name="dt_fim_rol")
	private Date dataFimRol;
	
	@Column(name="dt_ini_ofic_prog")
	private Date dataInicioOficialPrograma;
	
	@Column(name="dt_fim_ofic_prog")
	private Date dataFimOficialPrograma;
	
	@Column(name="perc_ee")
	private Double percEE;
	
	@Column(name="perc_pd")
	private Double percPD;
	
	@Column(name="perc_fndct")
	private Double percFNDCT;
	
	@Column(name="perc_epe")
	private Double percEPE;
	
	@OneToMany(mappedBy="ciclo")
	private List<CoordenadorCiclo> coordenadorCicloList;
	
	@OneToOne(mappedBy="ciclo", cascade=CascadeType.ALL)
	private ProcessoCiclo processoCiclo;
	
	@OneToOne(mappedBy="ciclo", cascade=CascadeType.ALL)
	private DespachoCiclo despachoCiclo;
	
	@OneToOne(mappedBy="ciclo", cascade=CascadeType.ALL)
	private CicloSubmissao cicloSubmissao;
	
	@OneToMany(mappedBy="ciclo") @Cascade({org.hibernate.annotations.CascadeType.ALL, org.hibernate.annotations.CascadeType.DELETE_ORPHAN})
	private List<Memoria> memoriaList;
	
	@OneToMany(mappedBy="ciclo")
	private List<CicloProjeto> cicloProjeto;
	
	public Ciclo() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public Date getDataBase() { return dataBase; }
	public void setDataBase(Date dataBase) { this.dataBase = dataBase; }

	public String getSigla() { return sigla; }
	public void setSigla(String sigla) { this.sigla = sigla; }

	public Date getDataInicioRol() { return dataInicioRol; }
	public void setDataInicioRol(Date dataInicioRol) { this.dataInicioRol = dataInicioRol; }

	public Date getDataFimRol() { return dataFimRol; }
	public void setDataFimRol(Date dataFimRol) { this.dataFimRol = dataFimRol; }

	public Date getDataInicioOficialPrograma() { return dataInicioOficialPrograma; }
	public void setDataInicioOficialPrograma(Date dataInicioOficialPrograma) { this.dataInicioOficialPrograma = dataInicioOficialPrograma; }

	public Date getDataFimOficialPrograma() { return dataFimOficialPrograma; }
	public void setDataFimOficialPrograma(Date dataFimOficialPrograma) { this.dataFimOficialPrograma = dataFimOficialPrograma; }

	public Double getPercEE() { return percEE; }
	public void setPercEE(Double percEE) { this.percEE = percEE; }

	public Double getPercPD() { return percPD; }
	public void setPercPD(Double percPD) { this.percPD = percPD; }

	public Double getPercFNDCT() { return percFNDCT; }
	public void setPercFNDCT(Double percFNDCT) { this.percFNDCT = percFNDCT; }

	public Double getPercEPE() { return percEPE; }
	public void setPercEPE(Double percEPE) { this.percEPE = percEPE; }

	public List<CoordenadorCiclo> getCoordenadorCicloList() { return coordenadorCicloList; }
	public void setCoordenadorCicloList(List<CoordenadorCiclo> coordenadorCicloList) { this.coordenadorCicloList = coordenadorCicloList; }

	public ProcessoCiclo getProcessoCiclo() { return processoCiclo; }
	public void setProcessoCiclo(ProcessoCiclo processoCiclo) { this.processoCiclo = processoCiclo; }

	public DespachoCiclo getDespachoCiclo() { return despachoCiclo; }
	public void setDespachoCiclo(DespachoCiclo despachoCiclo) { this.despachoCiclo = despachoCiclo; }
	
	public CicloSubmissao getCicloSubmissao() { return cicloSubmissao; }
	public void setCicloSubmissao(CicloSubmissao cicloSubmissao) { this.cicloSubmissao = cicloSubmissao; }

	public List<Memoria> getMemoriaList() { return memoriaList; }
	public void setMemoriaList(List<Memoria> memoriaList) { this.memoriaList = memoriaList; }

	public List<CicloProjeto> getCicloProjeto() { return this.cicloProjeto; }
	public void setCicloProjeto(List<CicloProjeto> cicloProjeto) { this.cicloProjeto = cicloProjeto; }
}
