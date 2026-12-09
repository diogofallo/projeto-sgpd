package br.com.mfap.sgpd.XML.cadastro.tema.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.cadastro.tema.model.TemaModel;

import enove.Util;

public class PdTemaDAO {
	private TemaModel selected;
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

	public TemaModel getSelected() {
		return selected;
	}

	public void setSelected(TemaModel selected) {
		this.selected = selected;
	}

	public PdTemaDAO(TemaModel modelo) {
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

	public List<TemaModel> listar() {
		List<TemaModel> lstTemaModel = new ArrayList<TemaModel>();
		try {
			EntityManager em = getEM();
			String SQL = "select a.id, a.codigo,a.descricao,a.usuario,a.comentarios,a.xml "
					+ "from prj_tema_pesquisa a where a.xml=1";
			if (txtBuscaCodigo.length() > 0) {
				SQL += " and upper(a.codigo) like '%"
						+ txtBuscaCodigo.replaceAll("'", "''").toUpperCase()
						+ "%'";
			}
			if (txtBuscaDescricao.length() > 0) {
				SQL += " and upper(a.descricao) like '%"
						+ txtBuscaDescricao.replaceAll("'", "''").toUpperCase()
						+ "%'";
			}
			Query q = em.createNativeQuery(SQL);
			List<Object[]> l = q.getResultList();
			try {

				for (int x = 0; x < l.size(); x++) {
					TemaModel seg = new TemaModel();
					if (l.get(x)[1] != null) {
						seg.setCodigo(l.get(x)[1].toString());
					} else
						seg.setCodigo(null);
					if (l.get(x)[4] != null) {
						seg.setComentario(l.get(x)[4].toString());
					} else
						seg.setComentario(null);
					if (l.get(x)[3] != null) {
						seg.setUser(l.get(x)[3].toString());
					} else
						seg.setUser(null);
					if (l.get(x)[2] != null) {
						seg.setDescricao(l.get(x)[2].toString());
					} else
						seg.setDescricao(null);
					if (l.get(x)[0] != null) {
						seg.setId(((BigDecimal) l.get(x)[0]).intValue());
					} else
						seg.setId(0);
					if (l.get(x)[5] != null) {
						seg.setXml(((BigDecimal) l.get(x)[5]).intValue());
					} else
						seg.setXml(0);
					lstTemaModel.add(seg);
				}
			} catch (Exception e) {
				System.out.println(e.toString());
				return new ArrayList<TemaModel>();
			} finally {
				l.clear();
				l = null;
			}
		} catch (Exception e) {
			System.out.println(e.toString());
			return new ArrayList<TemaModel>();
		}
		return lstTemaModel;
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

	public void insert() {
		if (verificaCampos()) {
			user = Util.getUsuarioAtivo();
			EntityManager em = getEM();
			String sSQL = "insert into prj_tema_pesquisa (codigo, descricao, comentarios, usuario,xml) "
					+ "values ('"
					+ selected.getCodigo().replaceAll("'", "''").toUpperCase()
					+ "'"
					+ ",'"
					+ selected.getDescricao().replaceAll("'", "''")
					+ "'"
					+ ",'"
					+ selected.getComentario().replaceAll("'", "''")
					+ "'" + ",'" + user + "',1)";
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
		} else {
			enove.Util.addMessage("Você deve preencher todos os campos");
		}
	}

	public void update() {
		if (verificaCampos()) {
			user = Util.getUsuarioAtivo();
			EntityManager em = getEM();
			String sSQL = "update prj_tema_pesquisa set codigo='"
					+ selected.getCodigo().toUpperCase() + "'," + "descricao='"
					+ selected.getDescricao() + "'," + "comentarios='"
					+ selected.getComentario() + "'," + "usuario='" + user
					+ "', " + "xml=1 " + "where id =" + selected.getId();
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
		} else {
			enove.Util.addMessage("Você deve preencher todos os campos");
		}
	}

	public void delete() {
		EntityManager em = getEM();
		String sSQL = "delete from prj_tema_pesquisa" + " WHERE id ="
				+ selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}

	private boolean verificaCampos() {
		if (selected.getCodigo().length() < 1)
			return false;
		if (selected.getDescricao().length() < 1)
			return false;
		return true;
	}
}
