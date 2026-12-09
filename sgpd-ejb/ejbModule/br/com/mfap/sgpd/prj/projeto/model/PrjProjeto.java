package br.com.mfap.sgpd.prj.projeto.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.jboss.seam.annotations.Name;

import br.com.mfap.sgpd.cadastro.grupoprojeto.model.ProjetoPrjProjeto;
import br.com.mfap.sgpd.prj.area.model.PrjProjetoArea;
import br.com.mfap.sgpd.prj.beneficio.model.PrjProjetoBeneficio;
import br.com.mfap.sgpd.prj.configuracao.model.PrjConfiguracaoProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoBibliografia;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoJustificativa;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoMetodologia;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoObjetivo;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoPesquisa;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.palavrachave.model.PrjPalavraChave;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.pesquisa.model.PrjCategoriaPesquisa;
import br.com.mfap.sgpd.prj.pesquisa.model.PrjTemaPesquisa;
import br.com.mfap.sgpd.prj.producao.model.PrjEspecificacaoProducao;
import br.com.mfap.sgpd.prj.producao.model.PrjProjetoProducao;
import br.com.mfap.sgpd.prj.propriedadeintelectual.model.PrjPropriedadeIntelectual;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.prj.risco.model.PrjClassificacaoRisco;
import br.com.mfap.sgpd.prj.risco.model.PrjRisco;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjProjetoObservacaoRubrica;

@Entity @Name("prj.ativo")
@Table(name="prj_projeto") @SequenceGenerator(name="seq_id_prj_projeto", sequenceName="seq_id_prj_projeto")
public class PrjProjeto implements Serializable {
	@Id @Column(name="id") @GeneratedValue(generator="seq_id_prj_projeto")
	private Integer id;
	
	@Column(name="nome")
	private String nome;
	
	@Column(name="titulo")
	private String titulo;
	
	@Column(name="url")
	private String url;
	
	@Column(name="duracao")
	private Integer duracao;
	
	@Column(name="ano_inicio")
	private Integer anoInicio;
	
	@ManyToOne @JoinColumn(name="id_categoria_pesquisa")
	private PrjCategoriaPesquisa categoriaPesquisa;
	
	@ManyToOne @JoinColumn(name="id_tema_pesquisa")
	private PrjTemaPesquisa temaPesquisa;
	
	@Column(name="arquivo_nome")
	private String arquivoNome;
	
	@Lob @Basic(fetch=FetchType.LAZY) @Column(name="arquivo")
	private byte[] arquivo;
	
	@OneToMany(mappedBy="projeto", fetch=FetchType.LAZY, cascade={CascadeType.ALL})
	private List<PrjPalavraChave> palavraChaveList;
	
	@OneToOne(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private PrjDescricaoJustificativa descricaoJustificativa;
	
	@OneToOne(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private PrjDescricaoObjetivo descricaoObjetivo;
	
	@OneToOne(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private PrjDescricaoBibliografia descricaoBibliografia;
	
	@OneToOne(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private PrjDescricaoMetodologia descricaoMetodologia;
	
	@OneToOne(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private PrjDescricaoPesquisa descricaoPesquisa;
	
	@OneToOne(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private PrjRisco risco;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjClassificacaoRisco> classificacaoRiscoList;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjProjetoArea> projetoAreaList;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjProjetoProducao> projetoProducaoList;
	
	@OneToOne(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private PrjEspecificacaoProducao especificacaoProducao;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjProjetoBeneficio> projetoBeneficioList;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjProjetoEntidade> projetoEntidadeList;
	
	@OneToOne(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private PrjPropriedadeIntelectual propriedadeIntelectual;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjProjetoParticipante> projetoParticipanteList;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjProjetoRecurso> projetoRecursoList;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY) @OrderBy("ano")
	private List<PrjCicloProjeto> cicloList;
	
	@Column(name="data_importacao")
	private Timestamp dataCriacao;

	@OneToMany(mappedBy="prjProjeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<ProjetoPrjProjeto> projetoPrjProjeto;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjConfiguracaoProjeto> configuracaoProjetoList;
	
	@OneToMany(mappedBy="projeto", cascade={CascadeType.ALL}, fetch=FetchType.LAZY)
	private List<PrjProjetoObservacaoRubrica> observacaoRubricaList; 
	
	@Lob @Column(name="viabilidade_economica") @Basic(fetch=FetchType.LAZY)
	private String viabilidadeEconomica;
	
	@Lob @Column(name="metodologia_adotada") @Basic(fetch=FetchType.LAZY)
	private String metodologiaAdotada;
	
	@Lob @Column(name="estrategia_difusao_tec") @Basic(fetch=FetchType.LAZY)
	private String estrategiaDifusaoTec;
	
	@Lob @Column(name="justificativa_orcamento") @Basic(fetch=FetchType.LAZY)
	private String justificativaOrcamento;
	
	@Column(name="sequencial")
	private String sequencial;
	
	@Column(name="ind_continuacao")
	private String indContinuacao;
	
	@Column(name="id_ciclo_atual")
	private String idCicloAtual;
	
	@Column(name="meses_atraso")
	private Integer mesesAtraso;
	
	@Column(name="orcamento_realizado")
	private String orcamentoRealizado;
	
	@Column(name="situacao")
	private String situacao;
	
	@Column(name="codigo_aneel")
	private String codigoAneel;
	
	@Column(name="motivacao")
	private String motivacao;
	
	@Column(name="descricao_produto")
	private String descricao_produto;
	
	@Column(name="aplicabilidade")
	private String aplicabilidade;
	
	@Column(name="relevancia")
	private String relevancia;
	
	@Column(name="originalidade")
	private String originalidade;
	
	public PrjProjeto() { }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	
	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }
	
	public String getDescricao_produto() { return descricao_produto; }
	public void setDescricao_produto(String descricao_produto) { this.descricao_produto = descricao_produto; }
	
	public String getOriginalidade() { return originalidade; }
	public void setOriginalidade(String originalidade) { this.originalidade = originalidade; }
	
	public String getRelevancia() { return relevancia; }
	public void setRelevancia(String relevancia) { this.relevancia = relevancia; }
	
	public String getAplicabilidade() { return aplicabilidade; }
	public void setAplicabilidade(String aplicabilidade) { this.aplicabilidade = aplicabilidade; }
	
	public String getMotivacao() { return motivacao; }
	public void setMotivacao(String motivacao) { this.motivacao = motivacao; }

	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }

	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }

	public Integer getDuracao() { return duracao; }
	public void setDuracao(Integer duracao) { this.duracao = duracao; }

	public Integer getAnoInicio() { return anoInicio; }
	public void setAnoInicio(Integer anoInicio) { this.anoInicio = anoInicio;}

	public PrjCategoriaPesquisa getCategoriaPesquisa() { return categoriaPesquisa; }
	public void setCategoriaPesquisa(PrjCategoriaPesquisa categoriaPesquisa) { this.categoriaPesquisa = categoriaPesquisa; }

	public PrjTemaPesquisa getTemaPesquisa() { return temaPesquisa; }
	public void setTemaPesquisa(PrjTemaPesquisa temaPesquisa) { this.temaPesquisa = temaPesquisa; }

	public String getArquivoNome() { return arquivoNome; }
	public void setArquivoNome(String arquivoNome) { this.arquivoNome = arquivoNome; }

	public byte[] getArquivo() { return arquivo; }
	public void setArquivo(byte[] arquivo) { this.arquivo = arquivo; }

	public List<PrjPalavraChave> getPalavraChaveList() { return palavraChaveList; }
	public void setPalavraChaveList(List<PrjPalavraChave> palavraChaveList) { this.palavraChaveList = palavraChaveList; }

	public PrjDescricaoJustificativa getDescricaoJustificativa() { return descricaoJustificativa; }
	public void setDescricaoJustificativa( PrjDescricaoJustificativa descricaoJustificativa) { this.descricaoJustificativa = descricaoJustificativa; }

	public PrjDescricaoObjetivo getDescricaoObjetivo() { return descricaoObjetivo; }
	public void setDescricaoObjetivo(PrjDescricaoObjetivo descricaoObjetivo) { this.descricaoObjetivo = descricaoObjetivo; }

	public PrjDescricaoBibliografia getDescricaoBibliografia() { return descricaoBibliografia; }
	public void setDescricaoBibliografia( PrjDescricaoBibliografia descricaoBibliografia) { this.descricaoBibliografia = descricaoBibliografia; }

	public PrjDescricaoMetodologia getDescricaoMetodologia() { return descricaoMetodologia; }
	public void setDescricaoMetodologia(PrjDescricaoMetodologia descricaoMetodologia) { this.descricaoMetodologia = descricaoMetodologia; }

	public PrjDescricaoPesquisa getDescricaoPesquisa() { return descricaoPesquisa; }
	public void setDescricaoPesquisa(PrjDescricaoPesquisa descricaoPesquisa) { this.descricaoPesquisa = descricaoPesquisa; }
	
	public PrjRisco getRisco() { return risco; }
	public void setRisco(PrjRisco risco) { this.risco = risco; }

	public List<PrjClassificacaoRisco> getClassificacaoRiscoList() { return classificacaoRiscoList; }
	public void setClassificacaoRiscoList(List<PrjClassificacaoRisco> classificacaoRiscoList) { this.classificacaoRiscoList = classificacaoRiscoList; }
	
	public List<PrjProjetoArea> getProjetoAreaList() { return projetoAreaList; }
	public void setProjetoAreaList(List<PrjProjetoArea> projetoAreaList) { this.projetoAreaList = projetoAreaList; }
	
	public List<PrjProjetoProducao> getProjetoProducaoList() { return projetoProducaoList; }
	public void setProjetoProducaoList(List<PrjProjetoProducao> projetoProducaoList) { this.projetoProducaoList = projetoProducaoList; }
	
	public PrjEspecificacaoProducao getEspecificacaoProducao() { return especificacaoProducao; }
	public void setEspecificacaoProducao(PrjEspecificacaoProducao especificacaoProducao) { this.especificacaoProducao = especificacaoProducao; }

	public List<PrjProjetoBeneficio> getProjetoBeneficioList() { return projetoBeneficioList; }
	public void setProjetoBeneficioList(List<PrjProjetoBeneficio> projetoBeneficioList) { this.projetoBeneficioList = projetoBeneficioList; }
	
	public List<PrjProjetoEntidade> getProjetoEntidadeList() { return projetoEntidadeList; }
	public void setProjetoEntidadeList(List<PrjProjetoEntidade> projetoEntidadeList) { this.projetoEntidadeList = projetoEntidadeList; }

	public PrjPropriedadeIntelectual getPropriedadeIntelectual() { return propriedadeIntelectual; }
	public void setPropriedadeIntelectual(PrjPropriedadeIntelectual propriedadeIntelectual) { this.propriedadeIntelectual = propriedadeIntelectual; }

	public List<PrjProjetoParticipante> getProjetoParticipanteList() { return projetoParticipanteList; }
	public void setProjetoParticipanteList(List<PrjProjetoParticipante> projetoParticipanteList) { this.projetoParticipanteList = projetoParticipanteList; }

	public List<PrjProjetoRecurso> getProjetoRecursoList() { return projetoRecursoList; }
	public void setProjetoRecursoList(List<PrjProjetoRecurso> projetoRecursoList) { this.projetoRecursoList = projetoRecursoList; }
	
	public List<PrjCicloProjeto> getCicloList() { return cicloList; }
	public void setCicloList(List<PrjCicloProjeto> cicloList) { this.cicloList = cicloList; }
	
	public Timestamp getDataCriacao() { return dataCriacao; }
	public void setDataCriacao(Timestamp dataCriacao) { this.dataCriacao = dataCriacao; }

	public List<ProjetoPrjProjeto> getProjetoPrjProjeto() { return projetoPrjProjeto; }
	public void setProjetoPrjProjeto(List<ProjetoPrjProjeto> projetoPrjProjeto) { this.projetoPrjProjeto = projetoPrjProjeto; }

	public List<PrjConfiguracaoProjeto> getConfiguracaoProjetoList() { return configuracaoProjetoList; }
	public void setConfiguracaoProjetoList(List<PrjConfiguracaoProjeto> configuracaoProjetoList) { this.configuracaoProjetoList = configuracaoProjetoList; }

	public List<PrjProjetoObservacaoRubrica> getObservacaoRubricaList() { return observacaoRubricaList; }
	public void setObservacaoRubricaList(List<PrjProjetoObservacaoRubrica> observacaoRubricaList) { this.observacaoRubricaList = observacaoRubricaList; }
	
	public String getViabilidadeEconomica() { return viabilidadeEconomica; }
	public void setViabilidadeEconomica(String viabilidadeEconomica) { this.viabilidadeEconomica = viabilidadeEconomica; }
	
	public String getMetodologiaAdotada() { return metodologiaAdotada; }
	public void setMetodologiaAdotada(String metodologiaAdotada) { this.metodologiaAdotada = metodologiaAdotada; }
	
	public String getEstrategiaDifusaoTec() { return estrategiaDifusaoTec; }
	public void setEstrategiaDifusaoTec(String estrategiaDifusaoTec) { this.estrategiaDifusaoTec = estrategiaDifusaoTec; }
	
	public String getJustificativaOrcamento() { return justificativaOrcamento; }
	public void setJustificativaOrcamento(String justificativaOrcamento) { this.justificativaOrcamento = justificativaOrcamento; }
	
	public String getSequencial() { return sequencial; }
	public void setSequencial(String sequencial) { this.sequencial = sequencial; }

	public String getIndContinuacao() { return indContinuacao; }
 	public void setIndContinuacao(String indContinuacao) { this.indContinuacao = indContinuacao; }

	public String getIdCicloAtual() { return idCicloAtual; }
	public void setIdCicloAtual(String idCicloAtual) { this.idCicloAtual = idCicloAtual; }

	public Integer getMesesAtraso() { return mesesAtraso; }
	public void setMesesAtraso(Integer mesesAtraso) { this.mesesAtraso = mesesAtraso; }

	public String getOrcamentoRealizado() { return orcamentoRealizado; }
	public void setOrcamentoRealizado(String orcamentoRealizado) { this.orcamentoRealizado = orcamentoRealizado; }

	public String getSituacao() { return situacao; }
	public void setSituacao(String situacao) { this.situacao = situacao; }

	public String getCodigoAneel() { return codigoAneel; }
	public void setCodigoAneel(String codigoAneel) { this.codigoAneel = codigoAneel; }

	public PrjProjetoEntidade getEntidadeProponente() {
		if(this.getProjetoEntidadeList() != null) {
			for(PrjProjetoEntidade e : this.getProjetoEntidadeList()) {
				if(e.getBProponente()) {
					return e;
				}
			}
		}
		
		return null;
	}
}
