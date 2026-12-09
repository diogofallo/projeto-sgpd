package br.com.mfap.sgpd.XML.gestao.cadastro.atividades.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.faces.model.SelectItem;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.gestao.cadastro.atividades.model.EntidadeAtividadeModel;
import br.com.mfap.sgpd.XML.gestao.cadastro.tipoatividade.model.TipoAtividadeModel;
import enove.Util;

public class GestaoEntidadeAtividadeDAO {
	private EntidadeAtividadeModel selected;

	private String user;
	private int idProjeto;
	private double valor;
	private String txtCodigo;
	private String txtDescricao;
	private String txtBuscaCodigo;
	private String txtBuscaDescricao;
	private String txtComentarios;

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

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public int getIdProjeto() {
		return idProjeto;
	}

	public void setIdProjeto(int idProjeto) {
		this.idProjeto = idProjeto;
	}

	public EntidadeAtividadeModel getSelected() {
		return selected;
	}

	public void setSelected(EntidadeAtividadeModel selected) {
		this.selected = selected;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public GestaoEntidadeAtividadeDAO(EntidadeAtividadeModel modelo) {
		this.selected = modelo;
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public List<SelectItem> atividadeList() {
		EntityManager em = getEM();
		String s = "select a.id, a.codigo,a.descricao"
				+ " from gestao_atividade a";
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		HashMap l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			TipoAtividadeModel le = new TipoAtividadeModel();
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
		while (it.hasNext()) {
			id = (Integer) it.next();
			SelectItem se = new SelectItem("", "");
			se.setValue(String.valueOf(id));
			se.setLabel(((TipoAtividadeModel) l2.get(id)).getCodigo() + " - "
					+ ((TipoAtividadeModel) l2.get(id)).getDescricao());
			l4.add(se);
		}
		return l4;
	}

	public List<EntidadeAtividadeModel> listar(int idProjeto) {
		List<EntidadeAtividadeModel> lstTemaModel = new ArrayList<EntidadeAtividadeModel>();
		try {
			EntityManager em = getEM();
			String SQL = "select a.id,a.custo,a.descricao,a.id_gestao_atividade, b.codigo "
					+ " from gestao_projeto_atividades a, gestao_atividade b"
					+ " where b.id= a.id_gestao_atividade"
					+ " and a.id_gestao_projeto="
					+ idProjeto
					+ " order by a.id_gestao_atividade";
			Query q = em.createNativeQuery(SQL);
			List<Object[]> l = q.getResultList();
			try {
				for (int x = 0; x < l.size(); x++) {
					EntidadeAtividadeModel seg = new EntidadeAtividadeModel();
					if (l.get(x)[1] != null) {
						seg.setValor(((BigDecimal) l.get(x)[1]).doubleValue());
					} else
						seg.setValor(0.0);
					if (l.get(x)[2] != null) {
						seg.setDescricao(l.get(x)[2].toString());
					} else
						seg.setDescricao(null);
					if (l.get(x)[0] != null) {
						seg.setId(((BigDecimal) l.get(x)[0]).intValue());
					} else
						seg.setId(0);
					if (l.get(x)[3] != null) {
						seg.setTipoAtividade(((BigDecimal) l.get(x)[3])
								.intValue());
					} else
						seg.setTipoAtividade(0);
					if (l.get(x)[4] != null) {
						seg.setDescricaoAtividade(l.get(x)[4].toString());
					} else
						seg.setDescricaoAtividade("");
					seg.setIdProjeto(idProjeto);
					lstTemaModel.add(seg);
				}
			} catch (Exception e) {
				System.out.println(e.toString());
				return new ArrayList<EntidadeAtividadeModel>();
			} finally {
				l.clear();
				l = null;
			}
		} catch (Exception e) {
			System.out.println(e.toString());
			return new ArrayList<EntidadeAtividadeModel>();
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

	public void insert(int idProjeto) {
		if (verificaIgual()) {
			EntityManager em = getEM();
			String sSQL = "insert into gestao_projeto_atividades "
					+ "(id_gestao_projeto, descricao, custo, id_gestao_atividade) "
					+ "values (" + idProjeto + ",'" + selected.getDescricao()
					+ "'," + selected.getValor() + ","
					+ selected.getTipoAtividade() + ")";
			Query q = em.createNativeQuery(sSQL);
			q.executeUpdate();
		}
	}

	private Boolean verificaDescricao() {
		if (selected.getDescricao().length() < 0) {
			enove.Util.addMessageInfo("Preecha o campo descrição");
			return false;
		}
		return true;
	}

	public void update() {
		user = Util.getUsuarioAtivo();
		EntityManager em = getEM();
		String sSQL = "update gestao_projeto_atividades set id_gestao_projeto="
				+ selected.getIdProjeto() + "," + "descricao='"
				+ selected.getDescricao() + "'," + "custo="
				+ selected.getValor() + "," + "id_gestao_atividade="
				+ selected.getTipoAtividade() + " where id ="
				+ selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}

	public void delete() {
		EntityManager em = getEM();
		String sSQL = "delete from gestao_projeto_atividades" + " WHERE id ="
				+ selected.getId();
		Query q = em.createNativeQuery(sSQL);
		q.executeUpdate();
	}

	private boolean verificaIgual() {
		EntityManager em = getEM();
		Query q = em.createNativeQuery("select count (*) as total "
				+ "from gestao_projeto_atividades "
				+ "where id_gestao_atividade =" + selected.getTipoAtividade()
				+ " and id_gestao_projeto=" + idProjeto);
		Object o = q.getSingleResult();
		int ob = ((BigDecimal) o).intValue();
		if (ob > 0) {
			enove.Util
					.addMessageInfo("Este custo já foi definido para este projeto.");
			return false;
		}
		return true;
	}
}
