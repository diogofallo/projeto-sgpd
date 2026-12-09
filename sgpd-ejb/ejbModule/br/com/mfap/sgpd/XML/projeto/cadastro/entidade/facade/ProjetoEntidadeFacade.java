package br.com.mfap.sgpd.XML.projeto.cadastro.entidade.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.hibernate.Session;
import org.jboss.seam.Component;

import javax.faces.model.SelectItem;

import java.sql.CallableStatement;
import java.sql.SQLException;

import java.sql.Connection;

import enove.BancoDados;

import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.*;


public class ProjetoEntidadeFacade {
	private Integer i;
	public HashMap entidadeList(int idprojeto){
		EntityManager em = getEM();	
		String s = "select id, razao_social from prj_entidade where id not in (" +
		           "select id_entidade from prj_projeto_entidade where id_projeto = " + String.valueOf(idprojeto) + ")";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		HashMap l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaEntidade le = new ListaEntidade();
			if (l.get(x)[0] != null) le.setIdentidade((String)l.get(x)[0]); else le.setIdentidade(""); 
			if (l.get(x)[1] != null) le.setRazaosocial((String)l.get(x)[1]); else le.setRazaosocial("");
			le.setStatus(1);
			l2.put(le.getIdentidade(), le);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public HashMap funcaoList(){
		EntityManager em = getEM();	
		String s = "select id, descricao from prj_funcao_entidade where xml = 1";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		HashMap l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaFuncao lf = new ListaFuncao();
			if (l.get(x)[0] != null) lf.setIdfuncao(((BigDecimal)l.get(x)[0]).toString()); else lf.setIdfuncao("0"); 
			if (l.get(x)[1] != null) lf.setFuncao((String)l.get(x)[1]); else lf.setFuncao("");
			l2.put(lf.getIdfuncao(), lf);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public List<ProjetoEntidade> projentList(int idprojeto){
		EntityManager em = getEM();	
		String s = "select a.id_projeto, b.id, b.razao_social, c.id, c.descricao       " +
                   "from prj_projeto_entidade a, prj_entidade b, prj_funcao_entidade c " +
                   "where a.id_entidade = b.id and                                     " +
                   "      NVL(a.id_funcao_entidade,6) = c.id and                       " +
                   "      a.id_projeto = " + String.valueOf(idprojeto); 
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		List<ProjetoEntidade> l2 = new ArrayList<ProjetoEntidade>();
		for (int x = 0; x < l.size(); x++) {
			ProjetoEntidade pe = new ProjetoEntidade();
			if (l.get(x)[0] != null) pe.setIdprojeto(((BigDecimal)l.get(x)[0]).intValue()); else pe.setIdprojeto(0);
			if (l.get(x)[1] != null) pe.setIdentidade((String)l.get(x)[1]); else pe.setIdentidade("");
			if (l.get(x)[2] != null) pe.setRazaosocial((String)l.get(x)[2]); else pe.setRazaosocial("");
			if (l.get(x)[3] != null) pe.setIdfuncao(((BigDecimal)l.get(x)[3]).toString()); else pe.setIdfuncao("0"); 
			if (l.get(x)[4] != null) pe.setFuncao((String)l.get(x)[4]); else pe.setFuncao("");
			pe.setStatusentidade(0);
			pe.setId(i++);
			l2.add(pe);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public ProjetoEntidadeFacade(Integer i){
		this.i = i;
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public String salvar(List<ProjetoEntidade> ls, int idprojeto){
		EntityManager em = getEM();
		
		String sql;
		sql = "select b.id, b.razao_social " +
        	  "from prj_projeto_entidade a, prj_entidade b " +
        	  "where a.id_entidade = b.id and " +
        	  "      a.id_projeto = " + String.valueOf(idprojeto) + " and " +
        	  "      a.id_entidade not in " + geraLista(ls);
		Query q = em.createNativeQuery(sql);
		List<Object[]> l = q.getResultList();
		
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
		
			for (int x=0; x<l.size();x++){
				try{
					st = con.prepareCall("delete from prj_projeto_entidade where id_entidade = ? and id_projeto = ?");
					st.setString(1, (String)l.get(x)[0]);
					st.setInt(2, idprojeto);
					st.execute();
				} catch ( Exception e) {
					con.rollback();
					con.setAutoCommit(true);
					con = null;
					bd.FechaConexao();
					return "Não é possível excluir a entidade '" + (String)l.get(x)[1] + "' do Projeto.";
				}
			}			
		
			String prop;
		
			for (int x=0; x<ls.size();x++){
				if (ls.get(x).getIdfuncao().equals("6")) prop = "S";
				else prop = "N";
				sql = "";
				if (ls.get(x).getStatusentidade() == 1){
					//Insere
					st = con.prepareCall("insert into prj_projeto_entidade(id_projeto, id_entidade, id_funcao_entidade, proponente) " +
							             "values(?, ?, ?, ?)");
					st.setInt(1, idprojeto);
					st.setString(2, ls.get(x).getIdentidade());
					st.setInt(3, Integer.parseInt(ls.get(x).getIdfuncao()));
					st.setString(4, prop);
					st.execute();
				} else if (ls.get(x).getStatusentidade() == 3){
					//Altera
					st = con.prepareCall("update prj_projeto_entidade " +
					  	                 "set id_funcao_entidade = ?, " +
					  	                 "    proponente = ? " +
					  	                 "where a.id_projeto = ? and " +
					  	                 "      a.id_entidade = ?");
					st.setInt(1, Integer.parseInt(ls.get(x).getIdfuncao()));
					st.setString(2, prop);
					st.setInt(3, idprojeto);
					st.setString(4, ls.get(x).getIdentidade());
					st.execute();
				}

			}
			
			con.commit();
			con.setAutoCommit( true );
			bd.FechaConexao();
			return "";
		} catch (Exception e) {
			try { con.rollback(); } catch ( SQLException re ) {}
			try { con.setAutoCommit( true ); } catch ( SQLException re ) {}
            con = null;
			bd.FechaConexao();
			return "Erro ao gravar dados. Tente novamente ou entre em contato com o suporte: " + e.getMessage();
		}
	}
	
	public String geraLista(List<ProjetoEntidade> l){
		String s = "";
		if (l.size() > 0){
			s = "('" + l.get(0).getIdentidade() + "'";
		}
		for (int x=1; x<l.size();x++){
			s = s + ",'" + l.get(x).getIdentidade() + "'";			
		}
		if (s.length() > 0) s = s + ")";
		return s;
	}
}
