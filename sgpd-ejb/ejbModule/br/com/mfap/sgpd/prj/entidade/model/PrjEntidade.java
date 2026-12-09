package br.com.mfap.sgpd.prj.entidade.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.participante.model.ParticipanteSgpdEntidade;
import br.com.mfap.sgpd.prj.municipio.model.PrjMunicipio;

@Entity @Table(name="prj_entidade")
public class PrjEntidade implements Serializable {
	@Id @Column(name="id")
	private String id;
	
	@ManyToOne @JoinColumn(name="id_tipo_entidade")
	private PrjTipoEntidade tipoEntidade;
	
	@Column(name="razao_social")
	private String razaoSocial;
	
	@Column(name="sigla")
	private String sigla;
	
	@Column(name="cnpj")
	private String cnpj;
	
	@Column(name="endereco")
	private String endereco;
	
	@Column(name="bairro")
	private String bairro;
	
	@Column(name="cep")
	private String cep;
	
	@ManyToOne @JoinColumn(name="id_municipio")
	private PrjMunicipio municipio;
	
	@Column(name="caixa_postal")
	private String caixaPostal;
	
	@Column(name="telefone")
	private String telefone;
	
	@Column(name="fax")
	private String fax;

	@Column(name="ramal")
	private String ramal;
	
	@Column(name="email")
	private String email;
	
	@Column(name="url")
	private String url;
	
	@Column(name="homologacao")
	private String homologacao;
	
	@Column(name="energia_eletrica")
	private String energiaEletrica;
	
	@Column(name="flag")
	private String flag;
	
	@Column(name="numero_aneel")
	private String numeroAneel;
	
	@Column(name="ensino")
	private String ensino;
	
	@OneToMany(mappedBy="prjEntidade")
	private List<ParticipanteSgpdEntidade> participanteSgpdEntidadeList;
	
	public PrjEntidade() { 
		flag = "PRJ";
	}
	
	public PrjEntidade(String id) { 
		this.id = id;
	}
	
	public String getId() { return id; }
	public void setId(String id) { this.id = id; }

	public PrjTipoEntidade getTipoEntidade() { return tipoEntidade; }
	public void setTipoEntidade(PrjTipoEntidade tipoEntidade) { this.tipoEntidade = tipoEntidade; }

	public String getRazaoSocial() { return razaoSocial; }
	public void setRazaoSocial(String razaoSocial) { this.razaoSocial = razaoSocial; }

	public String getSigla() { return sigla; }
	public void setSigla(String sigla) { this.sigla = sigla; }

	public String getCnpj() { return cnpj; }
	public void setCnpj(String cnpj) { this.cnpj = cnpj; }

	public String getEndereco() { return endereco; }
	public void setEndereco(String endereco) { this.endereco = endereco; }

	public String getBairro() { return bairro; }
	public void setBairro(String bairro) { this.bairro = bairro; }

	public String getCep() { return cep; }
	public void setCep(String cep) { this.cep = cep; }

	public PrjMunicipio getMunicipio() { return municipio; }
	public void setMunicipio(PrjMunicipio municipio) { this.municipio = municipio; }

	public String getCaixaPostal() { return caixaPostal; }
	public void setCaixaPostal(String caixaPostal) { this.caixaPostal = caixaPostal; }

	public String getTelefone() { return telefone; }
	public void setTelefone(String telefone) { this.telefone = telefone; }

	public String getFax() { return fax; }
	public void setFax(String fax) { this.fax = fax; }

	public String getRamal() { return ramal; }
	public void setRamal(String ramal) { this.ramal = ramal; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }

	public String getHomologacao() { return homologacao; }
	public void setHomologacao(String homologacao) { this.homologacao = homologacao; }

	public String getEnergiaEletrica() { return energiaEletrica; }
	public void setEnergiaEletrica(String energiaEletrica) { this.energiaEletrica = energiaEletrica; }

	public boolean getBHomologacao() { return homologacao != null && homologacao.equals("S"); }
	public void getBHolomogacao(boolean homologacao) { this.homologacao = (homologacao ? "S" : "N"); }
	
	public boolean getBEnergiaEletrica() { return energiaEletrica != null && energiaEletrica.equals("S"); }
	public void getBEnergiaEletrica(boolean energiaEletrica) { this.energiaEletrica = (energiaEletrica ? "S" : "N"); }
	
	public String getFlag() { return flag; }
	public void setFlag(String flag) { this.flag = flag; }
	
	public String getNumeroAneel() { return numeroAneel; }
	public void setNumeroAneel(String numeroAneel) { this.numeroAneel = numeroAneel; }
	
	public String getEnsino() { return ensino; }
	public void setEnsino(String ensino) { this.ensino = ensino; }
	
	public List<ParticipanteSgpdEntidade> getParticipanteSgpdEntidadeList() { return participanteSgpdEntidadeList; }
	public void setParticipanteSgpdEntidadeList(List<ParticipanteSgpdEntidade> participanteSgpdEntidadeList) { this.participanteSgpdEntidadeList = participanteSgpdEntidadeList; }

	public String getCnpjFormat() throws Exception {
		if(cnpj == null)
			return null;
		
		String aux;
		try {
			javax.swing.text.MaskFormatter mask = new javax.swing.text.MaskFormatter("##.###.###/####-##"); 
			mask.setValueContainsLiteralCharacters(false);
			aux = mask.valueToString(cnpj);
		} catch(Exception e) {
			aux = cnpj;
		}
		
		return aux;
	}
	
	public void setCnpjFormat(String cnpj) {
		if(cnpj != null)
			cnpj = cnpj.replace(".", "").replace("/", "").replace("-", "");
		
		this.cnpj = cnpj;
	}
	
	public Integer getHashCode() {
		return this.hashCode();
	}
	
	public boolean equals(Object o) {
		if(o instanceof PrjEntidade) {
			PrjEntidade e = (PrjEntidade) o;
			if(e.getId().equals(id)) {
				return true;
			}
		}
		
		return false;
	}
}
