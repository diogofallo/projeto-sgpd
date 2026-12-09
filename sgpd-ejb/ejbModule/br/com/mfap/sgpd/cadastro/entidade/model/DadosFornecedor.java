package br.com.mfap.sgpd.cadastro.entidade.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;

@Entity @Table(name="dados_fornecedor") @SequenceGenerator(name="seq_id_dados_fornecedor", sequenceName="seq_id_dados_fornecedor")
public class DadosFornecedor implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_dados_fornecedor")
	private Integer id;
	
	@Column(name="numero")
	private String numero;
	
	@OneToOne(cascade=javax.persistence.CascadeType.ALL) @JoinColumn(name="id_prj_entidade")
	private PrjEntidade prjEntidade;
	
	@OneToMany(mappedBy="dadosFornecedor")
	@Cascade(value={CascadeType.ALL, CascadeType.DELETE_ORPHAN})
	private List<EnderecoFornecedor> enderecoFornecedorList;
	
	@OneToMany(mappedBy="dadosFornecedor")
	@Cascade(value={CascadeType.MERGE, CascadeType.DELETE_ORPHAN})
	private List<ContatoFornecedor> contatoFornecedorList;
	
	public DadosFornecedor() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }

	public String getNumero() { return numero; }
	public void setNumero(String numero) { this.numero = numero; }

	public PrjEntidade getPrjEntidade() { return prjEntidade; }
	public void setPrjEntidade(PrjEntidade prjEntidade) { this.prjEntidade = prjEntidade; }

	public List<EnderecoFornecedor> getEnderecoFornecedorList() { return enderecoFornecedorList; }
	public void setEnderecoFornecedorList(List<EnderecoFornecedor> enderecoFornecedorList) { this.enderecoFornecedorList = enderecoFornecedorList; }

	public List<ContatoFornecedor> getContatoFornecedorList() { return contatoFornecedorList; }
	public void setContatoFornecedorList(List<ContatoFornecedor> contatoFornecedorList) { this.contatoFornecedorList = contatoFornecedorList; }
}
