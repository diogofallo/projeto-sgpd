package br.com.mfap.sgpd.cadastro.participante.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;

@Entity @Table(name="participante_sgpd") @SequenceGenerator(name="seq_id_participante_sgpd", sequenceName="seq_id_participante_sgpd")
public class ParticipanteSgpd implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_participante_sgpd")
	private Integer id;
	
	@Column(name="email")
	private String email;
	
	@ManyToOne(cascade=javax.persistence.CascadeType.ALL) @JoinColumn(name="id_pessoa")
	private PrjPessoa prjPessoa;
	
	@Column(name="tipo_area_atuacao")
	private String tipoAreaAtuacao;
	
	@Column(name="departamento")
	private String departamento;
	
	@Column(name="especialidade")
	private String especialidade;
	
	@OneToMany(mappedBy="participanteSgpd") @Cascade(value={CascadeType.ALL, CascadeType.DELETE_ORPHAN})
	private List<ContatoParticipante> contatoParticipanteList;
	
	@OneToMany(mappedBy="participanteSgpd") @Cascade(value={CascadeType.ALL, CascadeType.DELETE_ORPHAN})
	private List<EnderecoParticipante> enderecoParticipanteList;
	
	@OneToMany(mappedBy="participanteSgpd") @Cascade(value={CascadeType.ALL, CascadeType.DELETE_ORPHAN})
	private List<ParticipanteSgpdEntidade> participanteSgpdEntidadeList;
	
	public ParticipanteSgpd() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public PrjPessoa getPrjPessoa() { return prjPessoa; }
	public void setPrjPessoa(PrjPessoa prjPessoa) { this.prjPessoa = prjPessoa; }

	public String getTipoAreaAtuacao() { return tipoAreaAtuacao; }
	public void setTipoAreaAtuacao(String tipoAreaAtuacao) { this.tipoAreaAtuacao = tipoAreaAtuacao; }

	public String getDepartamento() { return departamento; }
	public void setDepartamento(String departamento) { this.departamento = departamento; }

	public String getEspecialidade() { return especialidade; }
	public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
	
	public List<ContatoParticipante> getContatoParticipanteList() { return contatoParticipanteList; }
	public void setContatoParticipanteList(List<ContatoParticipante> contatoParticipanteList) { this.contatoParticipanteList = contatoParticipanteList; }

	public List<EnderecoParticipante> getEnderecoParticipanteList() { return enderecoParticipanteList; }
	public void setEnderecoParticipanteList(List<EnderecoParticipante> enderecoParticipanteList) { this.enderecoParticipanteList = enderecoParticipanteList; }

	public List<ParticipanteSgpdEntidade> getParticipanteSgpdEntidadeList() { return participanteSgpdEntidadeList; }
	public void setParticipanteSgpdEntidadeList(List<ParticipanteSgpdEntidade> participanteSgpdEntidadeList) { this.participanteSgpdEntidadeList = participanteSgpdEntidadeList; }
}
