package br.com.mfap.sgpd.XML.projeto.cadastro.participante.facade;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.hibernate.Session;
import org.jboss.seam.Component;

import enove.BancoDados;

import javax.faces.model.SelectItem;

import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.*;

public class ProjetoParticipanteFacade {
	private Integer i;
	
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
	
	public List<ProjetoParticipante> projpartList(int idprojeto){
		EntityManager em = getEM();	
		String s = "select c.id as ident, c.razao_social, g.id as idpart, g.nome, e.id as idfunc,   " +
				   "       e.descricao as descrfunc, f.id as idtit, f.descricao as descrtit         " +
				   "from prj_projeto_participante b, prj_entidade c, prj_projeto_entidade d,        " +
				   "     prj_funcao_participante e, prj_categoria_participante f, prj_pessoa g      " +
				   "where b.id_categoria_participante = f.id and                                    " +
				   "	  b.id_entidade_empregadora = c.id and                                      " +
			       "	  b.id_projeto = d.id_projeto and                                           " +
				   "	  b.id_funcao_participante = e.id and                                       " +
				   "	  d.id_entidade = c.id and                                                  " +
				   "	  g.id = b.id_pessoa and                                                    " +
                   "      b.id_projeto = " + String.valueOf(idprojeto) + "                          " +
                   "order by c.razao_social "; 
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		List<ProjetoParticipante> l2 = new ArrayList<ProjetoParticipante>();
		for (int x = 0; x < l.size(); x++) {
			ProjetoParticipante pp = new ProjetoParticipante();
			if (l.get(x)[0] != null) pp.setIdentidade((String)l.get(x)[0]); else pp.setIdentidade("0");
			if (l.get(x)[1] != null) pp.setRazaosocial((String)l.get(x)[1]); else pp.setRazaosocial("");
			
			if (l.get(x)[2] != null) pp.setIdpessoa((String)l.get(x)[2]); else pp.setIdpessoa("0");
			if (l.get(x)[3] != null) pp.setNome((String)l.get(x)[3]); else pp.setNome("");
			
			if (l.get(x)[6] != null) pp.setIdtitulo(String.valueOf(((BigDecimal)l.get(x)[6]).intValue())); else pp.setIdtitulo("0");
			if (l.get(x)[7] != null) pp.setTitulo((String)l.get(x)[7]); else pp.setTitulo("");
			
			if (l.get(x)[4] != null) pp.setIdfuncao(String.valueOf(((BigDecimal)l.get(x)[4]).intValue())); else pp.setIdfuncao("0"); 
			if (l.get(x)[5] != null) pp.setFuncao((String)l.get(x)[5]); else pp.setFuncao("");
			pp.setStatus(0);
			
			pp.setId(i++);
			l2.add(pp);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public ProjetoParticipanteFacade(Integer i){
		this.i = i;
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public String salvar(List<ProjetoParticipante> ls, int idprojeto){
		EntityManager em = getEM();

		String sql;
		sql = "select b.id, b.nome                                        " +
        	  "from prj_projeto_participante a, prj_pessoa b              " +
        	  "where a.id_pessoa = b.id and                               " +
        	  "      a.id_projeto = " + String.valueOf(idprojeto) + " and " +
        	  "      a.id_pessoa not in " + geraLista(ls);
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
					st = con.prepareCall("delete from prj_projeto_participante where id_pessoa = ? and id_projeto = ?");
					st.setString(1, (String)l.get(x)[0]);
					st.setInt(2, idprojeto);
					st.execute();
				} catch ( Exception e) {
					con.rollback();
					con.setAutoCommit(true);
					con = null;
					bd.FechaConexao();
					return "Não é possível excluir o participante '" + (String)l.get(x)[1] + "' do Projeto.";
				}
			}			
		
			//String prop;
		
			for (int x=0; x<ls.size();x++){
				/*if (ls.get(x).getIdfuncao().equals("6")) prop = "S";
				else prop = "N";*/
				sql = "";
				if (ls.get(x).getStatus() == 1){
					//Insere
					st = con.prepareCall("insert into prj_projeto_participante(id_projeto, id_pessoa, id_entidade_empregadora, id_categoria_participante, id_funcao_participante) " +
							             "values(?, ?, ?, ?, ?)");
					st.setInt(1, idprojeto);
					st.setString(2, ls.get(x).getIdpessoa());
					st.setString(3, ls.get(x).getIdentidade());
					st.setInt(4, Integer.parseInt(ls.get(x).getIdtitulo()));
					st.setInt(5, Integer.parseInt(ls.get(x).getIdfuncao()));
					st.execute();
				} else if (ls.get(x).getStatus() == 3){
					//Altera
					st = con.prepareCall("update prj_projeto_participante   " +
					  	                 "set id_entidade_empregadora = ?,  " +
					  	                 "    id_funcao_participante = ?,   " +
					  	                 "    id_categoria_participante = ? " +
					  	                 "where id_projeto = ? and " +
					  	                 "      id_pessoa = ?");
					st.setString(1, ls.get(x).getIdentidade());
					st.setInt(2, Integer.parseInt(ls.get(x).getIdfuncao()));
					st.setInt(3, Integer.parseInt(ls.get(x).getIdtitulo()));
					st.setInt(4, idprojeto);
					st.setString(5, ls.get(x).getIdpessoa());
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
	
	public String geraLista(List<ProjetoParticipante> l){
		String s = "";
		if (l.size() > 0){
			s = "('" + l.get(0).getIdpessoa() + "'";
		}
		for (int x=1; x<l.size();x++){
			s = s + ",'" + l.get(x).getIdpessoa() + "'";			
		}
		if (s.length() > 0) s = s + ")";
		return s;
	}

}
