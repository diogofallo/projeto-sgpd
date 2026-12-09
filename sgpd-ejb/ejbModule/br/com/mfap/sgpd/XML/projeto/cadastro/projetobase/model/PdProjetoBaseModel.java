package br.com.mfap.sgpd.XML.projeto.cadastro.projetobase.model;

import java.util.List;
import java.util.ArrayList;

public class PdProjetoBaseModel {
	private int id;
	private String nome;
	private String titulo;
	private int duracao;
	private String idSegmento;
	private String idTemaPesquisa;
	private String outroTema;
	private String idCategoriaPesquisa;// fase de inovacao
	private String idTipoProduto;
	private List<SubTemaModel> subtema;
	private String produto;
	private String avalia;
	private String motivacao;
	private String originalidade;
	private String aplicabilidade;
	private String relevancia;
	private String razaocustos;
	private String pesquisascorrelatas;
	private String codigo;
	private String outroSubTema;


	public String getOutroSubTema() {
		return outroSubTema;
	}


	public void setOutroSubTema(String outroSubTema) {
		this.outroSubTema = outroSubTema;
	}


	public String getCodigo() {
		return codigo;
	}


	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}


	public PdProjetoBaseModel() {
		subtema = new ArrayList<SubTemaModel>();
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getTitulo() {
		return titulo;
	}


	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	public int getDuracao() {
		return duracao;
	}


	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}


	public String getIdSegmento() {
		return idSegmento;
	}


	public void setIdSegmento(String idSegmento) {
		this.idSegmento = idSegmento;
	}


	public String getIdTemaPesquisa() {
		return idTemaPesquisa;
	}


	public void setIdTemaPesquisa(String idTemaPesquisa) {
		this.idTemaPesquisa = idTemaPesquisa;
	}


	public String getOutroTema() {
		return outroTema;
	}


	public void setOutroTema(String outroTema) {
		this.outroTema = outroTema;
	}


	public String getIdCategoriaPesquisa() {
		return idCategoriaPesquisa;
	}


	public void setIdCategoriaPesquisa(String idCategoriaPesquisa) {
		this.idCategoriaPesquisa = idCategoriaPesquisa;
	}


	public String getIdTipoProduto() {
		return idTipoProduto;
	}


	public void setIdTipoProduto(String idTipoProduto) {
		this.idTipoProduto = idTipoProduto;
	}


	public List<SubTemaModel> getSubtema() {
		return subtema;
	}


	public void setSubtema(List<SubTemaModel> subtema) {
		this.subtema = subtema;
	}


	public String getProduto() {
		return produto;
	}


	public void setProduto(String produto) {
		this.produto = produto;
	}


	public String getAvalia() {
		return avalia;
	}


	public void setAvalia(String avalia) {
		this.avalia = avalia;
	}


	public String getMotivacao() {
		return motivacao;
	}


	public void setMotivacao(String motivacao) {
		this.motivacao = motivacao;
	}


	public String getOriginalidade() {
		return originalidade;
	}


	public void setOriginalidade(String originalidade) {
		this.originalidade = originalidade;
	}


	public String getAplicabilidade() {
		return aplicabilidade;
	}


	public void setAplicabilidade(String aplicabilidade) {
		this.aplicabilidade = aplicabilidade;
	}


	public String getRelevancia() {
		return relevancia;
	}


	public void setRelevancia(String relevancia) {
		this.relevancia = relevancia;
	}


	public String getRazaocustos() {
		return razaocustos;
	}


	public void setRazaocustos(String razaocustos) {
		this.razaocustos = razaocustos;
	}


	public String getPesquisascorrelatas() {
		return pesquisascorrelatas;
	}


	public void setPesquisascorrelatas(String pesquisasCorrelatas) {
		this.pesquisascorrelatas = pesquisasCorrelatas;
	}
	
	public void subtemaClear(){
		subtema.clear();
	}
	
	public void subtemaAdd(SubTemaModel stm){
		subtema.add(stm);
	}


}