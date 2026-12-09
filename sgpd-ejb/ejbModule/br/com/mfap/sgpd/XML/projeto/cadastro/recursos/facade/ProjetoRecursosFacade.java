package br.com.mfap.sgpd.XML.projeto.cadastro.recursos.facade;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import enove.BancoDados;

import br.com.mfap.sgpd.XML.projeto.cadastro.recursos.model.ProjetoRecursos;
import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.ListaGeralStr;


public class ProjetoRecursosFacade {
	private Integer i;
	
	public Map geralListInt(String s){
		EntityManager em = getEM();	
		//String s = "select id, descricao from prj_funcao_participante where xml = 1";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		Map l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaGeralStr lgs = new ListaGeralStr();
			if (l.get(x)[0] != null) lgs.setId(((BigDecimal)l.get(x)[0]).toString()); else lgs.setId("0"); 
			if (l.get(x)[1] != null) lgs.setDescricao((String)l.get(x)[1]); else lgs.setDescricao("");
			l2.put(lgs.getId(), lgs);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public Map geralListStr(String s, int i){
		EntityManager em = getEM();	
		//String s = "select id, descricao from prj_funcao_participante where xml = 1";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		Map l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaGeralStr lgs = new ListaGeralStr();
			if (l.get(x)[0] != null) lgs.setId((String)l.get(x)[0]); else lgs.setId("0"); 
			if (l.get(x)[1] != null) lgs.setDescricao((String)l.get(x)[1]); else lgs.setDescricao("");
			if (i == 3){
				if (l.get(x)[2] != null) lgs.setTipo((String)l.get(x)[2]); else lgs.setTipo("N");
			}
			l2.put(lgs.getId(), lgs);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public List<ProjetoRecursos> projrecList(int idprojeto){
		EntityManager em = getEM();
		String s = "select a.valor, c.id, c.razao_social, e.id as idexec,                " + 
                   "e.razao_social as exec, f.id as idcc, f.descricao as cc              " +
                   "from xml_entidade_recurso a, prj_projeto_entidade b, prj_entidade c, " + 
                   "     prj_projeto_entidade d, prj_entidade e, prj_rubrica_aneel f     " +
                   "where a.id_entidade_pagadora = b.id and                              " +
                   "      a.id_entidade_recebedora = d.id and                            " +
                   "      a.id_rubrica_aneel = f.id and                                  " +
                   "      b.id_entidade = c.id and                                       " +
                   "      d.id_entidade = e.id and                                       " +
                   "      b.id_projeto = " + String.valueOf(idprojeto);
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		List<ProjetoRecursos> l2 = new ArrayList<ProjetoRecursos>();
		for (int x = 0; x < l.size(); x++) {
			ProjetoRecursos pp = new ProjetoRecursos();
			if (l.get(x)[0] != null) pp.setValor(((BigDecimal)l.get(x)[0]).doubleValue()); else pp.setValor(0.00);
			
			if (l.get(x)[1] != null) pp.setIdentidade((String)l.get(x)[1]); else pp.setIdentidade("0");
			if (l.get(x)[2] != null) pp.setRazaosocial((String)l.get(x)[2]); else pp.setRazaosocial("");
			
			if (l.get(x)[3] != null) pp.setIdexecutora((String)l.get(x)[3]); else pp.setIdexecutora("0");
			if (l.get(x)[4] != null) pp.setExecutora((String)l.get(x)[4]); else pp.setExecutora("");
			
			if (l.get(x)[5] != null) pp.setIdcc(((BigDecimal)l.get(x)[5]).toString()); else pp.setIdcc("0");
			if (l.get(x)[6] != null) pp.setCc((String)l.get(x)[6]); else pp.setCc("");
			
			pp.setId(i++);
			l2.add(pp);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public ProjetoRecursosFacade(){
		i = 0;
	}
	
	public String salvar(List<ProjetoRecursos> ls, int idprojeto){

		BancoDados bd = new BancoDados();		
		Connection con = null;
		try{
			boolean lAbriuConexao = bd.AbreConexao();
			if (lAbriuConexao) {
				con = bd.getConexao();
				con.setAutoCommit( false );
			} else {
				return "Erro ao gravar dados. Tente novamente ou entre em contato com o suporte";
			}
		} catch (Exception e) {
			con = null;
			e.printStackTrace();
			return "Erro ao gravar dados: " + e.getMessage();
		}
		
		try {
		    CallableStatement st;
		
			st = con.prepareCall("delete from   xml_entidade_recurso  " +        
                                 "where  id_entidade_pagadora in      " +
                                 "       (Select id                   " +
                                 "        From   prj_projeto_entidade " +
                                 "        where  id_projeto = ? )     ");
			st.setInt(1, idprojeto);
			st.execute();
		
			for (int x=0; x<ls.size();x++){
					//Insere
					st = con.prepareCall("insert into xml_entidade_recurso(id_Rubrica_Aneel,          " +
							             "       id_entidade_pagadora, id_entidade_recebedora, valor) " +
							             "select ? as ID_Rubrica_Aneel, a.ID as ID_Entidate_Pagadora, " +
                                         "       b.ID as ID_Entidade_Recebedora, ? as Valor           " +
                            			 "from   prj_projeto_entidade a,                              " +
                            			 "       prj_projeto_entidade b                               " +
                            			 "where  a.id_projeto = b.id_projeto and                      " +
                            			 "       b.id_projeto = ? and                                 " +
                            			 "       a.id_entidade = ? and                                " +
                            			 "       b.id_entidade = ?                                    "); 
					if (ls.get(x).getValor()<=0) {
						con.rollback();
						con.setAutoCommit(true);
						con = null;
						bd.FechaConexao();
						return "Todos os valores devem ser maior que zero.";						
					}
					st.setInt(1, Integer.parseInt(ls.get(x).getIdcc()) );
					st.setDouble(2, ls.get(x).getValor());
					st.setInt(3, idprojeto);
					st.setString(4, ls.get(x).getIdentidade());
					st.setString(5, ls.get(x).getIdexecutora());
					
					st.execute();
			} 
			con.commit();
			con.setAutoCommit( true );
			bd.FechaConexao();
			return "";			
		} catch (Exception e){
			try { con.rollback(); } catch ( SQLException re ) {}
			try { con.setAutoCommit( true ); } catch ( SQLException re ) {}
            con = null;
			bd.FechaConexao();
			return "Erro ao gravar dados. Tente novamente ou entre em contato com o suporte: " + e.getMessage();
		}
	}

	public Integer getI() {
		return i;
	}

	public void setI(Integer i) {
		this.i = i;
	}
}
