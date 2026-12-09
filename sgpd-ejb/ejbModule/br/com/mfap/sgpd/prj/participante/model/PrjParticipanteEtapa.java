package br.com.mfap.sgpd.prj.participante.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;

@Entity @Table(name="prj_participante_etapa") @SequenceGenerator(name="seq_id_prj_participante_etapa", sequenceName="seq_id_prj_participante_etapa")
public class PrjParticipanteEtapa implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_participante_etapa")
	private Integer id;
	
	@ManyToOne @JoinColumn(name="id_etapa_projeto")
	private PrjEtapaProjeto etapaProjeto;
	
	@ManyToOne @JoinColumn(name="id_projeto_participante")
	private PrjProjetoParticipante projetoParticipante;
	
	@Column(name="texto_sazonalidade")
	private String textoSazonalidade;
	
	@Column(name="alocacao_fixa")
	private String alocacaoFixa;
	
	public PrjParticipanteEtapa() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public PrjEtapaProjeto getEtapaProjeto() { return etapaProjeto; }
	public void setEtapaProjeto(PrjEtapaProjeto etapaProjeto) { this.etapaProjeto = etapaProjeto; }

	public PrjProjetoParticipante getProjetoParticipante() { return projetoParticipante; }
	public void setProjetoParticipante(PrjProjetoParticipante projetoParticipante) { this.projetoParticipante = projetoParticipante; }

	public String getTextoSazonalidade() { return textoSazonalidade; }
	public void setTextoSazonalidade(String textoSazonalidade) { this.textoSazonalidade = textoSazonalidade; }

	public String getAlocacaoFixa() { return alocacaoFixa; }
	public void setAlocacaoFixa(String alocacaoFixa) { this.alocacaoFixa = alocacaoFixa; }
}
