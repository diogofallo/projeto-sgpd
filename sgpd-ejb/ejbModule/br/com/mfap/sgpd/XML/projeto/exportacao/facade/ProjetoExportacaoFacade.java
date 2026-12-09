package br.com.mfap.sgpd.XML.projeto.exportacao.facade;

import java.math.BigDecimal;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.Query;
import org.jboss.seam.Component;

import java.sql.Timestamp;

import br.com.mfap.sgpd.XML.projeto.exportacao.model.*;
import br.com.mfap.sgpd.prj.projeto.model.PrjProjeto;

public class ProjetoExportacaoFacade {
	public String getCodEmpresa(int nProjeto) {
		String sCodigo = "0000";
		String s;
		EntityManager em = getEM();
		List<Object[]> o;
		if (nProjeto > 0) {
			s = "select substr('0000'||NVL(b.NUMERO_ANEEL, 'NDEF'),-4) as CodEmpresa " +
                "from   prj_projeto_entidade a,                                      " +
                "       prj_entidade b                                               " +
                "where  a.id_entidade = b.id and                                     " +
                "       (NVL(a.id_funcao_entidade,6) = 6 or a.proponente = 'S') and  " +
                "       ROWNUM <=1 and                                               " +
                "       a.id_projeto = " + String.valueOf(nProjeto);
			Query q = em.createNativeQuery(s);
			q.setMaxResults(1);
			o = q.getResultList();	
			if (o.size()>0) sCodigo = String.valueOf(o.get(0));
		}
		if (sCodigo.equals("0000")) {
			s = "select substr('0000'||NVL(c.NUMERO_ANEEL, 'NDEF'),-4) as CodEmpresa " +
            	"from   parametros b,                                                " +
            	"       prj_entidade c                                               " +
            	"where  b.fk_entidade_proprietaria = c.id                            ";
			Query q = em.createNativeQuery(s);
			q.setMaxResults(1);
			o = q.getResultList();	
			if (o.size()>0) sCodigo = String.valueOf(o.get(0));
		}
		return sCodigo;
	}
	public DadosMovimentacaoFinanceira getDadosMovimentacaoFinanceira(int nMovFin) {
		EntityManager em = getEM();	
		String s = "select a.IDMFCCPD                    as id,                                                        " +
		           "       substr('0000'||NVL(c.NUMERO_ANEEL, 'NDEF'),-4) as CodEmpresa,                               " +
            	   "       CAST('MOVIMENTACAOFINANCEIRA' as VARCHAR2(30)) as TipoMovFinanceira,                        " +
            	   "       cast(a.ANO_REF as varchar2(4)) || substr('0'||cast(a.MES_REF as varchar2(2)),-2) as MesRef, " +
            	   "       a.VLR_ROL_MESREF,                                                                           " +
            	   "       a.VLR_FNDCT_MESREF,                                                                         " +
            	   "       a.VLR_MME_MESREF,                                                                           " +
            	   "       a.VLR_ANEEL_MESREF,                                                                         " +
            	   "       a.SLD_MESANT_MESREF,                                                                        " +
            	   "       a.LANC_ANEEL_MESREF219,                                                                     " +
            	   "       a.LANC_ANEEL_MESREF316,                                                                     " +
            	   "       a.VLR_SELIC_MESREF,                                                                         " +
            	   "       a.SLD_TOTPED_MESREF                                                                         " +
            	   "from   mfccpd a,                                                                                   " +
            	   "       parametros b,                                                                               " +
            	   "       prj_entidade c                                                                              " +
            	   "where  b.fk_entidade_proprietaria = c.id and                                                       " +
            	   "       a.idmfccpd = " + String.valueOf(nMovFin);
		Query q = em.createNativeQuery(s);
		q.setMaxResults(1);
		List<Object[]> o = q.getResultList();
		DadosMovimentacaoFinanceira oMovFinanceira = new DadosMovimentacaoFinanceira(); 
		if (o.size()>0) {
			oMovFinanceira.setId(((BigDecimal)o.get(0)[0]).intValue());
			oMovFinanceira.setCodEmpresa((String)o.get(0)[1]);
			oMovFinanceira.setTipoMovFinanceira((String)o.get(0)[2]);
			oMovFinanceira.setMovFinMesRef((String)o.get(0)[3]);
			oMovFinanceira.setVlrRolMesRef( ((BigDecimal)o.get(0)[4]).doubleValue() );
			oMovFinanceira.setVlrFNDCTMesRef( ((BigDecimal)o.get(0)[5]).doubleValue() );
			oMovFinanceira.setVlrMMEMesRef( ((BigDecimal)o.get(0)[6]).doubleValue() );
			oMovFinanceira.setVlrANEELMesRef( ((BigDecimal)o.get(0)[7]).doubleValue() );
			oMovFinanceira.setSldMesAntMesRef( ((BigDecimal)o.get(0)[8]).doubleValue() );
			oMovFinanceira.setLancANEELMesRef219( ((BigDecimal)o.get(0)[9]).doubleValue() );
			oMovFinanceira.setLancANEELMesRef316( ((BigDecimal)o.get(0)[10]).doubleValue() );
			oMovFinanceira.setVlrSELICMesRef( ((BigDecimal)o.get(0)[11]).doubleValue() );
			oMovFinanceira.setSldTotPEDMesRef( ((BigDecimal)o.get(0)[12]).doubleValue() );			
		}	

		return oMovFinanceira;
	}

	public DadosProjeto getDadosProjeto(int idprojeto, int duracaoAtual){
		EntityManager em = getEM();	
		String s = "select a.id                          as id,                                               " +
		           "       NVL(a.duracao, 0)             as duracao,                                          " +
		           "       NVL(a.titulo, ' ')            as titulo,                                           " +
			       "       NVL(a.Descricao_Produto, ' ') as DescricaoProduto,                                 " +
			       "       NVL(a.Motivacao, ' ')         as Motivacao,                                        " +
			       "       NVL(a.Originalidade, ' ')     as Originalidade,                                    " +
			       "       NVL(a.Aplicabilidade, ' ')    as Aplicabilidade,                                   " +
			       "       NVL(a.Relevancia, ' ')        as Relevancia,                                       " +
			       "       NVL(a.Razao_b_Custos, ' ')    as RazoabCustos,                                     " +
			       "       NVL(a.Perq_Correlata, ' ')    as PesqCorrelata,                                    " +
			       "       NVL(b.Codigo,'NAO DEFINIDO')  as Segmento,                                         " +
			       "       NVL(c.Codigo, 'NAO DEFINIDO') as TemaId,                                           " +
			       "       NVL(a.OUTRO_TEMA, ' ')        as TemaOutro,                                        " +
			       "       CAST(case when NVL(a.Avaliacao,0) = 1 then 'S'                                     " +
			       "                                       else 'N' end as VARCHAR2(1)) as AvIniANEEL,        " +
			       "       NVL(e.Codigo, 'NAO DEFINIDO') as FaseInovacao,                                     " +
			       "       NVL(f.Codigo, 'NAO DEFINIDO') as TipoProduto,                                      " +
			       "       substr('0000'||NVL(h.NUMERO_ANEEL, 'NDEF'),-4) as CodEmpresa,                      " +
			       "       CAST('PROJETOPED' as VARCHAR2(10)) as TipoProjeto,                                 " +
			       "       NVL(a.CODIGO_ANEEL,0)         as CodProjeto,                                       " +
			       "       cast(nvl(i.DataInicio,cast('1/1/0' as date)) as date) as DataInicio,               " +
			       "       NVL(j.Codigo,'NAO DEFINIDO')       as TipoCompartilhamento,                        " +
			       "       cast(case when NVL(k.interesse,0) = 0 then 'N'                                     " +
			       "                                             else 'S' end as VARCHAR2(1)) as Interesse,   " +
			       "       NVL(l.NOVADURACAO,0)         as NovaDuracao                                        " +
		           "from   prj_projeto a left outer join                                                      " +
		           "       PD_SEGMENTO b on a.id_segmento = b.ID  left outer join                             " +
		           "       PRJ_PROJETO_INTERESSE k on a.id = k.IDPROJETO left outer join                      " +
		           "       PD_PROJETO_PRORROGACAO l on a.id = l.IDCODPROJETO left outer join                  " +
		           "       (PROJETO_INICIOEXECUCAO i inner join                                               " +
		           "        TIPO_COMPARTILHAMENTO j on i.FKTIPO_COMPARTILHAMENTO = j.IDTIPO_COMPARTILHAMENTO  " +
		           "       ) on a.ID = i.FKPROJETO left outer join                                            " +
		           "       prj_tema_pesquisa c on a.id_tema_pesquisa = c.id left outer join                   " +
		           "       prj_categoria_pesquisa e on a.id_categoria_pesquisa =  e.id left outer join        " +
		           "       PD_TipoProduto f on a.ID_TipoProduto = f.id left outer join                        " +
		           "       (prj_projeto_entidade g inner join                                                 " +
                   "        prj_entidade h on g.ID_Entidade = h.id) on a.id = g.id_projeto and                " +
                   "                 (NVL(g.id_funcao_entidade,6) = 6 or g.proponente = 'S') /* Proponente */ " + 
		           "where  a.id = " + String.valueOf(idprojeto) + "                                           " + 
		           "order by k.Data_Alteracao desc, l.DATALT                                                  ";
		Query q = em.createNativeQuery(s);
		q.setMaxResults(1);
		List<Object[]> o = q.getResultList();
		DadosProjeto oProjeto = new DadosProjeto(); 
		if (o.size()>0) {
			oProjeto.setId(((BigDecimal)o.get(0)[0]).intValue());
			oProjeto.setDuracao(((BigDecimal)o.get(0)[1]).intValue());
			oProjeto.setTitulo((String)o.get(0)[2]);
			oProjeto.setDescricaoProduto((String)o.get(0)[3]);
			oProjeto.setMotivacao((String)o.get(0)[4]);
			oProjeto.setOriginalidade((String)o.get(0)[5]);
			oProjeto.setAplicabilidade((String)o.get(0)[6]);
			oProjeto.setRelevancia((String)o.get(0)[7]);
			oProjeto.setRazoabCustos((String)o.get(0)[8]);
			oProjeto.setPesqCorrelata((String)o.get(0)[9]);
			oProjeto.setSegmento((String)o.get(0)[10]);
			oProjeto.setTemaId((String)o.get(0)[11]);
			oProjeto.setTemaOutro(((String)o.get(0)[12]).trim());
			oProjeto.setAvIniANEEL((String)o.get(0)[13]);
			oProjeto.setFaseInovacao((String)o.get(0)[14]);
			oProjeto.setTipoProduto((String)o.get(0)[15]);
			oProjeto.setCodEmpresa((String)o.get(0)[16]);
			oProjeto.setTipoProjeto((String)o.get(0)[17]);
			oProjeto.setCodProjeto((String)o.get(0)[18]);
			oProjeto.setDataIniProjeto((Timestamp)o.get(0)[19]);
			oProjeto.setDirPropIntProjeto((String)o.get(0)[20]);
			oProjeto.setInteresse((String)o.get(0)[21]);
			if(duracaoAtual == 0){
				oProjeto.setNovaDuracao(((BigDecimal)o.get(0)[22]).intValue());
			}else {
				oProjeto.setNovaDuracao(duracaoAtual);
			}
		}	
		s = "select NVL(b.codigo, 'NDEF') as SubTemaCodigo, " + 
            "       NVL(a.Outro, ' ') as SubTemaOutro       " +
            "from   prj_projeto_subtema a,                  " +
            "       pd_tema_subtema_projeto b               " +
            "where  a.idsubtema = b.id and                  " +
            "       a.IDPRojeto = " + String.valueOf(idprojeto);
		q = em.createNativeQuery(s);
        o = q.getResultList();
        DadosSubTema st; 
        for(int x = 0; x < o.size(); x++) {
        	st = new DadosSubTema();
        	st.setCodSubTema((String)o.get(x)[0]);
        	st.setOutroSubTema((String)o.get(x)[1]);
        	oProjeto.getSubTemas().add(st);
        }
		s = "select b.ID as Chave,                                          " +
            "       substr('0000'||NVL(b.NUMERO_ANEEL, 'NDEF'),-4) as CodEmpresa,       " +
            "       cast(case when NVL(a.ID_FUNCAO_ENTIDADE,6) = 6          " +
            "          then 'P' else 'C' end as VARCHAR2(1)) as TipoEmpresa " +
            "from   prj_projeto_entidade a,                                 " +
            "       prj_entidade b                                          " +
            "where  a.id_entidade = b.id and                                " +
            "       NVL(a.ID_FUNCAO_ENTIDADE,6) in (2,6) and                " +
            "       a.id_projeto = " + String.valueOf(idprojeto);
		q = em.createNativeQuery(s);
		o = q.getResultList();
		DadosEquipeEmpresas emp;
		List<Object[]> o2;
		DadosEquipe eq;
		/*DecimalFormat  f  = new DecimalFormat();  
		f.applyPattern("#,##0.00");*/  
		for(int x = 0; x < o.size(); x++) {
			emp = new DadosEquipeEmpresas();
			emp.setCodEmpresa((String)o.get(x)[1]);
			emp.setTipoEmpresa((String)o.get(x)[2]);
			s = "select b.Nome, b.CPF,                                                               " +
                "       cast(case when b.IND_NAC_BRASILEIRA is null                                  " +
                "          then b.PASSAPORTE else b.CPF end as varchar2(20)) as Documento,           " +
                "       cast(case when b.IND_NAC_BRASILEIRA is null                                  " +
                "          then 'N' else 'S' end as varchar2(1)) as Brasileira,                      " +
                "       NVL(c.CODIGO,'NAO DEFINIDA') as Funcao,                                      " +
                "       NVL(d.CODIGO,'NAO DEFINIDA') as Titulacao                                    " +
                "from   PRJ_Pessoa b,                                                                " +
                "       PRJ_PROJETO_PARTICIPANTE a left outer join                                   " +
                "       prj_funcao_participante c on a.id_funcao_participante = c.id left outer join " +
                "       PRJ_categoria_PARTICIPANTE d on a.id_categoria_participante = d.id           " +
                "where  a.ID_PEssoa = b.ID and                                                       " +
                "       a.id_projeto = " + String.valueOf(idprojeto) + " and                         " +
                "       a.id_entidade_empregadora = '" + (String)o.get(x)[0] + "'                    ";
			q = em.createNativeQuery(s);
			o2 = q.getResultList();
			for(int y = 0; y < o2.size(); y++) {
				eq = new DadosEquipe();
				eq.setNomeMb((String)o2.get(y)[0]);
				eq.setCpfMb((String)o2.get(y)[1]);
				eq.setDocMb((String)o2.get(y)[2]);
				eq.setBRMb((String)o2.get(y)[3]);
				eq.setFuncaoMb((String)o2.get(y)[4]);
				eq.setTitulacaoMb((String)o2.get(y)[5]);
				emp.getEquipe().add(eq);
			}
			oProjeto.getEquipeEmpresas().add(emp);
		}
		s = "select b.ID as Chave,                                          " +
            "       b.CNPJ,                                                 " +
            "       b.razao_social,                                         " +
            "              cast (NVL( (Select z.UF                          " +
            "                   From   endereco_fornecedor z                " +
            "                   where  z.id = (Select max(x.id)             " +
            "                   from endereco_fornecedor x,                 " +
            "                        dados_fornecedor y                     " +
            "                   where y.id = x.id_dados_fornecedor and      " +
            "                         y.id_prj_entidade = b.id              " +
            "                  )),NVL( (select m.SIGLA_UF                   " +
            "                           from   prj_municipio m              " +
            "                           where  m.ID = b.ID_MUNICIPIO),      " +
            "                           'XX')) as varchar2(2)) as UF        " +
            "from   prj_projeto_entidade a,                                 " +
            "       prj_entidade b                                          " +
        	"where  a.id_entidade = b.id and                                " +
        	"       NVL(a.ID_FUNCAO_ENTIDADE,6) not in (2,6) and            " +
        	"       a.id_projeto = " + String.valueOf(idprojeto);
		q = em.createNativeQuery(s);
		o = q.getResultList();
		DadosEquipeExecutoras exec; 
		for(int x = 0; x < o.size(); x++) {
			exec = new DadosEquipeExecutoras();
			exec.setCNPJExec((String)o.get(x)[1]);
			exec.setRazaoSocialExec((String)o.get(x)[2]);
			exec.setUfExec((String)o.get(x)[3]);
			s = "select b.Nome, b.CPF,                                                                " +
            	"       cast(case when NVL(b.IND_NAC_BRASILEIRA,'B') = 'E'                            " +
            	"          then NVL(b.PASSAPORTE,b.CPF) else b.CPF end as varchar2(20)) as Documento, " + //Alteração Aneel
            	"       cast(case when NVL(b.IND_NAC_BRASILEIRA,'B') = 'E'                            " +
            	"          then 'N' else 'S' end as varchar2(1)) as Brasileira,                       " +
            	"       NVL(c.CODIGO,'NAO DEFINIDA') as Funcao,                                       " +
            	"       NVL(d.CODIGO,'NAO DEFINIDA') as Titulacao                                     " +
            	"from   PRJ_Pessoa b,                                                                 " +
            	"       PRJ_PROJETO_PARTICIPANTE a left outer join                                    " +
            	"       prj_funcao_participante c on a.id_funcao_participante = c.id left outer join  " +
            	"       PRJ_categoria_PARTICIPANTE d on a.id_categoria_participante = d.id            " +
            	"where  a.ID_PEssoa = b.ID and                                                        " +
            	"       a.id_projeto = " + String.valueOf(idprojeto) + " and                          " +
            	"       a.id_entidade_empregadora = '" + (String)o.get(x)[0] + "'                     ";
			q = em.createNativeQuery(s);
			o2 = q.getResultList();
			for(int y = 0; y < o2.size(); y++) {
				eq = new DadosEquipe();
				eq.setNomeMb((String)o2.get(y)[0]);
				eq.setCpfMb((String)o2.get(y)[1]);
				eq.setDocMb((String)o2.get(y)[2]);
				eq.setBRMb((String)o2.get(y)[3]);
				eq.setFuncaoMb((String)o2.get(y)[4]);
				eq.setTitulacaoMb((String)o2.get(y)[5]);
				exec.getEquipe().add(eq);
			}
			oProjeto.getEquipeExecutoras().add(exec);
		}
		
		
		
		
		
		
		
		
		
		
		
		s = "select a.ID as Chave,                                          " +
        	"       substr('0000'||NVL(b.NUMERO_ANEEL, 'NDEF'),-4) as CodEmpresa                            " +
        	"from   prj_projeto_entidade a,                                 " +
        	"       prj_entidade b                                          " +
        	"where  a.id_entidade = b.id and                                " +
        	"       Numero_ANEEL is not null and                            " +
        	"       a.ID in (Select d.ID_Entidade_Pagadora                  " +
        	"                from   XML_Entidade_Recurso d) and             " +
        	"       a.id_projeto = " + String.valueOf(idprojeto);
		q = em.createNativeQuery(s);
		o = q.getResultList();
		DadosRecursoEmpresa re; 
		DadosDestRecursos dest;
		List<Object[]> o3;
		DadosCusto custo;

		for(int x = 0; x < o.size(); x++) {
			re = new DadosRecursoEmpresa();
			re.setCodEmpresa((String)o.get(x)[1]);			
			s = "select distinct a.ID as Chave,                                " +
                "       b.CNPJ                                                 " +
                "from   XML_Entidade_RECURSO e,                                " +
                "       prj_projeto_entidade a,                                " +
                "       prj_entidade b                                         " +
                "where  a.id_entidade = b.id and                               " +
                "       e.id_entidade_recebedora = a.id and                    " +
                "       e.id_entidade_pagadora <> e.id_entidade_recebedora and " +
                "       a.ID_Projeto = " + String.valueOf(idprojeto) + " and   " +
                "       e.id_entidade_pagadora = " + String.valueOf(((BigDecimal)o.get(x)[0]).intValue()) + "   ";
			q = em.createNativeQuery(s);
			o2 = q.getResultList();
			for(int y = 0; y < o2.size(); y++) {
				dest = new DadosDestRecursos();
				dest.setCNPJ((String)o2.get(y)[1]);
				s = "select sum(e.Valor) as Custo,              " +
                    "       c.Codigo as CatContabil             " +
                    "from   XML_Entidade_RECURSO e,             " +
                    "       prj_projeto_entidade a,             " +
                    "       prj_entidade b,                     " +
                    "       prj_rubrica_aneel c                 " +
                    "where  e.id_rubrica_aneel = c.id and       " +
                    "       a.id_entidade = b.id and            " +
                    "       e.id_entidade_recebedora = a.id and " +
                    "       a.ID_Projeto = " + String.valueOf(idprojeto) + " and " +
                    "       e.id_entidade_pagadora = " + String.valueOf(((BigDecimal)o.get(x)[0]).intValue()) + " and " +
                    "       e.id_entidade_recebedora = " + String.valueOf(((BigDecimal)o2.get(y)[0]).intValue()) + "  " +
                    "group by c.Codigo                          ";
				q = em.createNativeQuery(s);
				o3 = q.getResultList();
				for(int z = 0; z < o3.size(); z++) {
					custo = new DadosCusto();
					custo.setValor( ((BigDecimal)o3.get(z)[0]).doubleValue() );
					custo.setCatContabil((String)o3.get(z)[1]);
					dest.getCusto().add(custo);					
				}				
				re.getDestRecursosExec().add(dest);
			}
			s = "select distinct a.ID as Chave,                                " +
            	"       b.CNPJ                                                 " +
            	"from   XML_Entidade_RECURSO e,                                " +
            	"       prj_projeto_entidade a,                                " +
            	"       prj_entidade b                                         " +
            	"where  a.id_entidade = b.id and                               " +
            	"       e.id_entidade_recebedora = a.id and                    " +
            	"       e.id_entidade_pagadora = e.id_entidade_recebedora and  " +
            	"       a.ID_Projeto = " + String.valueOf(idprojeto) + " and   " +
            	"       e.id_entidade_pagadora = " + String.valueOf(((BigDecimal)o.get(x)[0]).intValue()) + "   ";
			q = em.createNativeQuery(s);
			o2 = q.getResultList();
			for(int y = 0; y < o2.size(); y++) {
				dest = new DadosDestRecursos();
				dest.setCNPJ((String)o2.get(y)[1]);
				s = "select sum(e.Valor) as Custo,              " +
                	"       c.Codigo as CatContabil             " +
                	"from   XML_Entidade_RECURSO e,             " +
                	"       prj_projeto_entidade a,             " +
                	"       prj_entidade b,                     " +
                	"       prj_rubrica_aneel c                 " +
                	"where  e.id_rubrica_aneel = c.id and       " +
                	"       a.id_entidade = b.id and            " +
                	"       e.id_entidade_recebedora = a.id and " +
                	"       a.ID_Projeto = " + String.valueOf(idprojeto) + " and " +
                	"       e.id_entidade_pagadora = " + String.valueOf(((BigDecimal)o.get(x)[0]).intValue()) + " and " +
                	"       e.id_entidade_recebedora = " + String.valueOf(((BigDecimal)o2.get(y)[0]).intValue()) + "  " +
                	"group by c.Codigo                          ";
				q = em.createNativeQuery(s);
				o3 = q.getResultList();
				for(int z = 0; z < o3.size(); z++) {
					custo = new DadosCusto();
					custo.setValor( ((BigDecimal)o3.get(z)[0]).doubleValue() );
					custo.setCatContabil((String)o3.get(z)[1]);
					dest.getCusto().add(custo);					
				}				
				re.getDestRecursosEmp().add(dest);
			}			
			oProjeto.getRecursoEmpresa().add(re);			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		s = "select a.ID as Chave,                                          " +
        	"       b.CNPJ                                                  " +
        	"from   prj_projeto_entidade a,                                 " +
        	"       prj_entidade b                                          " +
    		"where  a.id_entidade = b.id and                                " +
    		"       Numero_ANEEL is null and                                " +
        	"       a.ID in (Select d.ID_Entidade_Pagadora                  " +
        	"                from   XML_Entidade_Recurso d) and             " +
    		"       a.id_projeto = " + String.valueOf(idprojeto);
		q = em.createNativeQuery(s);
		o = q.getResultList();
		DadosRecursoParceira rp; 
		for(int x = 0; x < o.size(); x++) {
			rp = new DadosRecursoParceira();
			rp.setCNPJParc((String)o.get(x)[1]);
			s = "select distinct a.ID as Chave,                                " +
            	"       b.CNPJ                                                 " +
            	"from   XML_Entidade_RECURSO e,                                " +
            	"       prj_projeto_entidade a,                                " +
            	"       prj_entidade b                                         " +
            	"where  a.id_entidade = b.id and                               " +
            	"       e.id_entidade_recebedora = a.id and                    " +
            	"       a.ID_Projeto = " + String.valueOf(idprojeto) + " and   " +
            	"       e.id_entidade_pagadora = " + String.valueOf(((BigDecimal)o.get(x)[0]).intValue()) + "   ";
			q = em.createNativeQuery(s);
			o2 = q.getResultList();
			for(int y = 0; y < o2.size(); y++) {
				dest = new DadosDestRecursos();
				dest.setCNPJ((String)o2.get(y)[1]);
				s = "select sum(e.Valor) as Custo,              " +
                	"       c.Codigo as CatContabil             " +
                	"from   XML_Entidade_RECURSO e,             " +
                	"       prj_projeto_entidade a,             " +
                	"       prj_entidade b,                     " +
                	"       prj_rubrica_aneel c                 " +
                	"where  e.id_rubrica_aneel = c.id and       " +
                	"       a.id_entidade = b.id and            " +
                	"       e.id_entidade_recebedora = a.id and " +
                	"       a.ID_Projeto = " + String.valueOf(idprojeto) + " and " +
                	"       e.id_entidade_pagadora = " + String.valueOf(((BigDecimal)o.get(x)[0]).intValue()) + " and " +
                	"       e.id_entidade_recebedora = " + String.valueOf(((BigDecimal)o2.get(y)[0]).intValue()) + "  " +
                	"group by c.Codigo                          ";
				q = em.createNativeQuery(s);
				o3 = q.getResultList();
				for(int z = 0; z < o3.size(); z++) {
					custo = new DadosCusto();
					custo.setValor( ((BigDecimal)o3.get(z)[0]).doubleValue() );
					custo.setCatContabil((String)o3.get(z)[1]);
					dest.getCusto().add(custo);					
				}				
				rp.getDestRecursosExec().add(dest);
			}
			oProjeto.getRecursoParceira().add(rp);
		}
        
        
		return oProjeto;
	}
	
	public ProjetoExportacaoFacade(){
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
}
