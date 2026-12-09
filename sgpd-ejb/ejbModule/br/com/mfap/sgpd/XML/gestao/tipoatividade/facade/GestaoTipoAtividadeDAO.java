package br.com.mfap.sgpd.XML.gestao.tipoatividade.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.faces.model.SelectItem;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.gestao.tipoatividade.model.TipoAtividadeModel;

import enove.Util;

public class GestaoTipoAtividadeDAO {
	private TipoAtividadeModel selected;
	private String txtCodigo;
	private String txtDescricao;
	private String txtBuscaCodigo;
	private int txtBuscaDescricao;
	private String txtComentarios;
	private String user;

	public TipoAtividadeModel getSelected() {
		return selected;
	}

	public void setSelected(TipoAtividadeModel selected) {
		this.selected = selected;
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

	public String getTxtBuscaCodigo() {
		return txtBuscaCodigo;
	}

	public void setTxtBuscaCodigo(String txtBuscaCodigo) {
		this.txtBuscaCodigo = txtBuscaCodigo;
	}

	public int getTxtBuscaDescricao() {
		return txtBuscaDescricao;
	}

	public void setTxtBuscaDescricao(int txtBuscaDescricao) {
		this.txtBuscaDescricao = txtBuscaDescricao;
	}

	public String getTxtComentarios() {
		return txtComentarios;
	}

	public void setTxtComentarios(String txtComentarios) {
		this.txtComentarios = txtComentarios;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public GestaoTipoAtividadeDAO(TipoAtividadeModel modelo) {
		this.selected = modelo;
		txtBuscaCodigo = "";
		txtBuscaDescricao = -1;
		txtCodigo = "";
		txtComentarios = "";
		txtDescricao = "";
		user = "";
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<SelectItem> temaList(){
		EntityManager em = getEM();	
		String s = "select a.id, a.descricao"
					+" from gestao_classe_contabil a";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<SelectItem> l4 = new ArrayList<SelectItem>();
		for (int x = 0; x < l.size(); x++) {
			SelectItem se = new SelectItem("","");
			if (l.get(x)[0] != null) {
				se.setValue(((BigDecimal) l.get(x)[0]).intValue());
			} else
				se.setValue(0);
			if (l.get(x)[1] != null) {
				se.setLabel(l.get(x)[1].toString());
			} else
				se.setLabel(null);
			l4.add(se);
		}
		l.clear();
		l = null;
		return l4;
	}

	public List<TipoAtividadeModel> listar() {
		List<TipoAtividadeModel> lstTemaModel = new ArrayList<TipoAtividadeModel>();
		try {
			EntityManager em = getEM();
			String SQL = "select a.id, a.codigo,a.descricao,a.usuario,a.comentarios,a.idclasse "
					+ "from gestao_atividade a where 1=1";
			if(txtBuscaDescricao>-1){
				SQL+=" and a.idclasse="+txtBuscaDescricao;
			}
			Query q = em.createNativeQuery(SQL);
			List<Object[]> l = q.getResultList();
			try {
				for (int x = 0; x < l.size(); x++) {
					TipoAtividadeModel seg = new TipoAtividadeModel();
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
						seg.setFkClasse(((BigDecimal) l.get(x)[5]).intValue());
					} else
						seg.setFkClasse(0);
					lstTemaModel.add(seg);
				}
			} catch (Exception e) {
				System.out.println(e.toString());
				return new ArrayList<TipoAtividadeModel>();
			} finally {
				l.clear();
				l = null;
			}
		} catch (Exception e) {
			System.out.println(e.toString());
			return new ArrayList<TipoAtividadeModel>();
		}
		return lstTemaModel;
	}

	public void clear() {
		txtCodigo = "";
		txtComentarios = "";
		txtDescricao = "";
		txtBuscaCodigo = "";
		txtBuscaDescricao = -1;
		user = "";
	}

	public void insert() {
		user = Util.getUsuarioAtivo();
		EntityManager em = getEM();
		String sSQL = "insert into gestao_atividade (codigo, descricao, comentarios, usuario, idclasse) "
				+ "values ('"
				+ selected.getCodigo().replaceAll("'", "''")
				+ "'"
				+ ",'"
				+ selected.getDescricao().replaceAll("'", "''")
				+ "'"
				+ ",'"
				+ selected.getComentario().replaceAll("'", "''")
				+ "'" + ",'" + user + "',"+txtBuscaDescricao + ")";
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}

	public void update() {
		user = Util.getUsuarioAtivo();
		EntityManager em = getEM();
		String sSQL = "update gestao_atividade set codigo='"
				+ selected.getCodigo() + "'," + "descricao='"
				+ selected.getDescricao() + "'," + "comentarios='"
				+ selected.getComentario() + "'," + "usuario='" + user + "', "
				+ "idclasse=" + txtBuscaDescricao + " where id ="
				+ selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}

	public void delete() {
		EntityManager em = getEM();
		String sSQL = "delete from gestao_atividade" + "WHERE id ="
				+ selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}
}
