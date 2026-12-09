package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.custoentidade.facade;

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

import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.classecontabil.model.ClasseContabilModel;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.custoentidade.model.CustoEntidadeModel;

import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ProjetoEntidade;


public class GestaoCustoEntidadeDAO {
	private int i;

	public HashMap classes(String idEntidade) {
		EntityManager em = getEM();
		String s = "select a.id, a.descricao "
				+ " from gestao_classe_contabil a " + "where a.id not in"
				+ " (select a.idclassecontabil from gestao_custo_entidade a"
				+ " where identidade = " + Integer.parseInt(idEntidade) + ")";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();

		HashMap l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			ClasseContabilModel lf = new ClasseContabilModel();
			if (l.get(x)[0] != null)
				lf.setId(((BigDecimal) l.get(x)[0]).intValue());
			else
				lf.setId(0);
			if (l.get(x)[1] != null)
				lf.setDescricao(l.get(x)[1].toString());
			else
				lf.setDescricao("");
			l2.put(lf.getId(), lf);
		}
		l.clear();
		l = null;
		return l2;
	}

	public void exclue(CustoEntidadeModel lst, List<CustoEntidadeModel> ls) {
		for (int e = 0; e < ls.size(); e++) {
			if (lst.isNovo() && lst.getId() == ls.get(e).getId()) {
				ls.remove(e);
			} else if (!lst.isAlterado() && ls.get(e).getId() == lst.getId()) {
				EntityManager em = getEM();
				String s = "delete gestao_custo_entidade a "
						+ "where a.idclassecontabil=" + lst.getIdClasseContabil()
						+ " and a.identidade='" + lst.getIdPrjEntidade() + "'";
				Query q = em.createNativeQuery(s);
				q.executeUpdate();
				ls.remove(e);
			}
		}
	}

	public List<CustoEntidadeModel> montaLista(int idProjeto) {
		List<CustoEntidadeModel> lst = new ArrayList<CustoEntidadeModel>();
		EntityManager em = getEM();
		String sql = "";
		sql = "select a.valor, a.identidade, a.idclassecontabil, b.razao_social, c.descricao "
				+ "from gestao_custo_entidade a, prj_entidade b, gestao_classe_contabil c "
				+ "where identidade in (select id "
				+ "from prj_entidade "
				+ "where id in (select id_prj_entidade "
				+ "from gestao_projeto_entidade "
				+ "where id_projeto_base = "
				+ idProjeto
				+ ")) and b.id= a.identidade and c.id= a.idclassecontabil order by a.identidade";
		Query q = em.createNativeQuery(sql);
		List<Object[]> l = q.getResultList();
		for (int o = 0; o < l.size(); o++) {
			CustoEntidadeModel modelo = new CustoEntidadeModel();
			modelo.setId(o);
			modelo.setValor(((BigDecimal) l.get(o)[0]).doubleValue());
			modelo.setIdPrjEntidade(l.get(o)[1].toString());
			modelo.setIdClasseContabil(((BigDecimal) l.get(o)[2]).intValue());
			modelo.setEnt(l.get(o)[3].toString());
			modelo.setDes(l.get(o)[4].toString());
			modelo.setNovo(false);
			lst.add(modelo);
		}
		return lst;
	}

	public List<ProjetoEntidade> projentList(int idprojeto) {
		EntityManager em = getEM();
		String s = "select a.id_projeto_base, b.id, b.razao_social, c.id, c.descricao       "
				+ "from gestao_projeto_entidade a, prj_entidade b, prj_funcao_entidade c "
				+ "where a.id_prj_entidade = b.id and                                     "
				+ "      NVL(a.id_funcao_entidade,6) = c.id and                       "
				+ "      a.id_projeto_base = " + String.valueOf(idprojeto);
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();

		List<ProjetoEntidade> l2 = new ArrayList<ProjetoEntidade>();
		for (int x = 0; x < l.size(); x++) {
			ProjetoEntidade pe = new ProjetoEntidade();
			if (l.get(x)[0] != null)
				pe.setIdprojeto(((BigDecimal) l.get(x)[0]).intValue());
			else
				pe.setIdprojeto(0);
			if (l.get(x)[1] != null)
				pe.setIdentidade(l.get(x)[1].toString());
			else
				pe.setIdentidade("");
			if (l.get(x)[2] != null)
				pe.setRazaosocial(l.get(x)[2].toString());
			else
				pe.setRazaosocial("");
			if (l.get(x)[3] != null)
				pe.setIdfuncao(l.get(x)[3].toString());
			else
				pe.setIdfuncao("0");
			if (l.get(x)[4] != null)
				pe.setFuncao(l.get(x)[4].toString());
			else
				pe.setFuncao("");
			pe.setStatusentidade(0);
			pe.setId(i++);
			l2.add(pe);
		}
		l.clear();
		l = null;
		return l2;
	}

	public GestaoCustoEntidadeDAO(Integer i) {
		this.i = i;
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public void salvar(List<CustoEntidadeModel> ls, int idProjeto) {
		EntityManager em = getEM();
		String sql = "";
		for (int i = 0; i < ls.size(); i++) {
			if (ls.get(i).isNovo()) {
				sql = "insert into gestao_custo_entidade (idclassecontabil, identidade, valor, id_gestao_projeto) "
						+ "values("
						+ ls.get(i).getIdClasseContabil()
						+ ",'"
						+ ls.get(i).getIdPrjEntidade()
						+ "',"
						+ ls.get(i).getValor() + "," 
						+ idProjeto +	")";
				
				Query q = em.createNativeQuery(sql);
				q.executeUpdate();
			}
		}
	}
	
	public String geraLista(List<CustoEntidadeModel> l) {
		String s = "";
		if (l.size() > 0) {
			s = "('" + l.get(0).getIdPrjEntidade() + "'";
		}
		for (int x = 1; x < l.size(); x++) {
			s = s + ",'" + l.get(x).getIdPrjEntidade() + "'";
		}
		if (s.length() > 0)
			s = s + ")";
		return s;
	}
}
