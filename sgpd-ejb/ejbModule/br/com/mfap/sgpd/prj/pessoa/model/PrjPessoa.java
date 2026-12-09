package br.com.mfap.sgpd.prj.pessoa.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpd;
import br.com.mfap.sgpd.prj.municipio.model.PrjPais;
import br.com.mfap.sgpd.util.StringManager;

@Entity @Table(name="prj_pessoa")
public class PrjPessoa implements Serializable {
	@Id @Column(name="id")
	private String id;
	
	@Column(name="nome")
	private String nome;
	
	@Column(name="data_nascimento")
	private Date dataNascimento;
	
	@Column(name="cpf")
	private String cpf;
	
	@Column(name="passaporte")
	private String passaporte;
	
	@Column(name="situacao_cur_lattes")
	private String situacaoCurLattes;
	
	@Column(name="situacao_cadastro_aneel")
	private String situacaoCadastroAneel;
	
	@ManyToOne @JoinColumn(name="sigla_pais")
	private PrjPais pais;
	
	@Column(name="ind_nac_brasileira")
	private String indNacBrasileira;
	
	@Column(name="flag")
	private String flag;
	
	@OneToOne(mappedBy="prjPessoa", fetch=FetchType.LAZY)
	private ParticipanteSgpd participanteSgpd;
	
	public PrjPessoa() { 
		flag = "PRJ";
	}
	
	public PrjPessoa(String id) {
		this();
		this.id = id; 
	}
	
	public String getId() { return id; }
	public void setId(String id) { this.id = id; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String getNomeLimite200() {
		if (nome == null)
			return(null);
		else if (nome.length()>200)
			return StringManager.Left(nome,200) + "...";
		else
			return StringManager.Left(nome,200);  
	}
	public void setNomeLimite200(String nome) { }

	public Date getDataNascimento() { return dataNascimento; }
	public void setDataNascimento(Date dataNascimento) { this.dataNascimento = dataNascimento; }

	public String getCpf() { return cpf; }
	public void setCpf(String cpf) { this.cpf = cpf; }

	public String getPassaporte() { return passaporte; }
	public void setPassaporte(String passaporte) { this.passaporte = passaporte; }

	public String getSituacaoCurLattes() { return situacaoCurLattes; }
	public void setSituacaoCurLattes(String situacaoCurLattes) { this.situacaoCurLattes = situacaoCurLattes; }

	public String getSituacaoCadastroAneel() { return situacaoCadastroAneel; }
	public void setSituacaoCadastroAneel(String situacaoCadastroAneel) { this.situacaoCadastroAneel = situacaoCadastroAneel; }

	public PrjPais getPais() { return pais; }
	public void setPais(PrjPais pais) { 
		this.pais = pais;
		if (pais.getSigla().equalsIgnoreCase("BRA"))
			this.indNacBrasileira = "B";
	}

	public String getIndNacBrasileira() { 
		return indNacBrasileira; 
	}
	public void setIndNacBrasileira(String indNacBrasileira) { 
		if (pais.getSigla().equals("BRA"))
			this.indNacBrasileira = "B";
		else 
			this.indNacBrasileira = indNacBrasileira; 
	}
	
	public String getFlag() { return flag; }
	public void setFlag(String flag) { this.flag = flag; }
	
	public boolean getBIndNacBrasileira() { 
		return this.indNacBrasileira != null && this.indNacBrasileira.equals("B"); 
	}
	public void setBIndNacBrasileira(boolean b) {
		if ((pais.getSigla().equals("BRA")) || (b == true))
			this.indNacBrasileira = "B";
		else 
			this.indNacBrasileira = "E"; 
	}
	
	public ParticipanteSgpd getParticipanteSgpd() { return participanteSgpd; }
	public void setParticipanteSgpd(ParticipanteSgpd participanteSgpd) { this.participanteSgpd = participanteSgpd; }

	public String getCpfFormated() throws Exception {
		if(cpf == null)
			return null;
		
		String aux = cpf;
		for(int i=11; i>aux.length(); aux = "0" + aux) { }
		
		try {
			javax.swing.text.MaskFormatter mask = new javax.swing.text.MaskFormatter("###.###.###-##"); 
			mask.setValueContainsLiteralCharacters(false);
			aux = mask.valueToString(cpf);
		} catch(Exception e) {
			aux = cpf;
		}
		
		return aux;
	}
	
	public void setCpfFormated(String cpf) {
		this.cpf = cpf.replace(".", "").replace("-", "");
	}
	
	public boolean equals(Object o) {
		if(o instanceof PrjPessoa) {
			PrjPessoa e = (PrjPessoa) o;
			if(e.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
