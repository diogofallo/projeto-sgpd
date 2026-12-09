package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.participante.facade;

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
import org.w3c.dom.ls.LSLoadEvent;

import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.ListaGeralStr;
import br.com.mfap.sgpd.XML.projeto.cadastro.participante.model.ProjetoParticipante;
import enove.BancoDados;

public class GestaoParticipanteDAO {
	private Integer i;

	public Map geralListInt(String s) {
		EntityManager em = getEM();
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();

		Map l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaGeralStr lgs = new ListaGeralStr();
			if (l.get(x)[0] != null)
				lgs
						.setId(String.valueOf(((BigDecimal) l.get(x)[0])
								.intValue()));
			else
				lgs.setId("0");
			if (l.get(x)[1] != null)
				lgs.setDescricao((String) l.get(x)[1]);
			else
				lgs.setDescricao("");
			lgs.setStatus(1);
			l2.put(lgs.getId(), lgs);
		}
		l.clear();
		l = null;
		return l2;
	}

	public Map geralListStr(String s) {
		EntityManager em = getEM();
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();

		Map l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaGeralStr lgs = new ListaGeralStr();
			if (l.get(x)[0] != null)
				lgs.setId((String) l.get(x)[0]);
			else
				lgs.setId("0");
			if (l.get(x)[1] != null)
				lgs.setDescricao((String) l.get(x)[1]);
			else
				lgs.setDescricao("");
			lgs.setStatus(1);
			l2.put(lgs.getId(), lgs);
		}
		l.clear();
		l = null;
		return l2;
	}

	public List<ProjetoParticipante> projpartList(int idprojeto) {
		EntityManager em = getEM();
        
		String s = "select a.id_prj_entidade, a.id_prj_participante, b.nome, c.razao_social                         "
				+ "from gestao_projeto_participante a, prj_pessoa b, prj_entidade c                            "
				+ "where b.id = a.id_prj_participante                                                               "
				+ "and c.id = a.id_prj_entidade                                                                     "
				+ "and a.id_projeto_base = " + String.valueOf(idprojeto);

		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();

		List<ProjetoParticipante> l2 = new ArrayList<ProjetoParticipante>();
		for (int x = 0; x < l.size(); x++) {
			ProjetoParticipante pp = new ProjetoParticipante();
			if (l.get(x)[0] != null)
				pp.setIdentidade((String) l.get(x)[0]);
			else
				pp.setIdentidade("0");
			if (l.get(x)[3] != null)
				pp.setRazaosocial((String) l.get(x)[3]);
			else
				pp.setRazaosocial("");

			if (l.get(x)[1] != null)
				pp.setIdpessoa((String) l.get(x)[1]);
			else
				pp.setIdpessoa("0");
			if (l.get(x)[2] != null)
				pp.setNome((String) l.get(x)[2]);
			else
				pp.setNome("");
			pp.setStatus(0);

			pp.setId(i++);
			l2.add(pp);
		}
		l.clear();
		l = null;
		return l2;
	}

	public GestaoParticipanteDAO(Integer i) {
		this.i = i;
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public String salvar(List<ProjetoParticipante> ls, int idprojeto,
			List<ProjetoParticipante> lstDeletados) {
		EntityManager em = getEM();
		String sql = "select a.id,a.nome from prj_pessoa a, gestao_projeto_participante b "
				+ "where b.id_prj_participante = a.id and b.id_projeto_base=-1";
		if (lstDeletados.size() > 0) {
			sql = "select b.id, b.nome "
					+ "from gestao_projeto_participante a, prj_pessoa b "
					+ "where a.id_prj_participante = b.id and "
					+ "      a.id_projeto_base = " + String.valueOf(idprojeto)
					+ " and " + "      a.id_prj_participante in "
					+ geraLista(lstDeletados);
		}
		Query q = em.createNativeQuery(sql);
		List<Object[]> l = q.getResultList();

		BancoDados bd = new BancoDados();
		Connection con = null;
		try {
			boolean lAbriuConexao = bd.AbreConexao();
			if (lAbriuConexao) {
				con = bd.getConexao();
				con.setAutoCommit(false);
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

			for (int x = 0; x < lstDeletados.size(); x++) {
				try {
					st = con
							.prepareCall("delete from gestao_projeto_participante where id_prj_participante = ? and id_projeto_base = ?");
					st.setString(1, lstDeletados.get(x).getIdpessoa());
					st.setInt(2, idprojeto);
					st.execute();
				} catch (Exception e) {
					con.rollback();
					con.setAutoCommit(true);
					con = null;
					bd.FechaConexao();
					return "Não é possível excluir o participante '"
							+ (String) lstDeletados.get(x).getNome()
							+ "' do Projeto.";
				}
				con.setAutoCommit(true);
				con = null;
				bd.FechaConexao();
			}

			// String prop;
			if (ls.size() > 0) {
				for (int x = 0; x < ls.size(); x++) {
					/*
					 * if (ls.get(x).getIdfuncao().equals("6")) prop = "S"; else
					 * prop = "N";
					 */
					sql = "";
					if (ls.get(x).getStatus() == 1) {
						// Insere
						st = con
								.prepareCall("insert into gestao_projeto_participante(id_projeto_base, id_prj_participante, id_prj_entidade) "
										+ "values(?, ?, ?)");
						st.setInt(1, idprojeto);
						st.setString(2, ls.get(x).getIdpessoa());
						st.setString(3, ls.get(x).getIdentidade());
						st.execute();
					}

				}
				con.commit();
				con.setAutoCommit(true);
				bd.FechaConexao();
				return "";
			}
		} catch (Exception e) {
			try {
				con.rollback();
			} catch (SQLException re) {
			}
			try {
				con.setAutoCommit(true);
			} catch (SQLException re) {
			}
			con = null;
			bd.FechaConexao();
			return "Erro ao gravar dados. Tente novamente ou entre em contato com o suporte: "
					+ e.getMessage();
		}
		return "";

	}

	public String geraLista(List<ProjetoParticipante> l) {
		String s = "";
		if (l.size() > 0) {
			s = "('" + l.get(0).getIdpessoa() + "'";
		}
		for (int x = 1; x < l.size(); x++) {
			s = s + ",'" + l.get(x).getIdpessoa() + "'";
		}
		if (s.length() > 0)
			s = s + ")";
		return s;
	}
}
