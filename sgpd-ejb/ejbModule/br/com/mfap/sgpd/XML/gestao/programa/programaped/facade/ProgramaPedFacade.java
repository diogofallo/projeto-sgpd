package br.com.mfap.sgpd.XML.gestao.programa.programaped.facade;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.Date;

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

import br.com.mfap.sgpd.XML.gestao.programa.programaped.model.*;
import br.com.mfap.sgpd.usuario.model.Usuario;

public class ProgramaPedFacade {
	private Integer i;	
	private String proponente;
	private String idproponente;
	private String obscomplementar;
	
	public ProgramaPedFacade(Integer i, String proponente) {
		
		this.i = i;
		this.proponente = proponente;
	}
	
	public ProgramaPedFacade(Integer i, String proponente, String idproponente,
			String obscomplementar) {
		
		this.i = i;
		this.proponente = proponente;
		this.idproponente = idproponente;
		this.obscomplementar = obscomplementar;
	}

	public ProgramaPedFacade(){
		
	}
	
	public ProgramaPedFacade(Integer i) {
		
		this.i = i;
	}
	
	public ProgramaPedFacade(ProgramaPedModel programaPedModel) {}
			
	public String getIdproponente() {
		return idproponente;
	}

	public void setIdproponente(String idproponente) {
		this.idproponente = idproponente;
	}

	public Integer getI() {
		return i;
	}


	public void setI(Integer i) {
		this.i = i;
	}


	public String getProponente() {
		return proponente;
	}


	public void setProponente(String proponente) {
		this.proponente = proponente;
	}

	public String getObscomplementar() {
		return obscomplementar;
	}

	public void setObscomplementar(String obscomplementar) {
		this.obscomplementar = obscomplementar;
	}

	
	//=================================================================
	public void proponente(){
		
		EntityManager em = getEM();
		
		String s = "select a.id, a.razao_social " +
        "from prj_entidade a " +
        "where a.id in (select c.fk_entidade_proprietaria " +
                       "from parametros c " +
                       "where c.fkempresa_proprietaria = 1)";	
		
		
		Query q = em.createNativeQuery(s);
		List<Object[]> l=q.getResultList();
		idproponente = l.get(0)[0].toString();
		proponente =l.get(0)[1].toString(); 
		
		
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public Map geralListStr(String s){
		EntityManager em = getEM();	
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		Map l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaGeralStr lgs = new ListaGeralStr();
			if (l.get(x)[0] != null) lgs.setId((String)l.get(x)[0]); else lgs.setId("0"); 
			if (l.get(x)[1] != null) lgs.setNome((String)l.get(x)[1]); else lgs.setNome("");
			if (l.get(x)[1] != null) lgs.setRazaosocial((String)l.get(x)[2]); else lgs.setRazaosocial("");
			lgs.setStatus(1);
			l2.put(lgs.getId(), lgs);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public Map geralListInt(String s){
		EntityManager em = getEM();	
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		
		Map l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaGeralStr lgs = new ListaGeralStr();
			if (l.get(x)[0] != null) lgs.setId(String.valueOf(((BigDecimal)l.get(x)[0]).intValue())); else lgs.setId("0"); 
			if (l.get(x)[1] != null) lgs.setNome((String)l.get(x)[1]); else lgs.setNome("");
			lgs.setStatus(1);
			l2.put(lgs.getId(), lgs);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public String salvar(List<ProgramaPedModel> ls, String strTema, Date dataini, Date datafim, String justtema, String objtema){
		
		EntityManager em = getEM();
		String sql;
		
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
		    
			sql = "";
			int nextval;
			sql = "SELECT pd_programa_seq.nextval as nextval from dual ";					
			
			Query q = em.createNativeQuery(sql);
			Object l = q.getSingleResult();
			nextval = ((BigDecimal)l).intValue();

			
				//Insere
			
			Usuario usuario = (Usuario)Component.getInstance("usuario");
			
				st = con.prepareCall("insert into pd_programa(id, data, inicio_vigencia, fim_vigencia, observacao, id_usuario) " +
						             "values(?, sysdate, ?, ?, ?, ?)");
				st.setInt(1, nextval);
				st.setDate(2, new java.sql.Date(dataini.getTime()));
				st.setDate(3, new java.sql.Date(datafim.getTime()));
				st.setString(4, obscomplementar);
				st.setInt(5, usuario.getId());
				st.execute();
				

				
				st = con.prepareCall("insert into pd_programa_entidade(id_pd_programa, id_prj_entidade, id_prj_funcao_entidade) " +
	            "values(?, ?, ?)");
				st.setInt(1, nextval);
				st.setString(2, idproponente);
				st.setInt(3, 6); //6 Proponente
				st.execute();
				
				for (int x=0; x<ls.size();x++){
				
						//Insere
						st = con.prepareCall("insert into pd_programa_entidade(id_pd_programa, id_prj_entidade, id_prj_funcao_entidade) " +
						"values(?, ?, ?)");
						st.setInt(1, nextval);
						st.setString(2, ls.get(x).getIdentidade());
						st.setInt(3, 2); // 2 Cooperadas
						st.execute();
				}
				
				st = con.prepareCall("insert into pd_programa_tema(id_pd_programa, id_prj_tema_pesquisa, justificativa, objetivo) " +
	            "values(?, ?, ?, ?)");
				st.setInt(1, nextval);
				st.setString(2, strTema);
				st.setString(3, justtema); 
				st.setString(4, objtema); 
				st.execute();
								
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
		

}
