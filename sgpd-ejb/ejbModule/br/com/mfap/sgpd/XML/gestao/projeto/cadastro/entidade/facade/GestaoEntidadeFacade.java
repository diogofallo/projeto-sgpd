package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.entidade.facade;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ListaEntidade;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ListaFuncao;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ProjetoEntidade;
import enove.BancoDados;

public class GestaoEntidadeFacade {
	private Integer i;
	private String status;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public HashMap entidadeList(int idprojeto) {
		EntityManager em = getEM();
		String s = "select id, razao_social from prj_entidade where id not in ("
				+ "select id_prj_entidade from gestao_projeto_entidade where id_projeto_base = "
				+ String.valueOf(idprojeto) + ")";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();

		HashMap l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaEntidade le = new ListaEntidade();
			if (l.get(x)[0] != null)
				le.setIdentidade((String) l.get(x)[0]);
			else
				le.setIdentidade("");
			if (l.get(x)[1] != null)
				le.setRazaosocial((String) l.get(x)[1]);
			else
				le.setRazaosocial("");
			le.setStatus(1);
			l2.put(le.getIdentidade(), le);
		}
		l.clear();
		l = null;
		return l2;
	}

	public HashMap funcaoList() {
		EntityManager em = getEM();
		String s = "select id, descricao from prj_funcao_entidade where xml = 1";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();

		HashMap l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ListaFuncao lf = new ListaFuncao();
			if (l.get(x)[0] != null)
				lf.setIdfuncao(((BigDecimal) l.get(x)[0]).toString());
			else
				lf.setIdfuncao("0");
			if (l.get(x)[1] != null)
				lf.setFuncao((String) l.get(x)[1]);
			else
				lf.setFuncao("");
			l2.put(lf.getIdfuncao(), lf);
		}
		l.clear();
		l = null;
		return l2;
	}

	public List<ProjetoEntidade> projentList(int idprojeto) {
		EntityManager em = getEM();
		String s = "select a.id, a.id_projeto_base,  b.id as entidade, b.razao_social, c.id as funcao, c.descricao "
				+ "from gestao_projeto_entidade a, prj_entidade b, prj_funcao_entidade c                           "
				+ "where a.id_prj_entidade = b.id and                                                              "
				+ "NVL(a.id_funcao_entidade,6) = c.id and                                                          "
				+ "a.id_projeto_base =                                                                             "
				+ String.valueOf(idprojeto)
				+ " order by a.id_funcao_entidade                                                                  ";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();

		List<ProjetoEntidade> l2 = new ArrayList<ProjetoEntidade>();
		for (int x = 0; x < l.size(); x++) {
			ProjetoEntidade pe = new ProjetoEntidade();
			if (l.get(x)[0] != null)
				pe.setId(((BigDecimal) l.get(x)[0]).intValue());
			else
				pe.setId(0);
			if (l.get(x)[1] != null)
				pe.setIdprojeto(((BigDecimal) l.get(x)[1]).intValue());
			else
				pe.setIdprojeto(0);
			if (l.get(x)[2] != null)
				pe.setIdentidade(l.get(x)[2].toString());
			else
				pe.setIdentidade("");
			if (l.get(x)[3] != null)
				pe.setRazaosocial((String) l.get(x)[3]);
			else
				pe.setRazaosocial("");
			if (l.get(x)[4] != null)
				pe.setIdfuncao(((BigDecimal) l.get(x)[4]).toString());
			else
				pe.setIdfuncao("0");
			if (l.get(x)[5] != null)
				pe.setFuncao((String) l.get(x)[5]);
			else
				pe.setFuncao("");
			pe.setStatusentidade(0);
			l2.add(pe);
		}
		l.clear();
		l = null;
		return l2;
	}

	public GestaoEntidadeFacade(Integer i) {
		this.i = i;
		status="";
	}

	public boolean verificaIgual(ProjetoEntidade selected, int idProjeto) {
		EntityManager em = getEM();
		Query q = em.createNativeQuery("select count (*) as total "
				+ "from gestao_projeto_entidade "
				+ "where upper(id_funcao_entidade) = upper('"
				+ selected.getIdfuncao() + "') and id_projeto_base="
				+ idProjeto);
		Object o = q.getSingleResult();
		int ob = ((BigDecimal) o).intValue();
		if (ob > 0) {
			enove.Util.addMessageInfo("Já existe uma entidade proponente");
			return false;
		}
		return true;
	}

	public boolean insert(ProjetoEntidade selected, int idProjeto) {
		EntityManager em = getEM();
		if (selected.getFuncao().equals("Proponente")) {
			if (!verificaIgual(selected, idProjeto)) {
				return false;
			} else {
				String sSQL = "insert into gestao_projeto_entidade "
						+ "(id_projeto_base, id_prj_entidade, id_funcao_entidade) "
						+ "values(" + idProjeto + ",'"
						+ selected.getIdentidade() + "'" + ",'"
						+ selected.getIdfuncao() + "')";
				Query q = em.createNativeQuery(sSQL);
				q.executeUpdate();
			}
			return true;
		} else {
			String sSQL = "insert into gestao_projeto_entidade "
					+ "(id_projeto_base, id_prj_entidade, id_funcao_entidade) "
					+ "values(" + idProjeto + ",'" + selected.getIdentidade()
					+ "'" + ",'" + selected.getIdfuncao() + "')";
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
		}
		return true;
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public void delete(ProjetoEntidade selected) {
		EntityManager em = getEM();
		String sSQL = "delete from gestao_projeto_entidade" + " WHERE id ="
				+ selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}

	public String geraLista(List<ProjetoEntidade> l) {
		String s = "";
		if (l.size() > 0) {
			s = "('" + l.get(0).getIdentidade() + "'";
		}
		for (int x = 1; x < l.size(); x++) {
			s = s + ",'" + l.get(x).getIdentidade() + "'";
		}
		if (s.length() > 0)
			s = s + ")";
		return s;
	}
}
