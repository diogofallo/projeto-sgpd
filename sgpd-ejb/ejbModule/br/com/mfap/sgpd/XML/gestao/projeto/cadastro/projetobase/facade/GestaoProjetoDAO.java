package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.model.SelectItem;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.model.GestaoProjetoModel;

public class GestaoProjetoDAO {
	private GestaoProjetoModel selected;
	private String txtCodigo;
	private String txtDescricao;
	private String txtBuscaCodigo;
	private String txtBuscaDescricao;
	private String txtComentarios;
	private String user;

	public String getTxtBuscaCodigo() {
		return txtBuscaCodigo;
	}

	public void setTxtBuscaCodigo(String txtBuscaCodigo) {
		this.txtBuscaCodigo = txtBuscaCodigo;
	}

	public String getTxtBuscaDescricao() {
		return txtBuscaDescricao;
	}

	public void setTxtBuscaDescricao(String txtBuscaDescricao) {
		this.txtBuscaDescricao = txtBuscaDescricao;
	}

	public String getTxtComentarios() {
		return txtComentarios;
	}

	public void setTxtComentarios(String txtComentarios) {
		this.txtComentarios = txtComentarios;
	}

	public String getTxtCodigo() {
		return txtCodigo;
	}

	public void setTxtCodigo(String txtCodigo) {
		this.txtCodigo = txtCodigo;
	}

	public String getTxtDescricao() {
		return txtDescricao;
	}

	public void setTxtDescricao(String txtDescricao) {
		this.txtDescricao = txtDescricao;
	}

	public GestaoProjetoModel getSelected() {
		return selected;
	}

	public void setSelected(GestaoProjetoModel selected) {
		this.selected = selected;
	}

	public GestaoProjetoDAO(GestaoProjetoModel modelo) {
		this.selected = modelo;
		txtBuscaCodigo = "";
		txtBuscaDescricao = "";
		txtCodigo = "";
		txtComentarios = "";
		txtDescricao = "";
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public void edit() {

	}
	
	public void setProjetoNovo(boolean p){
		selected.setNovo(p);
	}

	public List<GestaoProjetoModel> listar() {
		List<GestaoProjetoModel> lstTemaModel = new ArrayList<GestaoProjetoModel>();
		try {
			EntityManager em = getEM();
			String SQL = "select a.id, a.id_prj_participante,a.nome,a.duracao,a.titulo,a.codaneel "
					+ "from gestao_projeto_base a where 1=1";
			if (txtBuscaCodigo.length() > 0) {
				SQL += " and upper(a.nome) like '%"
						+ txtBuscaCodigo.replaceAll("'", "''").toUpperCase()
						+ "%'";
			}
			if (txtBuscaDescricao.length() > 0) {
				SQL += " and upper(a.titulo) like '%"
						+ txtBuscaDescricao.replaceAll("'", "''").toUpperCase()
						+ "%'";
			}
			SQL += " order by a.nome";
			Query q = em.createNativeQuery(SQL);
			List<Object[]> l = q.getResultList();
			try {
				for (int x = 0; x < l.size(); x++) {
					GestaoProjetoModel seg = new GestaoProjetoModel();
					if (l.get(x)[0] != null) {
						seg.setId(((BigDecimal) l.get(x)[0]).intValue());
					} else
						seg.setId(0);
					if (l.get(x)[4] != null) {
						seg.setTitulo(l.get(x)[4].toString());
					} else
						seg.setTitulo(null);
					if (l.get(x)[1] != null) {
						seg.setIdGerente(l.get(x)[1].toString());
					} else
						seg.setIdGerente(null);
					if (l.get(x)[2] != null) {
						seg.setNome(l.get(x)[2].toString());
					} else
						seg.setNome(null);
					if (l.get(x)[3] != null) {
						seg.setDuracao(((BigDecimal) l.get(x)[3]).intValue());
					} else
						seg.setDuracao(0);
					if (l.get(x)[5] != null) {
						seg.setCodanell(l.get(x)[5].toString());
					} else
						seg.setCodanell(null);
					seg.setNovo(true);
					lstTemaModel.add(seg);
				}
			} catch (Exception e) {
				System.out.println(e.toString());
				return new ArrayList<GestaoProjetoModel>();
			} finally {
				l.clear();
				l = null;
			}
		} catch (Exception e) {
			System.out.println(e.toString());
			return new ArrayList<GestaoProjetoModel>();
		}
		return lstTemaModel;
	}

	public List<SelectItem> pessoaList() {
		EntityManager em = getEM();
		String s = "select a.id, a.nome" + " from prj_pessoa a ORDER BY A.NOME";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<SelectItem> l4 = new ArrayList<SelectItem>();
		for (int x = 0; x < l.size(); x++) {
			SelectItem se = new SelectItem("", "");
			if (l.get(x)[0] != null) {
				se.setValue(l.get(x)[0].toString());
			} else
				se.setValue(0);
			if (l.get(x)[1] != null) {
				se.setLabel(l.get(x)[1].toString());
			} else
				se.setLabel("");
			l4.add(se);
		}
		l.clear();
		l = null;
		return l4;
	}

	public void clear() {
		txtCodigo = "";
		txtComentarios = "";
		txtDescricao = "";
		txtBuscaCodigo = "";
		txtBuscaDescricao = "";
		user = "";
	}

	public void destroy() {
	}

	public String insert() {
		// user = Util.getUsuarioAtivo();
		try {
			EntityManager em = getEM();
			String sSQL = "insert into gestao_projeto_base (id_prj_participante,nome,duracao,titulo) "
					+ "values ('"
					+ selected.getIdGerente().replaceAll("'", "''")
					+ "','"
					+ selected.getNome().replaceAll("'", "''").toUpperCase()
					+ "'"
					+ ","
					+ selected.getDuracao()
					+ ",'"
					+ selected.getTitulo().replaceAll("'", "''") + "')";
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		return "";
	}

	public String update() {
		EntityManager em = getEM();
			String sSQL = "update gestao_projeto_base set id_prj_participante='"
					+ selected.getIdGerente().replaceAll("'", "''")
					+ "',"
					+ "nome='"
					+ selected.getNome().replaceAll("'", "''").toUpperCase()
					+ "',"
					+ "duracao= "
					+ selected.getDuracao()
					+ ", titulo='"
					+ selected.getTitulo()
					+ "', codaneel='"
					+ selected.getCodanell() 
					+ "' where id =" + selected.getId();
			
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
		return "";
	}

	public void delete() {
		EntityManager em = getEM();
		String sSQL = " delete from gestao_projeto_atividades a    " +
		              " where a.id_gestao_projeto =          	   " +
		              String.valueOf(selected.getId());
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
		sSQL=" delete from gestao_projeto_participante a           " +
             " where a.id_projeto_base =                           " +
             String.valueOf(selected.getId());
		q = em.createNativeQuery(sSQL);
		q.executeUpdate();
		sSQL = " delete from gestao_custo_entidade a               " +
               " where a.id_gestao_projeto =                       " +
               String.valueOf(selected.getId());
		q = em.createNativeQuery(sSQL);
		q.executeUpdate();
		sSQL = " delete from gestao_projeto_entidade a             " +
               " where a.id_projeto_base =                         " +
               String.valueOf(selected.getId());
		q = em.createNativeQuery(sSQL);
		q.executeUpdate();
		sSQL = " delete from gestao_projeto_base                   " +
		       " WHERE id =                                        " +
		       selected.getId();
		q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}

	public boolean verificaDuracao() {
		if (selected.getDuracao() < 1 || selected.getDuracao() > 60) {
			enove.Util
					.addMessageInfo("A duração do projeto deve estar entre 1 e 60 meses");
			return false;
		}
		return true;
	}
	
	public boolean verificaIgual(){
		EntityManager em = getEM();
		Query q = em.createNativeQuery("select count (*) as total "
				+ "from gestao_projeto_base " + "where upper(nome) = upper('"
				+ selected.getNome() + "')");
		Object o = q.getSingleResult();
		int ob = ((BigDecimal) o).intValue();
		if (ob > 0) {
			enove.Util.addMessageInfo("Já existe um projeto com esse nome.");
			return false;
		}
		return true;
	}
}
