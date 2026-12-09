package br.com.mfap.sgpd.prj.municipio.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.com.mfap.sgpd.cadastro.entidade.model.EnderecoFornecedor;

@Entity @Table(name="prj_uf")
public class PrjUf implements Serializable {
	@Id @Column(name="sigla")
	private String sigla;
	
	@Column(name="nome")
	private String nome;
	
	@OneToMany(mappedBy="uf", fetch=FetchType.LAZY)
	private List<PrjMunicipio> municipioList;
	
	public PrjUf() { }
	
	public PrjUf(String sigla) {
		this.sigla = sigla;
	}

	public String getSigla() { return sigla; }
	public void setSigla(String sigla) { this.sigla = sigla; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public List<PrjMunicipio> getMunicipioList() { return municipioList; }
	public void setMunicipioList(List<PrjMunicipio> municipioList) { this.municipioList = municipioList; }

	public boolean equals(Object obj){
		if(obj == null || !( obj instanceof PrjUf))
			return false;
		else if((obj instanceof PrjUf) && 
				((PrjUf)obj).getSigla()!=null &&
				((PrjUf)obj).getSigla().equals(this.getSigla()))
			return true;
		else 
			return false;
	}
}
