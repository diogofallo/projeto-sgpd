package br.com.mfap.sgpd.XML.cadastro.subtema.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.faces.model.SelectItem;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;
import enove.Util;
import br.com.mfap.sgpd.XML.cadastro.subtema.model.SubtemaModel;
import br.com.mfap.sgpd.XML.cadastro.tema.model.TemaModel;

public class PdSubtemaDAO {
	private SubtemaModel selected;
	private String txtCodigo;
	private String txtDescricao;
	private String txtBuscaCodigo;
	private int txtBuscaDescricao;
	private String txtComentarios;
	private String user;

	public SubtemaModel getSelected() {
		return selected;
	}

	public void setSelected(SubtemaModel selected) {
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

	public PdSubtemaDAO(SubtemaModel modelo) {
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
		String s = "select a.id, a.codigo,a.descricao"
					+" from prj_tema_pesquisa a where a.xml=1";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		HashMap l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			TemaModel le = new TemaModel();
			if (l.get(x)[1] != null) {
				le.setCodigo(l.get(x)[1].toString());
			} else
				le.setCodigo(null);
			if (l.get(x)[0] != null) {
				le.setId(((BigDecimal) l.get(x)[0]).intValue());
			} else
				le.setId(0);
			if (l.get(x)[2] != null) {
				le.setDescricao(l.get(x)[2].toString());
			} else
				le.setDescricao(null);
			l2.put(le.getId(), le);			  
		}
		l.clear();
		l = null;
		Iterator it = l2.keySet().iterator();
		List<SelectItem> l4 = new ArrayList<SelectItem>();
		int id;
		while (it.hasNext()){
			id =(Integer) it.next();
			SelectItem se = new SelectItem("","");
			se.setValue(id);
			se.setLabel(((TemaModel) l2.get(id)).getCodigo()+" - "+((TemaModel) l2.get(id)).getDescricao());
			l4.add(se);
		}
		return l4;
	}

	public List<SubtemaModel> listar() {
		List<SubtemaModel> lstTemaModel = new ArrayList<SubtemaModel>();
		try {
			EntityManager em = getEM();
			String SQL = "select a.id, a.codigo,a.descricao,a.usuario,a.comentarios,a.idtema "
					+ "from pd_tema_subtema_projeto a where 1=1";
			if(txtBuscaDescricao>-1){
				SQL+=" and a.idtema="+txtBuscaDescricao;
			}
			Query q = em.createNativeQuery(SQL);
			List<Object[]> l = q.getResultList();
			try {
				for (int x = 0; x < l.size(); x++) {
					SubtemaModel seg = new SubtemaModel();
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
						seg.setFkTema(((BigDecimal) l.get(x)[5]).intValue());
					} else
						seg.setFkTema(0);
					lstTemaModel.add(seg);
				}
			} catch (Exception e) {
				System.out.println(e.toString());
				return new ArrayList<SubtemaModel>();
			} finally {
				l.clear();
				l = null;
			}
		} catch (Exception e) {
			System.out.println(e.toString());
			return new ArrayList<SubtemaModel>();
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
		String sSQL = "insert into pd_tema_subtema_projeto (codigo, descricao, comentarios, usuario, idtema) "
				+ "values ('"
				+ selected.getCodigo().replaceAll("'", "''").toUpperCase()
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
		String sSQL = "update pd_tema_subtema_projeto set codigo='"
				+ selected.getCodigo().toUpperCase() + "'," + "descricao='"
				+ selected.getDescricao() + "'," + "comentarios='"
				+ selected.getComentario() + "'," + "usuario='" + user + "', "
				+ "idtema=" + txtBuscaDescricao + " where id ="
				+ selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}

	public void delete() {
		EntityManager em = getEM();
		String sSQL = "delete from pd_tema_subtema_projeto" + " WHERE id ="
				+ selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}
}
