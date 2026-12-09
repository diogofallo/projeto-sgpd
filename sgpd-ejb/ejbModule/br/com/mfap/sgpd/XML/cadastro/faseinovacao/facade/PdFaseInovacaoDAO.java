package br.com.mfap.sgpd.XML.cadastro.faseinovacao.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.cadastro.faseinovacao.model.FaseInovacaoModel;
import enove.Util;

public class PdFaseInovacaoDAO {
	private FaseInovacaoModel selected;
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

	public FaseInovacaoModel getSelected() {
		return selected;
	}

	public void setSelected(FaseInovacaoModel selected) {
		this.selected = selected;
	}

	public PdFaseInovacaoDAO(FaseInovacaoModel modelo) {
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

	public List<FaseInovacaoModel> listar() {
		List<FaseInovacaoModel> lstSegmentoModel = new ArrayList<FaseInovacaoModel>();
		try {
			EntityManager em = getEM();
			String SQL = "select a.id, a.codigo,a.descricao,a.usuario,a.comentarios "
					+ "from prj_categoria_pesquisa a where a.xml=1";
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
					FaseInovacaoModel seg = new FaseInovacaoModel();
					if (l.get(x)[1] != null) {
						seg.setCodigo(l.get(x)[1].toString());
					} else
						seg.setCodigo(null);
					if (l.get(x)[4] != null) {
						seg.setComentarios(l.get(x)[4].toString());
					} else
						seg.setComentarios(null);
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
					lstSegmentoModel.add(seg);
				}
			} catch (Exception e) {
				System.out.println(e.toString());
			} finally {
				l.clear();
				l = null;
			}
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		return lstSegmentoModel;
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
		// TODO Auto-generated method stub

	}

	public void insert() {
		user = Util.getUsuarioAtivo();
		EntityManager em = getEM();
		String sSQL = "insert into prj_categoria_pesquisa (codigo, descricao, comentarios, usuario) "
				+ "values ('"
				+ selected.getCodigo().replaceAll("'", "''").toUpperCase()
				+ "'"
				+ ",'"
				+ selected.getDescricao().replaceAll("'", "''")
				+ "'"
				+ ",'"
				+ selected.getComentarios().replaceAll("'", "''")
				+ "'"
				+ ",'"
				+ user
				+ "')";
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}

	public void update() {
		user = Util.getUsuarioAtivo();
		EntityManager em = getEM();
		String sSQL = "update prj_categoria_pesquisa set codigo='" + selected.getCodigo().toUpperCase()
				+ "'," + "descricao='" + selected.getDescricao() + "',"
				+ "comentarios='" + selected.getComentarios() + "',"
				+ "usuario='" + user + "' " + "where id =" + selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}
	
	public void delete(){
		EntityManager em = getEM();
		String sSQL = "delete from prj_categoria_pesquisa"+ 
		" WHERE id =" + selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}
}
