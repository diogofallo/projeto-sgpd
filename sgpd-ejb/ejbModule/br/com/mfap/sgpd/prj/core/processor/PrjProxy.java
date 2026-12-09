package br.com.mfap.sgpd.prj.core.processor;

import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import br.com.mfap.sgpd.prj.area.model.PrjArea;
import br.com.mfap.sgpd.prj.area.model.PrjProjetoArea;
import br.com.mfap.sgpd.prj.beneficio.model.PrjBeneficio;
import br.com.mfap.sgpd.prj.beneficio.model.PrjProjetoBeneficio;
import br.com.mfap.sgpd.prj.configuracao.model.PrjConfiguracaoProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCicloProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjCronogramaFisico;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjEtapaProjeto;
import br.com.mfap.sgpd.prj.cronogramafisico.model.PrjValorRubricaCicloEntidade;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoBibliografia;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoJustificativa;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoMetodologia;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoObjetivo;
import br.com.mfap.sgpd.prj.descricao.model.PrjDescricaoPesquisa;
import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoParticipante;
import br.com.mfap.sgpd.prj.desembolso.model.PrjProjetoDesembolsoRecurso;
import br.com.mfap.sgpd.prj.entidade.model.PrjEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjFuncaoEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjProjetoEntidade;
import br.com.mfap.sgpd.prj.entidade.model.PrjTipoEntidade;
import br.com.mfap.sgpd.prj.municipio.model.PrjMunicipio;
import br.com.mfap.sgpd.prj.municipio.model.PrjPais;
import br.com.mfap.sgpd.prj.palavrachave.model.PrjPalavraChave;
import br.com.mfap.sgpd.prj.participante.model.PrjCategoriaParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjFuncaoParticipante;
import br.com.mfap.sgpd.prj.participante.model.PrjParticipanteEtapa;
import br.com.mfap.sgpd.prj.participante.model.PrjProjetoParticipante;
import br.com.mfap.sgpd.prj.pesquisa.model.PrjCategoriaPesquisa;
import br.com.mfap.sgpd.prj.pesquisa.model.PrjTemaPesquisa;
import br.com.mfap.sgpd.prj.pessoa.model.PrjPessoa;
import br.com.mfap.sgpd.prj.producao.model.PrjEspecificacaoProducao;
import br.com.mfap.sgpd.prj.producao.model.PrjProjetoProducao;
import br.com.mfap.sgpd.prj.producao.model.PrjTipoProduto;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;
import br.com.mfap.sgpd.prj.propriedadeintelectual.model.PrjPropriedadeIntelectual;
import br.com.mfap.sgpd.prj.recurso.model.PrjProjetoRecurso;
import br.com.mfap.sgpd.prj.recurso.model.PrjRecursoEtapa;
import br.com.mfap.sgpd.prj.relatorioacompanhamento.model.PrjCronogramaEtapaRelatorio;
import br.com.mfap.sgpd.prj.relatorioacompanhamento.model.PrjEtapaRelatorio;
import br.com.mfap.sgpd.prj.relatorioacompanhamento.model.PrjRelatorioAcompanhamento;
import br.com.mfap.sgpd.prj.risco.model.PrjClassificacaoRisco;
import br.com.mfap.sgpd.prj.risco.model.PrjProbabilidadeRisco;
import br.com.mfap.sgpd.prj.risco.model.PrjRisco;
import br.com.mfap.sgpd.prj.risco.model.PrjTipoRisco;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjProjetoObservacaoRubrica;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaAneel;
import br.com.mfap.sgpd.prj.rubricaaneel.model.PrjRubricaMenor;

public class PrjProxy {
	private File dirBase;
	private PrjProjeto projeto;
	private HashMap<String, String> hmEntidades;
	private HashMap<String, PrjProjetoEntidade> hmProjetoEntidade;
	private HashMap<String, PrjProjetoRecurso> hmRecursos;
	private HashMap<String, PrjProjetoParticipante> hmParticipantes;
	private HashMap<String, PrjRelatorioAcompanhamento> hmRelatorios;
	private HashMap<String, PrjEtapaRelatorio> hmEtapaRelatorio;
	
	public PrjProxy(PrjProjeto projeto, File dirBase) { 
		this.dirBase = dirBase;
		this.projeto = projeto;
		
		hmEntidades = new HashMap<String, String>();
		hmProjetoEntidade = new HashMap<String, PrjProjetoEntidade>();
		hmRecursos = new HashMap<String, PrjProjetoRecurso>();
		hmParticipantes = new HashMap<String, PrjProjetoParticipante>();
		hmRelatorios = new HashMap<String, PrjRelatorioAcompanhamento>(); 
		hmEtapaRelatorio = new HashMap<String, PrjEtapaRelatorio>();
	}
	
	public void processList(String dirBase) throws Exception {
		PrjProcessor processor = new PrjProcessor(dirBase);
		
		processProject(processor.process("projeto.cds").get(0));
		processKeyword(processor.process("PalavraChave.cds")); 
		processRiscos(processor.process("RiscoProjeto.cds"));
		processArea(processor.process("AreaProjeto.cds"));
		processProdutoProjeto(processor.process("ProdutoProjeto.cds"));
		processBeneficio(processor.process("BeneficioProjeto.cds"));
		processEntidadeLocal(processor.process("EntidadeLocal.cds"));
		processEntidadeProjeto(processor.process("EntidadeProjeto.cds"));
		processPessoa(processor.process("pessoa.cds"));
		processRecurso(processor.process("Recurso.cds"));
		processParticipante(processor.process("Recurso.cds"));
		processCiclo(processor.process("cicloProjeto.cds"));
		processEtapa(processor.process("Etapa.cds"));
		processCronogramaFisico(processor.process("CronogramaFisico.cds"));
		processDesembolsoRecurso(processor.process("Desembolso.cds"));
		processDesembolsoParticipante(processor.process("Desembolso.cds"));
		processConfiguracao(processor.process("configuracaoProjeto.cds"));
		processRelatorioAcompanhamento(processor.process("RelatorioAcompanhamento.cds"));
		processEtapaRelatorio(processor.process("EtapaRelatorio.cds"));
		processCronogramaEtapaRelatorio(processor.process("CronogramaFisicoRealizado.cds"));
		processRecursoEtapa(processor.process("RecursoEtapa.cds"));
		processObservacaoRubrica(processor.process("ObservacaoQuadroGeral.cds"));
		processValorRubricaCicloEntidade(processor.process("TipoCustoEntidade.cds"));
	}

	private void processProject(HashMap<String, String> hm) {
		projeto.setTitulo(hm.get("nomeProjeto"));
		projeto.setUrl(hm.get("enderecoInternet"));
		projeto.setDuracao(Integer.parseInt(hm.get("duracao")));
		projeto.setAnoInicio(Integer.parseInt(hm.get("AnoInicio")));
		projeto.setCategoriaPesquisa(new PrjCategoriaPesquisa(Integer.parseInt(hm.get("idCategoriaPesquisa"))));
		projeto.setTemaPesquisa(new PrjTemaPesquisa(Integer.parseInt(hm.get("idTema"))));
		
		projeto.setDescricaoJustificativa(new PrjDescricaoJustificativa(projeto, hm.get("Justificativa")));
		projeto.setDescricaoObjetivo(new PrjDescricaoObjetivo(projeto, hm.get("objetivo")));
		projeto.setDescricaoBibliografia(new PrjDescricaoBibliografia(projeto, hm.get("bibliografia")));
		projeto.setDescricaoMetodologia(new PrjDescricaoMetodologia(projeto, hm.get("Metodologia")));
		projeto.setDescricaoPesquisa(new PrjDescricaoPesquisa(projeto, hm.get("PesquisasCorrelatas")));
		
		projeto.setRisco(new PrjRisco(projeto, hm.get("FatoresRisco")));
		projeto.setPropriedadeIntelectual(new PrjPropriedadeIntelectual(projeto, hm.get("PropriedadeIntelectual")));
		
		projeto.setViabilidadeEconomica(hm.get("viabilidadeEconomica"));
		projeto.setMetodologiaAdotada(hm.get("metodologiaAdotada"));
		projeto.setEstrategiaDifusaoTec(hm.get("estrategiaDifusaoTec"));
		projeto.setJustificativaOrcamento(hm.get("justificativaOrcamento"));
		
		projeto.setSequencial(hm.get("Sequencial"));
		projeto.setIndContinuacao(hm.get("indContinuacao"));
		projeto.setIdCicloAtual(hm.get("idCicloAtual"));
		
		String m = hm.get("mesesAtraso");
		Integer meses = m == null || m.equals("") ? 0 : Integer.parseInt(m);
		projeto.setMesesAtraso(meses);

		projeto.setOrcamentoRealizado(hm.get("OrcamentoRealizado"));
		projeto.setSituacao(hm.get("situacao"));
		projeto.setCodigoAneel(hm.get("codigoANEEL"));
		
		String arquivo = hm.get("arquivoAnexo");
		if(arquivo != null && ! arquivo.equals("")) {
			File f = new File(dirBase.getAbsolutePath() + "/" + arquivo);
			if(f.exists()) {
				try {
					FileInputStream in = new FileInputStream(f);
					byte b[] = new byte[(int)f.length()];
					
					in.read(b);
					
					projeto.setArquivoNome(arquivo);
					projeto.setArquivo(b);
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
		}
		
	}
	
	private void processKeyword(List<HashMap<String, String>> l) {
		if(projeto.getPalavraChaveList() == null)
			projeto.setPalavraChaveList(new ArrayList<PrjPalavraChave>());
		
		for(HashMap<String, String> hm : l) {
			projeto.getPalavraChaveList().add(new PrjPalavraChave(projeto, hm.get("Palavra")));
		}
	}
	
	private void processRiscos(List<HashMap<String, String>> l) {
		if(projeto.getClassificacaoRiscoList() == null)
			projeto.setClassificacaoRiscoList(new ArrayList<PrjClassificacaoRisco>());
		
		for(HashMap<String, String> hm : l) {
			projeto.getClassificacaoRiscoList().add(new PrjClassificacaoRisco(
				projeto, 
				new PrjTipoRisco(Integer.parseInt(hm.get("TipoRiscoProjeto"))),
				new PrjProbabilidadeRisco(Integer.parseInt(hm.get("ProbabilidadeRiscoProjeto")))
			));
		}
	}
	
	private void processArea(List<HashMap<String, String>> l) {
		if(projeto.getProjetoAreaList() == null)
			projeto.setProjetoAreaList(new ArrayList<PrjProjetoArea>());
		
		for(HashMap<String, String> hm : l) {
			projeto.getProjetoAreaList().add(new PrjProjetoArea(
				projeto,
				new PrjArea(Integer.parseInt(hm.get("AreaProjeto"))),
				hm.get("IndPredominancia")
			));
		}
	}
	
	private void processProdutoProjeto(List<HashMap<String, String>> l) {
		if(projeto.getProjetoProducaoList() == null)
			projeto.setProjetoProducaoList(new ArrayList<PrjProjetoProducao>());
		
		for(HashMap<String, String> hm : l) {
			String complemento = hm.get("EspecificacaoComplementar");
			if(! complemento.equals("")) {
				PrjEspecificacaoProducao espec = 
					new PrjEspecificacaoProducao(projeto, complemento);
				
				projeto.setEspecificacaoProducao(espec);
			}
			
			projeto.getProjetoProducaoList().add(new PrjProjetoProducao(
				projeto,
				new PrjTipoProduto(Integer.parseInt(hm.get("IDTipoProduto"))),
				hm.get("JustificativaRelatorioFinal")
			));
		}
	}
	
	private void processBeneficio(List<HashMap<String, String>> l) {
		if(projeto.getProjetoBeneficioList() == null)
			projeto.setProjetoBeneficioList(new ArrayList<PrjProjetoBeneficio>());
		
		for(HashMap<String, String> hm : l) {
			String comp = hm.get("EspecificacaoComplementar");
			if(comp != null && comp.equals("")) comp = null;
			
			String qtde = hm.get("QtdeBeneficioProjeto");
			if(qtde != null && qtde.equals("")) qtde = "0";
			
			String justificativaRelatorioFinal = hm.get("JustificativaRelatorioFinal");
			if(justificativaRelatorioFinal != null && justificativaRelatorioFinal.equals("")) justificativaRelatorioFinal= null;
			
			projeto.getProjetoBeneficioList().add(new PrjProjetoBeneficio(
				projeto,
				new PrjBeneficio(Integer.parseInt(hm.get("BeneficioProjeto"))),
				comp,
				Integer.parseInt(qtde),
				justificativaRelatorioFinal
			));
		}
	}
	
	private void processEntidadeLocal(List<HashMap<String, String>> l) {
		if(projeto.getProjetoEntidadeList() == null)
			projeto.setProjetoEntidadeList(new ArrayList<PrjProjetoEntidade>());
		
		for(HashMap<String, String> hm : l) {
			String id = hm.get("Identificador");
			
			PrjProjetoEntidade projetoEntidade = null;
			for(PrjProjetoEntidade pe : projeto.getProjetoEntidadeList()) {
				if(pe.getEntidade().getId().equals(id)) {
					projetoEntidade = pe;
					break;
				}
			}
			
			if(projetoEntidade == null) {
				projetoEntidade = new PrjProjetoEntidade();
				projetoEntidade.setEntidade(new PrjEntidade());
				projetoEntidade.setProjeto(projeto);
				projeto.getProjetoEntidadeList().add(projetoEntidade);
			}
			
			PrjEntidade ent = projetoEntidade.getEntidade();
			ent.setId(hm.get("Identificador"));
			ent.setRazaoSocial(hm.get("RazaoSocialOrganizacao"));
			ent.setSigla(hm.get("SiglaOrganizacao"));
			ent.setCnpj(hm.get("cnpjOrganizacao"));
			
			String tipo = hm.get("IdTipoEntidade");
			if(tipo != null && ! tipo.equals(""))
				ent.setTipoEntidade(new PrjTipoEntidade(Integer.parseInt(tipo)));
			
			ent.setEndereco(hm.get("EnderecoOrganizacao"));
			ent.setBairro(hm.get("BairroOrganizacao"));
			ent.setCep(hm.get("CEP"));
			
			String municipio = hm.get("IdMunicipio");
			if(municipio != null && ! municipio.equals(""))
				ent.setMunicipio(new PrjMunicipio(Integer.parseInt(municipio)));
			
			ent.setCaixaPostal(hm.get("CaixaPostalOrganizacao"));
			ent.setTelefone(hm.get("TelefoneOrganizacao"));
			ent.setFax(hm.get("FaxOrganizacao"));
			ent.setRamal(hm.get("RamalOrganizacao"));
			ent.setEmail(hm.get("EmailOrganizacao"));
			ent.setUrl(hm.get("URLOrganizacao"));
			ent.setHomologacao(hm.get("IndicadorHomologacaoOrganizacao"));
			ent.setEnergiaEletrica(hm.get("IndicadorEnergiaEletrica"));
		}
	}
	
	private void processEntidadeProjeto(List<HashMap<String, String>> l) {
		if(projeto.getProjetoEntidadeList() == null)
			projeto.setProjetoEntidadeList(new ArrayList<PrjProjetoEntidade>());
		
		for(HashMap<String, String> hm : l) {
			String id = hm.get("idEntidade");
			
			PrjProjetoEntidade projetoEntidade = null;
			for(PrjProjetoEntidade pe : projeto.getProjetoEntidadeList()) {
				if(pe.getEntidade().getId().equals(id)) {
					projetoEntidade = pe;
					break;
				}
			}
			
			if(projetoEntidade == null) {
				projetoEntidade = new PrjProjetoEntidade();
				projetoEntidade.setEntidade(new PrjEntidade(id));
				projeto.getProjetoEntidadeList().add(projetoEntidade);
			}
			
			String funcao = hm.get("idFuncaoEntidade");
			if(funcao != null && ! funcao.equals(""))
				projetoEntidade.setFuncaoEntidade(new PrjFuncaoEntidade(Integer.parseInt(funcao)));
			
			projetoEntidade.setDescricao(hm.get("descricao"));
			projetoEntidade.setProponente(hm.get("proponente"));
			projetoEntidade.setProjeto(projeto);
			
			hmEntidades.put(hm.get("Identificador"), hm.get("idEntidade"));
			hmProjetoEntidade.put(hm.get("Identificador"), projetoEntidade);
		}
	}
	
	private void processPessoa(List<HashMap<String, String>> l) {
		if(projeto.getProjetoParticipanteList() == null)
			projeto.setProjetoParticipanteList(new ArrayList<PrjProjetoParticipante>());
		
		for(HashMap<String, String> hm : l) {
			String id = hm.get("Identificador");
			
			PrjProjetoParticipante projetoParticipante = null;
			for(PrjProjetoParticipante pp : projeto.getProjetoParticipanteList()) {
				if(pp.getPessoa().getId().equals(id)) {
					projetoParticipante = pp;
					break;
				}
			}
			
			if(projetoParticipante == null) {
				projetoParticipante = new PrjProjetoParticipante();
				projetoParticipante.setPessoa(new PrjPessoa());
				projetoParticipante.setProjeto(projeto);
				projeto.getProjetoParticipanteList().add(projetoParticipante);
			}
			
			PrjPessoa pessoa = projetoParticipante.getPessoa();
			pessoa.setId(hm.get("Identificador"));
			pessoa.setNome(hm.get("NomePessoa"));
			try {
				pessoa.setDataNascimento(new SimpleDateFormat("dd/MM/yyyy").parse(hm.get("DataNascimentoPessoa")));
			} catch(Exception e) {
				pessoa.setDataNascimento(null);
				e.printStackTrace();
			}
			pessoa.setCpf(hm.get("NumCPFPessoa"));
			pessoa.setPassaporte(hm.get("NumPassaporte"));
			pessoa.setSituacaoCurLattes(hm.get("SituacaoCurLattes"));
			pessoa.setSituacaoCadastroAneel(hm.get("SituacaoCadastroAneel"));
			pessoa.setPais(new PrjPais(hm.get("PaisPessoa")));
			pessoa.setIndNacBrasileira(hm.get("IndNacBrasileiraPessoa"));
		}
	}
	
	private void processRecurso(List<HashMap<String, String>> l) {
		if(projeto.getProjetoRecursoList() == null)
			projeto.setProjetoRecursoList(new ArrayList<PrjProjetoRecurso>());
		
		for(HashMap<String, String> hm : l) {
			if(hm.get("TipoRecurso").equals("M")) {
				PrjProjetoRecurso projetoRecurso = new PrjProjetoRecurso();
				projetoRecurso.setProjeto(projeto);
				projeto.getProjetoRecursoList().add(projetoRecurso);
				
				hmRecursos.put(hm.get("Identificador"), projetoRecurso);
				
				String aux;
				
				aux = hm.get("OrigemRecurso");
				if(aux != null && ! aux.equals(""))
					projetoRecurso.setOrigemRecurso(aux);
				
				aux = hm.get("Quantidade");
				if(aux != null && ! aux.equals(""))
					projetoRecurso.setQuantidade(Integer.parseInt(aux));
				
				aux = hm.get("CustoTotal");
				if(aux != null && ! aux.equals(""))
					projetoRecurso.setCustoTotal(Double.parseDouble(aux.replace(",", ".")));
				
				// TipoRecurso não mapeavel, pois está linkado com RubricaAneel
				aux = hm.get("idTipoCusto");
				if(aux != null && ! aux.equals(""))
					projetoRecurso.setRubricaMenor(new PrjRubricaMenor(Integer.parseInt(aux)));
				
				aux = hm.get("Descricao");
				if(aux != null && ! aux.equals(""))
					projetoRecurso.setDescricao(aux);
				
				aux = hm.get("Justificativa");
				if(aux != null && ! aux.equals(""))
					projetoRecurso.setJustificativa(aux);
				
				aux = hm.get("Saldo");
				if(aux != null && ! aux.equals(""))
					projetoRecurso.setSaldo(Integer.parseInt(aux));
			}
		}
	}
	
	private void processParticipante(List<HashMap<String, String>> l) {
		if(projeto.getProjetoRecursoList() == null)
			projeto.setProjetoRecursoList(new ArrayList<PrjProjetoRecurso>());
		
		for(HashMap<String, String> hm : l) {
			if(hm.get("TipoRecurso").equals("H")) {
				String id = hm.get("idPessoaRecurso");
				
				PrjProjetoParticipante projetoParticipante = null;
				for(PrjProjetoParticipante pp : projeto.getProjetoParticipanteList()) {
					if(id != null && (! id.equals("")) && pp.getPessoa().getId().equals(id)) {
						projetoParticipante = pp;
						break;
					}
				}
				
				if(projetoParticipante == null) {
					projetoParticipante = new PrjProjetoParticipante();
					if(id != null && ! id.equals(""))
						projetoParticipante.setPessoa(new PrjPessoa(id));
					
					projetoParticipante.setProjeto(projeto);
					projeto.getProjetoParticipanteList().add(projetoParticipante);
				}
				
				String aux = hm.get("idFuncaoParticipante");
				if(aux != null && ! aux.equals(""))
					projetoParticipante.setFuncaParticipante(new PrjFuncaoParticipante(Integer.parseInt(aux)));
				
				aux = hm.get("CustoHora");
				if(aux != null && ! aux.equals(""))
					projetoParticipante.setCustoHora(Double.parseDouble(aux.replace(",", ".")));
				
				aux = hm.get("idEntidadeCusteadora");
				if(aux != null && ! aux.equals(""))
					projetoParticipante.setEntidadeCusteadora(new PrjEntidade(hmEntidades.get(aux)));
				
				aux = hm.get("idCategoriaParticipante");
				if(aux != null && ! aux.equals(""))
					projetoParticipante.setCategoriaParticipante(new PrjCategoriaParticipante(Integer.parseInt(aux)));
				
				aux = hm.get("FoneParticipante");
				if(aux != null && ! aux.equals(""))
					projetoParticipante.setFone(aux);
				
				aux = hm.get("FaxParticipante");
				if(aux != null && ! aux.equals(""))
					projetoParticipante.setFax(aux);
				
				aux = hm.get("emailParticipante");
				if(aux != null && ! aux.equals(""))
					projetoParticipante.setEmail(aux);
				
				aux = hm.get("IdEntidadeEmpregadora");
				if(aux != null && ! aux.equals(""))
					projetoParticipante.setEntidadeEmpregadora(new PrjEntidade(hmEntidades.get(aux)));
				
				// Quebra da Rubrica de Recursos humanos
				aux = hm.get("idTipoCusto");
				if(aux != null && ! aux.equals("")) {
					if(aux.equals("1")) {
						for(PrjProjetoEntidade pe : projeto.getProjetoEntidadeList()) {
							if(pe.getEntidade().getId().equals(projetoParticipante.getEntidadeEmpregadora().getId())) {
								if(pe.getProjeto() != null && pe.getProponente().equals("S"))
									projetoParticipante.setRubricaMenor(new PrjRubricaMenor(98)); // Recurso humano proprio
								else
									projetoParticipante.setRubricaMenor(new PrjRubricaMenor(99)); // Recurso humano de terceiro
								
								break;
							}
						}
					} else {
						projetoParticipante.setRubricaMenor(new PrjRubricaMenor(Integer.parseInt(aux)));
					}
				}
				
				hmParticipantes.put(hm.get("Identificador"), projetoParticipante);
			}
		}
	}
	
	private void processCiclo(List<HashMap<String, String>> l) {
		if(projeto.getCicloList() == null)
			projeto.setCicloList(new ArrayList<PrjCicloProjeto>());
		
		for(HashMap<String, String> hm : l) {
			PrjCicloProjeto ciclo = new PrjCicloProjeto(projeto, Integer.parseInt(hm.get("Identificador")), Integer.parseInt(hm.get("Ano")));
			projeto.getCicloList().add(ciclo);
		}
	}
	
	private void processEtapa(List<HashMap<String, String>> l) {
		for(PrjCicloProjeto ciclo : projeto.getCicloList()) {
			if(ciclo.getEtapaList() == null)
				ciclo.setEtapaList(new ArrayList<PrjEtapaProjeto>());
			
			for(HashMap<String, String> hm : l) {
				if(ciclo.getNumeroCiclo().equals(Integer.parseInt(hm.get("idCiclo")))) {
					ciclo.getEtapaList().add(new PrjEtapaProjeto(
						ciclo,
						Integer.parseInt(hm.get("Identificador")),
						hm.get("NomeEtapa"),
						hm.get("DescricaoEtapa"),
						hm.get("TextoProduto")
					));
				}
			}
		}
	}
	
	private void processCronogramaFisico(List<HashMap<String, String>> l) {
		for(PrjCicloProjeto ciclo : projeto.getCicloList()) {
			for(PrjEtapaProjeto etapa : ciclo.getEtapaList()) {	
				for(HashMap<String, String> hm : l) {
					Integer idCiclo = Integer.parseInt(hm.get("idCiclo"));
					Integer idEtapa = Integer.parseInt(hm.get("idEtapa"));
					
					if(ciclo.getNumeroCiclo().equals(idCiclo) && etapa.getNumeroEtapa().equals(idEtapa)) {
						if(etapa.getCronogramaFisicoList() == null)
							etapa.setCronogramaFisicoList(new ArrayList<PrjCronogramaFisico>());
						
						etapa.getCronogramaFisicoList().add(new PrjCronogramaFisico(
							etapa,
							Integer.parseInt(hm.get("mes"))
						));
					}
				}
			}
		}
	}
	
	private void processDesembolsoRecurso(List<HashMap<String, String>> l) {
		for(PrjCicloProjeto ciclo : projeto.getCicloList()) {
			for(PrjEtapaProjeto etapa : ciclo.getEtapaList()) {	
				for(PrjCronogramaFisico cronograma: etapa.getCronogramaFisicoList()) {
					for(HashMap<String, String> hm : l) {
						Integer idCiclo = Integer.parseInt(hm.get("idCiclo"));
						Integer idEtapa = Integer.parseInt(hm.get("IdEtapa"));
						Integer mes = Integer.parseInt(hm.get("Mes"));
						
						PrjProjetoRecurso recurso = hmRecursos.get(hm.get("IdRecurso"));
						if(recurso != null && ciclo.getNumeroCiclo().equals(idCiclo) && etapa.getNumeroEtapa().equals(idEtapa) && cronograma.getMes().equals(mes)) {
							if(cronograma.getDesembolsoRecursoList() == null)
								cronograma.setDesembolsoRecursoList(new ArrayList<PrjProjetoDesembolsoRecurso>());
							
							cronograma.getDesembolsoRecursoList().add(new PrjProjetoDesembolsoRecurso(
								cronograma,
								recurso,
								Double.parseDouble(hm.get("Quantidade").replace(",", "."))
							));
						}
					}
				}
			}
		}
	}
	
	private void processDesembolsoParticipante(List<HashMap<String, String>> l) {
		for(PrjCicloProjeto ciclo : projeto.getCicloList()) {
			for(PrjEtapaProjeto etapa : ciclo.getEtapaList()) {	
				for(PrjCronogramaFisico cronograma: etapa.getCronogramaFisicoList()) {
					for(HashMap<String, String> hm : l) {
						Integer idCiclo = Integer.parseInt(hm.get("idCiclo"));
						Integer idEtapa = Integer.parseInt(hm.get("IdEtapa"));
						Integer mes = Integer.parseInt(hm.get("Mes"));
						
						PrjProjetoParticipante participante = hmParticipantes.get(hm.get("IdRecurso"));
						if(participante != null && ciclo.getNumeroCiclo().equals(idCiclo) && etapa.getNumeroEtapa().equals(idEtapa) && cronograma.getMes().equals(mes)) {
							if(cronograma.getDesembolsoParticipanteList() == null)
								cronograma.setDesembolsoParticipanteList(new ArrayList<PrjProjetoDesembolsoParticipante>());
							
							cronograma.getDesembolsoParticipanteList().add(new PrjProjetoDesembolsoParticipante(
								cronograma,
								participante,
								Double.parseDouble(hm.get("Quantidade").replace(",", "."))
							));
						}
					}
				}
			}
		}
	}
	
	private void processConfiguracao(List<HashMap<String, String>> l) {
		for(HashMap<String, String> hm : l) {
			PrjConfiguracaoProjeto config = new PrjConfiguracaoProjeto();
			config.setProjeto(projeto);
			config.setIdentificadorPrj(Integer.parseInt(hm.get("Identificador")));
			config.setDescricao(hm.get("descricao"));
			config.setValor(hm.get("valor"));
			
			if(projeto.getConfiguracaoProjetoList() == null)
				projeto.setConfiguracaoProjetoList(new ArrayList<PrjConfiguracaoProjeto>());
			
			projeto.getConfiguracaoProjetoList().add(config);
		}
	}
	
	private void processRelatorioAcompanhamento(List<HashMap<String, String>> l) {
		for(HashMap<String, String> hm : l) {
			String aux = hm.get("idCiclo");
			if(aux != null && ! aux.equals("")) {
				for(PrjCicloProjeto cp : projeto.getCicloList()) {
					if(cp.getNumeroCiclo().equals(Integer.parseInt(aux))) {
						PrjRelatorioAcompanhamento rel = new PrjRelatorioAcompanhamento();
						rel.setCicloProjeto(cp);
						rel.setNumeroRelatorio(Integer.parseInt(hm.get("Numero")));
						rel.setAjustes(hm.get("Ajustes"));
						rel.setJustificativas(hm.get("Justificativas"));
						rel.setEnviado(hm.get("Enviado"));
						rel.setOrcamentoRealizado(Double.parseDouble(hm.get("OrcamentoRealizado").replace(",", ".")));
						
						if(cp.getRelatorioAcompanhamentoList() == null)
							cp.setRelatorioAcompanhamentoList(new ArrayList<PrjRelatorioAcompanhamento>());
						
						cp.getRelatorioAcompanhamentoList().add(rel);
						hmRelatorios.put(hm.get("Identificador"), rel);
					}
				}
			}
		}
	}
	
	private void processEtapaRelatorio(List<HashMap<String, String>> l) {
		for(HashMap<String, String> hm : l) {
			String idEtapa = hm.get("idEtapa");
			String idRelatorioAcompanhamento = hm.get("idRelatorioAcompanhamento");
			
			if(idEtapa != null && ! idEtapa.equals("") && idRelatorioAcompanhamento != null && ! idRelatorioAcompanhamento.equals("")) {
				for(PrjCicloProjeto ciclo : projeto.getCicloList()) {
					for(PrjEtapaProjeto ep : ciclo.getEtapaList()) {
						if(ep.getNumeroEtapa().equals(Integer.parseInt(idEtapa))) {
							PrjRelatorioAcompanhamento rel = hmRelatorios.get(idRelatorioAcompanhamento);
							
							PrjEtapaRelatorio etapa = new PrjEtapaRelatorio();
							etapa.setEtapaProjeto(ep);
							etapa.setRelatorioAcompanhamento(rel);
							etapa.setProdutoEntregue(hm.get("ProdutoEntregue"));
							etapa.setJustificativa(hm.get("JustificativaProdutoEntregue"));
							
							if(rel.getEtapaRelatorioList() == null)
								rel.setEtapaRelatorioList(new ArrayList<PrjEtapaRelatorio>());
							
							rel.getEtapaRelatorioList().add(etapa);
							hmEtapaRelatorio.put(hm.get("Identificador"), etapa);
						}
					}
				}
			}
		}
	}
	
	private void processCronogramaEtapaRelatorio(List<HashMap<String, String>> l) {
		for(HashMap<String, String> hm : l) {
			String aux = hm.get("idEtapaRelatorio");
			if(aux != null && ! aux.equals("")) {
				PrjEtapaRelatorio etapa = hmEtapaRelatorio.get(aux);
				PrjCronogramaEtapaRelatorio cer = new PrjCronogramaEtapaRelatorio();
				cer.setEtapaRelatorio(etapa);
				cer.setMes(Integer.parseInt(hm.get("mes")));
				
				if(etapa.getCronogramaEtapaRelatorioList() == null)
					etapa.setCronogramaEtapaRelatorioList(new ArrayList<PrjCronogramaEtapaRelatorio>());
				
				etapa.getCronogramaEtapaRelatorioList().add(cer);
			}
		}
	}
	
	private void processRecursoEtapa(List<HashMap<String, String>> l) {
		for(HashMap<String, String> hm : l) {
			String idCiclo = hm.get("idCiclo");
			String idEtapa = hm.get("idEtapa");
			String idRecurso = hm.get("idRecurso");
			
			if(idCiclo != null && ! idCiclo.equals("") && idEtapa != null && ! idEtapa.equals("") && idRecurso != null && ! idRecurso.equals("")) {
				for(PrjCicloProjeto ciclo : projeto.getCicloList()) {
					if(ciclo.getNumeroCiclo().equals(Integer.parseInt(idCiclo))) {
						for(PrjEtapaProjeto etapa : ciclo.getEtapaList()) {
							if(etapa.getNumeroEtapa().equals(Integer.parseInt(idEtapa))) {
								PrjProjetoParticipante participante = hmParticipantes.get(idRecurso);
								
								if(participante != null) {
									PrjParticipanteEtapa pe = new PrjParticipanteEtapa();
									pe.setEtapaProjeto(etapa);
									pe.setProjetoParticipante(participante);
									pe.setTextoSazonalidade(hm.get("TextoSazonalidade"));
									pe.setAlocacaoFixa(hm.get("AlocacaoFixa"));
									
									if(participante.getParticipanteEtapaList() == null)
										participante.setParticipanteEtapaList(new ArrayList<PrjParticipanteEtapa>());
									
									participante.getParticipanteEtapaList().add(pe);
								} else {
									PrjProjetoRecurso recurso = hmRecursos.get(idRecurso);
									
									PrjRecursoEtapa re = new PrjRecursoEtapa();
									re.setEtapaProjeto(etapa);
									re.setProjetoRecurso(recurso);
									re.setTextoSazonalidade(hm.get("TextoSazonalidade"));
									re.setAlocacaoFixa(hm.get("AlocacaoFixa"));
									
									if(recurso.getRecursoEtapaList() == null)
										recurso.setRecursoEtapaList(new ArrayList<PrjRecursoEtapa>());
									
									recurso.getRecursoEtapaList().add(re);
								}
							}
						}
					}
				}
			}
			
		}
	}
	
	private void processObservacaoRubrica(List<HashMap<String, String>> l) {
		for(HashMap<String, String> hm : l) {
			String rubrica = hm.get("idTipoCusto");
			String obs = hm.get("observacao");
			
			if(rubrica != null && ! rubrica.equals("") && obs != null && ! obs.equals("")) {
				PrjProjetoObservacaoRubrica or = new PrjProjetoObservacaoRubrica();
				or.setProjeto(projeto);
				or.setRubricaAneel(new PrjRubricaAneel(Integer.parseInt(rubrica)));
				or.setObservacao(obs);
				
				if(projeto.getObservacaoRubricaList() == null)
					projeto.setObservacaoRubricaList(new ArrayList<PrjProjetoObservacaoRubrica>());
				
				projeto.getObservacaoRubricaList().add(or);
			}
		}
	}
	
	private void processValorRubricaCicloEntidade(List<HashMap<String, String>> l) {
		for(HashMap<String, String> hm : l) {
			String idRubrica = hm.get("idTipoCusto");
			String idCiclo = hm.get("idCiclo");
			String idEntidadeProjeto = hm.get("IdEntidadeProjeto");
			String total = hm.get("total");
			
			if(idRubrica != null && ! idRubrica.equals("") && idCiclo != null && ! idCiclo.equals("") && idEntidadeProjeto != null && ! idEntidadeProjeto.equals("") && total != null && ! total.equals("")) {
				for(PrjCicloProjeto ciclo : projeto.getCicloList()) {
					if(ciclo.getNumeroCiclo().equals(Integer.parseInt(idCiclo))) {
						PrjProjetoEntidade pe = hmProjetoEntidade.get(idEntidadeProjeto);
						//if(pe == null)
						//	throw new RuntimeException("PE IS NULLLLLLLLLLLLL");
						
						//System.out.println("======== idRubrica: " + idRubrica + " - " + total);
						
						PrjValorRubricaCicloEntidade v = new PrjValorRubricaCicloEntidade();
						v.setCicloProjeto(ciclo);
						v.setProjetoEntidade(pe);
						v.setRubricaAneel(new PrjRubricaAneel(Integer.parseInt(idRubrica)));
						v.setTotal(Double.parseDouble(total.replace(",", ".")));
						
						if(ciclo.getValorRubricaCicloEntidadeList() == null)
							ciclo.setValorRubricaCicloEntidadeList(new ArrayList<PrjValorRubricaCicloEntidade>());
						
						ciclo.getValorRubricaCicloEntidadeList().add(v);
					}
				}
			}
		}
	}
}
