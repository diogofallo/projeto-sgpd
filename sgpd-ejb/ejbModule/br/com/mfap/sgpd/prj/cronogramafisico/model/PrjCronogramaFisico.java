package br.com.mfap.sgpd.prj.cronogramafisico.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoParticipante;
import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoRecurso;

@Entity @Table(name="prj_cronograma_fisico") @SequenceGenerator(name="seq_id_prj_cronograma_fisico", sequenceName="seq_id_prj_cronograma_fisico")
public class PrjCronogramaFisico implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_cronograma_fisico")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_etapa")
	private PrjEtapaProjeto etapa;
	
	@Column(name="mes")
	private Integer mes;
	
	@Column(name="valor_previsto")
	private Double valorPrevisto;
	
	@Column(name="valor_realizado")
	private Double valorRealizado;
	
	@Column(name="flag")
	private String flag;
	
	@OneToMany(mappedBy="cronogramaFisico", cascade=CascadeType.ALL)
	private List<PrjProjetoDesembolsoRecurso> desembolsoRecursoList;
	
	@OneToMany(mappedBy="cronogramaFisico", cascade=CascadeType.ALL)
	private List<PrjProjetoDesembolsoParticipante> desembolsoParticipanteList;
	
	public PrjCronogramaFisico() { 
		flag = "PRJ";
	}
	
	public PrjCronogramaFisico(PrjEtapaProjeto etapa, Integer mes) {
		this();
		this.etapa = etapa;
		this.mes = mes;
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjEtapaProjeto getEtapa() { return etapa; }
	public void setEtapa(PrjEtapaProjeto etapa) { this.etapa = etapa; }

	public Integer getMes() { return mes; }
	public void setMes(Integer mes) { this.mes = mes; }
	
	public Double getValorPrevisto() { return valorPrevisto; }
	public void setValorPrevisto(Double valorPrevisto) { this.valorPrevisto = valorPrevisto; }

	public Double getValorRealizado() { return valorRealizado; }
	public void setValorRealizado(Double valorRealizado) { this.valorRealizado = valorRealizado; }
	
	public String getFlag() { return flag; }
	public void setFlag(String flag) { this.flag = flag; }

	public List<PrjProjetoDesembolsoRecurso> getDesembolsoRecursoList() { return desembolsoRecursoList; }
	public void setDesembolsoRecursoList(List<PrjProjetoDesembolsoRecurso> desembolsoRecursoList) { this.desembolsoRecursoList = desembolsoRecursoList; }

	public List<PrjProjetoDesembolsoParticipante> getDesembolsoParticipanteList() { return desembolsoParticipanteList; }
	public void setDesembolsoParticipanteList(List<PrjProjetoDesembolsoParticipante> desembolsoParticipanteList) { this.desembolsoParticipanteList = desembolsoParticipanteList; }
}
