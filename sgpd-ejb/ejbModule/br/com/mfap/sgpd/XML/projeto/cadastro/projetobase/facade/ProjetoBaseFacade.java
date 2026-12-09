package br.com.mfap.sgpd.XML.projeto.cadastro.projetobase.facade;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import enove.BancoDados;

import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.ListaGeralStr;
import br.com.mfap.sgpd.XML.projeto.cadastro.projetobase.model.PdProjetoBaseModel;
import br.com.mfap.sgpd.XML.projeto.cadastro.projetobase.model.SubTemaModel;

public class ProjetoBaseFacade {
	
	public Map geralListInt(String s){
		EntityManager em = getEM();	
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		Map l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaGeralStr lgs = new ListaGeralStr();
			if (l.get(x)[0] != null) lgs.setId(String.valueOf(((BigDecimal)l.get(x)[0]).intValue())); else lgs.setId("0"); 
			if (l.get(x)[1] != null) lgs.setDescricao((String)l.get(x)[1]); else lgs.setDescricao("");
			lgs.setStatus(1);
			l2.put(lgs.getId(), lgs);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public Map geralListStr(String s){
		EntityManager em = getEM();	
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		Map l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaGeralStr lgs = new ListaGeralStr();
			if (l.get(x)[0] != null) lgs.setId((String)l.get(x)[0]); else lgs.setId("0"); 
			if (l.get(x)[1] != null) lgs.setDescricao((String)l.get(x)[1]); else lgs.setDescricao("");
			lgs.setStatus(1);
			l2.put(lgs.getId(), lgs);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	Ljava.lang.Object; incompatible with com.porto.financeiro.cartao.primeiracompra.entity.ParametrosEntity
	http://localhost:9080/primeiracompraWeb/consultaParametros.xhtml
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public PdProjetoBaseModel lista(int idprojeto) {
		PdProjetoBaseModel seg = new PdProjetoBaseModel();
		try {
			EntityManager em = getEM();
			String SQL = "select a.id, a.nome, a.titulo, a.duracao, a.id_segmento, a.id_tema_pesquisa, " +
					     "       a.outro_tema, a.id_categoria_pesquisa, a.id_tipoproduto, a.descricao_produto, " +
					     "       a.motivacao, a.originalidade, a.aplicabilidade, a.relevancia, a.razao_b_custos, " +
					     "       a.perq_correlata, a.avaliacao, a.codigo_aneel " + 
					     "from prj_projeto a where 1=1 and a.id = " + Integer.valueOf(idprojeto);
			Query q = em.createNativeQuery(SQL);
			List<Object[]> l = q.getResultList();
			try {
				if (l.size() > 0){
					if (l.get(0)[0] != null) {
						seg.setId(((BigDecimal) l.get(0)[0]).intValue());
					} else
						seg.setId(0);
					if (l.get(0)[1] != null) {
						seg.setNome(l.get(0)[1].toString());
					} else
						seg.setNome(null);
					if (l.get(0)[2] != null) {
						seg.setTitulo(l.get(0)[2].toString());
					} else
						seg.setTitulo(null);
					if (l.get(0)[3] != null) {
						seg.setDuracao(((BigDecimal) l.get(0)[3]).intValue());
					} else
						seg.setDuracao(0);
					if (l.get(0)[4] != null) {
						seg.setIdSegmento(String.valueOf(((BigDecimal) l.get(0)[4]).intValue()));
					} else
						seg.setIdSegmento("0");
					if (l.get(0)[5] != null) {
						seg.setIdTemaPesquisa(String.valueOf(((BigDecimal) l.get(0)[5]).intValue()));
					} else
						seg.setIdTemaPesquisa("0");
					if (l.get(0)[6] != null) {
						seg.setOutroTema(l.get(0)[6].toString());
					} else
						seg.setOutroTema(null);
					if (l.get(0)[7] != null) {
						seg.setIdCategoriaPesquisa(String.valueOf(((BigDecimal) l.get(0)[7]).intValue()));
					} else
						seg.setIdCategoriaPesquisa("0");
					if (l.get(0)[8] != null) {
						seg.setIdTipoProduto(String.valueOf(((BigDecimal) l.get(0)[8]).intValue()));
					} else
						seg.setIdTipoProduto("0");
					if (l.get(0)[9] != null) {
						seg.setProduto(l.get(0)[9].toString());
					} else
						seg.setProduto(null);
					if (l.get(0)[10] != null) {
						seg.setMotivacao(l.get(0)[10].toString());
					} else
						seg.setMotivacao(null);
					if (l.get(0)[11] != null) {
						seg.setOriginalidade(l.get(0)[11].toString());
					} else
						seg.setOriginalidade(null);
					if (l.get(0)[12] != null) {
						seg.setAplicabilidade(l.get(0)[12].toString());
					} else
						seg.setAplicabilidade(null);
					if (l.get(0)[13] != null) {
						seg.setRelevancia(l.get(0)[13].toString());
					} else
						seg.setRelevancia(null);
					if (l.get(0)[14] != null) {
						seg.setRazaocustos(l.get(0)[14].toString());
					} else
						seg.setRazaocustos(null);
					if (l.get(0)[15] != null) {
						seg.setPesquisascorrelatas(l.get(0)[15].toString());
					} else
						seg.setPesquisascorrelatas(null);
					if (l.get(0)[16] != null) {
						if ( ((BigDecimal) l.get(0)[16]).intValue() == 1)
							seg.setAvalia("sim");
						else seg.setAvalia("não");
					} else
						seg.setAvalia("não");
					if (l.get(0)[17] != null) {
						seg.setCodigo(l.get(0)[17].toString());
					} else
						seg.setCodigo(null);
					seg.setSubtema(listaSubtema(idprojeto));
				}
			} catch (Exception e) {
				System.out.println(e.toString());
				return seg;
			} finally {
				l.clear();
				l = null;
			}
		} catch (Exception e) {
			System.out.println(e.toString());
			return seg;
		}
		return seg;
	}
	
	private List<SubTemaModel> listaSubtema(int idprojeto){
		SubTemaModel stm;
		List<SubTemaModel> l2 = new ArrayList<SubTemaModel>();
		try {
			EntityManager em = getEM();
			String SQL = "select a.id, a.descricao, b.Outro " +
                         "from pd_tema_subtema_projeto a, prj_projeto_subtema b " +
                         "where a.id = b.idsubtema and " +
                         "      b.idprojeto = " + Integer.valueOf(idprojeto);
			Query q = em.createNativeQuery(SQL);
			List<Object[]> l = q.getResultList();
			try {
				for (int x = 0;x < l.size(); x++){
					stm = new SubTemaModel();
					if (l.get(x)[0] != null) {
						stm.setId(((BigDecimal) l.get(x)[0]).intValue());
					} else
						stm.setId(0);
					if (l.get(x)[1] != null) {
						stm.setDescricao(l.get(x)[1].toString());
					} else
						stm.setDescricao(null);
					if (l.get(x)[2] != null) {
						stm.setOutro(l.get(x)[2].toString());
					} else
						stm.setOutro(null);
					l2.add(stm);
				}
			} catch (Exception e) {
				System.out.println(e.toString());
				return l2;
			} finally {
				l.clear();
				l = null;
			}
		} catch (Exception e) {
			System.out.println(e.toString());
			return l2;
		}
		return l2;
	}
	
	public String listaOutroSubtema(int idprojeto){
		try {
			EntityManager em = getEM();
			String SQL = "select outro " +
                         "from prj_projeto_subtema " +
                         "where idprojeto = " + Integer.valueOf(idprojeto);
			Query q = em.createNativeQuery(SQL);
			Object l = q.getSingleResult();
			if (l!= null){
				return (String)l;
			} else return null;
		} catch (Exception e) {
			System.out.println(e.toString());
			return null;
		}
	}
	
	public String CodigoSubtema(int idSubTema){
		try {
			EntityManager em = getEM();
			String SQL = "select Codigo " +
                         "from pd_tema_subtema_projeto " +
                         "where id = " + Integer.valueOf(idSubTema);
			Query q = em.createNativeQuery(SQL);
			Object l = q.getSingleResult();
			if (l!= null){
				return (String)l;
			} else return null;
		} catch (Exception e) {
			System.out.println(e.toString());
			return null;
		}
	}

	public boolean alteraProjeto(PdProjetoBaseModel proj){
		BancoDados bd = new BancoDados();
		
		try{
			boolean commit = bd.AbreConexao();
			Connection con = bd.getConexao();
			
			try{
				con.setAutoCommit(false);
			    CallableStatement st;
		
			    String sql = "update prj_projeto set ";
			    if (proj.getAvalia().equals("sim")){
			    	sql = sql + "avaliacao = 1, ";
			    } else sql = sql + "avaliacao = 0, ";
			    if (proj.getNome() != null){
			    	sql = sql + "nome = " + enove.Util.QuotedStr(proj.getNome()) + ", ";
			    } else sql = sql + "nome = null, ";
			    if (proj.getTitulo() != null){
			    	sql = sql + "titulo = " + enove.Util.QuotedStr(proj.getTitulo()) + ", ";
			    } else sql = sql + "titulo = null, ";
			    if (proj.getDuracao() > 0){
			    	sql = sql + "duracao = " + String.valueOf(proj.getDuracao()) + ", ";
			    } else sql = sql + "duracao = null, ";
			    if (proj.getIdSegmento() != null){
			    	sql = sql + "id_segmento = " + String.valueOf(proj.getIdSegmento()) + ", ";
			    } else sql = sql + "id_segmento = null, ";
			    if (proj.getIdTemaPesquisa() != null){
			    	sql = sql + "id_tema_pesquisa = " + String.valueOf(proj.getIdTemaPesquisa()) + ", ";
			    	if ((proj.getIdTemaPesquisa().equals("1048")) && (proj.getOutroTema() != null)){
			    		sql = sql + "outro_tema = " + enove.Util.QuotedStr(proj.getOutroTema()) + ", ";
			    	} else {
			    		sql = sql + "outro_tema = null, ";
			    	}
			    } else sql = sql + "id_tema_pesquisa = null, outro_tema = null, ";
			    if (proj.getIdCategoriaPesquisa() != null){
			    	sql = sql + "id_categoria_pesquisa = " + String.valueOf(proj.getIdCategoriaPesquisa()) + ", ";
			    } else sql = sql + "id_categoria_pesquisa = null, ";
			    if (proj.getIdTipoProduto() != null){
			    	sql = sql + "id_tipoproduto = " + String.valueOf(proj.getIdTipoProduto()) + ", ";
			    } else sql = sql + "id_tipoproduto = null, ";
			    if (proj.getProduto() != null){
			    	sql = sql + "descricao_produto = " + enove.Util.QuotedStr(proj.getProduto()) + ", ";
			    } else sql = sql + "descricao_produto = null, ";
			    if (proj.getMotivacao() != null){
			    	sql = sql + "motivacao = " + enove.Util.QuotedStr(proj.getMotivacao()) + ", ";
			    } else sql = sql + "motivacao = null, ";
			    if (proj.getOriginalidade() != null){
			    	sql = sql + "originalidade = " + enove.Util.QuotedStr(proj.getOriginalidade()) + ", ";
			    } else sql = sql + "originalidade = null, ";
			    if (proj.getAplicabilidade() != null){
			    	sql = sql + "aplicabilidade = " + enove.Util.QuotedStr(proj.getAplicabilidade()) + ", ";
			    } else sql = sql + "aplicabilidade = null, ";
			    if (proj.getRelevancia() != null){
			    	sql = sql + "relevancia = " + enove.Util.QuotedStr(proj.getRelevancia()) + ", ";
			    } else sql = sql + "relevancia = null, ";
			    if (proj.getRazaocustos() != null){
			    	sql = sql + "razao_b_custos = " + enove.Util.QuotedStr(proj.getRazaocustos()) + ", ";
			    } else sql = sql + "razao_b_custos = null, ";
			    if (proj.getPesquisascorrelatas() != null){
			    	sql = sql + "perq_correlata = " + enove.Util.QuotedStr(proj.getPesquisascorrelatas()) + ", ";
			    } else sql = sql + "perq_correlata = null, ";
			    if (proj.getCodigo() != null){
			    	sql = sql + "codigo_aneel = " + enove.Util.QuotedStr(proj.getCodigo()) + ", ";
			    } else sql = sql + "codigo_aneel = null, ";
			    sql = sql + "XML = 1 ";
			    
			    
			    sql = sql + "where id = " + String.valueOf(proj.getId());
			    
			    st = con.prepareCall(sql);
			    st.execute();
			    
			    sql = "delete from prj_projeto_subtema where idprojeto = ?";
		    	st = con.prepareCall(sql);
		    	st.setInt(1, proj.getId());
				st.execute();
				/*String sCodigo = CodigoSubtema(Integer.valueOf(strSubtema));
				if ((enove.Util.RightStr(sCodigo, 1).equals("X")) && (proj.getOutroSubTema() != null) && (proj.getOutroSubTema().length()>0)) { //if ((proj.getIdTemaPesquisa().equals("1048")) && (proj.getOutroSubTema() != null)){
					sql = "insert into prj_projeto_subtema (idprojeto, idsubtema, outro) values (?, ?, ?)";
			    	st = con.prepareCall(sql);
			    	st.setInt(1, proj.getId());
			    	st.setInt(2, Integer.valueOf(strSubtema));			    	
					st.setString(3, proj.getOutroSubTema());
					st.execute();
				} else {*/				
					for (int x=0; x<proj.getSubtema().size(); x++){
						sql = "insert into prj_projeto_subtema (idprojeto, idsubtema, outro) values (?, ?, ?)";
						st = con.prepareCall(sql);
						st.setInt(1, proj.getId());						
						st.setInt(2, proj.getSubtema().get(x).getId());
						st.setString(3, proj.getSubtema().get(x).getOutro());
						st.execute();
					}
				//}
			    con.commit();
			} catch ( Exception e){
				con.rollback();
				bd.FechaConexao();
				return false;
			}
		} catch (Exception e){
			bd.FechaConexao();
			return false;			
		}
		return true;
	}
	
	public int cadastraProjeto(PdProjetoBaseModel proj){
		BancoDados bd = new BancoDados();
		
		try{
			boolean commit = bd.AbreConexao();
			Connection con = bd.getConexao();
			
			try{
				try {
					bd.AbreConsulta(0, "select seq_id_prj_projeto.nextval as id from dual");
					if (bd.Dados(0).next()){
						proj.setId(bd.Dados(0).getBigDecimal("id").intValue());
					} else {
						proj.setId(0);
						bd.FechaConsulta(0);
						bd.FechaConexao();
						return 0;
					}
					bd.FechaConsulta(0);
				} catch (Exception e){
					bd.FechaConsulta(0);
					bd.FechaConexao();
					return 0;
				}
				
				con.setAutoCommit(false);
			    CallableStatement st;
			    String ins = "values(" + String.valueOf(proj.getId()) + ", 1";
		
			    String sql = "insert into prj_projeto(id, xml, avaliacao";
			    if (proj.getAvalia().equals("sim")){
			    	ins = ins + ", 1";
			    } else ins = ins + ", 0";;
			    
			    if (proj.getNome() != null){
			    	sql = sql + ", nome";
			    	ins = ins + ", " + enove.Util.QuotedStr(proj.getNome());
			    }

			    if (proj.getTitulo() != null){
			    	sql = sql + ", titulo";
			    	ins = ins + ", " + enove.Util.QuotedStr(proj.getTitulo());
			    }
			    
			    if (proj.getDuracao() > 0){
			    	sql = sql + ", duracao";
			    	ins = ins + ", " + String.valueOf(proj.getDuracao());
			    }
			    
			    if (proj.getIdSegmento() != null){
			    	sql = sql + ", id_segmento";
			    	ins = ins + ", " + String.valueOf(proj.getIdSegmento());
			    }
			    
			    if (proj.getIdTemaPesquisa() != null){
			    	sql = sql + ", id_tema_pesquisa";
		    		ins = ins + ", " + String.valueOf(proj.getIdTemaPesquisa());
			    	if ((proj.getIdTemaPesquisa().equals("1048")) && (proj.getOutroTema() != null)){
			    		sql = sql + ", outro_tema";
			    		ins = ins + ", " + enove.Util.QuotedStr(proj.getOutroTema());			    		
			    	}
			    }
			    
			    if (proj.getIdCategoriaPesquisa() != null){
			    	sql = sql + ", id_categoria_pesquisa";
			    	ins = ins + ", " + String.valueOf(proj.getIdCategoriaPesquisa());
			    }
			    
			    if (proj.getIdTipoProduto() != null){
			    	sql = sql + ", id_tipoproduto";
			    	ins = ins + ", " + String.valueOf(proj.getIdTipoProduto());
			    }
			    
			    if (proj.getProduto() != null){
			    	sql = sql + ", descricao_produto";
			    	ins = ins + ", " + enove.Util.QuotedStr(proj.getProduto());
			    }
			    
			    if (proj.getMotivacao() != null){
			    	sql = sql + ", motivacao";
			    	ins = ins + ", " + enove.Util.QuotedStr(proj.getMotivacao());
			    }
			    
			    if (proj.getOriginalidade() != null){
			    	sql = sql + ", originalidade";
			    	ins = ins + ", " + enove.Util.QuotedStr(proj.getOriginalidade());
			    }
			    
			    if (proj.getAplicabilidade() != null){
			    	sql = sql + ", aplicabilidade";
			    	ins = ins + ", " + enove.Util.QuotedStr(proj.getAplicabilidade());
			    }
			    
			    if (proj.getRelevancia() != null){
			    	sql = sql + ", relevancia"; 
			    	ins = ins + ", " + enove.Util.QuotedStr(proj.getRelevancia());
			    }
			    
			    if (proj.getRazaocustos() != null){
			    	sql = sql + ", razao_b_custos";
			    	ins = ins + ", " + enove.Util.QuotedStr(proj.getRazaocustos());
			    }
			    
			    if (proj.getPesquisascorrelatas() != null){
			    	sql = sql + ", perq_correlata";
			    	ins = ins + ", " + enove.Util.QuotedStr(proj.getPesquisascorrelatas());
			    }
			    
			    
			    sql = sql + ") " + ins + ")";
			    
			    st = con.prepareCall(sql);
			    st.execute();
				/*String sCodigo = CodigoSubtema(Integer.valueOf(strSubtema));
				if ((enove.Util.RightStr(sCodigo, 1).equals("X")) && (proj.getOutroSubTema() != null) && (proj.getOutroSubTema().length()>0)) { //if ((proj.getIdTemaPesquisa().equals("1048")) && (proj.getOutroSubTema() != null)){
					sql = "insert into prj_projeto_subtema (idprojeto, idsubtema, outro) values (?, ?, ?)";
			    	st = con.prepareCall(sql);
			    	st.setInt(1, proj.getId());
			    	st.setInt(2, Integer.valueOf(strSubtema));			    	
					st.setString(3, proj.getOutroSubTema());
					st.execute();
				} else {*/				
					for (int x=0; x<proj.getSubtema().size(); x++){
						sql = "insert into prj_projeto_subtema (idprojeto, idsubtema, outro) values (?, ?, ?)";
						st = con.prepareCall(sql);
						st.setInt(1, proj.getId());						
						st.setInt(2, proj.getSubtema().get(x).getId());
						st.setString(3, proj.getSubtema().get(x).getOutro());
						st.execute();
					}
				//}
			    con.commit();
			} catch ( Exception e){
				con.rollback();
				bd.FechaConexao();
				return 0;
			}
		} catch (Exception e){
			bd.FechaConexao();
			return 0;			
		}
		return proj.getId();
	}
	
	
}
