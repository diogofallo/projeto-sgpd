package br.com.mfap.sgpd.XML.gestao.projeto.cadastro.custoentidade.action;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.faces.event.PhaseEvent;
import javax.faces.model.SelectItem;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.XML.gestao.cadastro.tipoatividade.model.TipoAtividadeModel;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.classecontabil.action.ClasseContabilBean;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.classecontabil.model.ClasseContabilModel;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.custoentidade.facade.GestaoCustoEntidadeDAO;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.custoentidade.model.CustoEntidadeModel;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.entidade.facade.GestaoEntidadeFacade;
import br.com.mfap.sgpd.XML.gestao.projeto.cadastro.projetobase.action.GestaoProjetoBean;
import br.com.mfap.sgpd.XML.projeto.cadastro.entidade.model.ProjetoEntidade;

public class GestaoCustoEntidadeBean {

	private List<SelectItem> entidadeList;
	private ProjetoEntidade projentSelected;
	private String strEntidade = "0";
	private String strClasse;
	private int idprojeto = 121;
	private Integer i = 1;
	private List<TipoAtividadeModel> resultList;
	private HashMap mapClasses;
	private ClasseContabilModel modelo;
	private List<SelectItem> classeList;
	private List<ProjetoEntidade> projentList;
	private List<ClasseContabilModel> classe;
	private Double valor = 0.00;
	private List<CustoEntidadeModel> custoEntidade;
	private CustoEntidadeModel custoSelected;

	public CustoEntidadeModel getCustoSelected() {
		return custoSelected;
	}

	public void setCustoSelected(CustoEntidadeModel custoSelected) {
		this.custoSelected = custoSelected;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public ProjetoEntidade getProjentSelected() {
		return projentSelected;
	}

	public void setProjentSelected(ProjetoEntidade projentSelected) {
		this.projentSelected = projentSelected;
	}

	public String getStrEntidade() {
		return strEntidade;
	}

	public void setStrEntidade(String strEntidade) {
		this.strEntidade = strEntidade;
	}

	public String getStrClasse() {
		return strClasse;
	}

	public void setStrClasse(String strClasse) {
		this.strClasse = strClasse;
	}

	public List<TipoAtividadeModel> getResultList() {
		return resultList;
	}

	public void setResultList(List<TipoAtividadeModel> resultList) {
		this.resultList = resultList;
	}

	public ClasseContabilModel getModelo() {
		return modelo;
	}

	public void setModelo(ClasseContabilModel modelo) {
		this.modelo = modelo;
	}

	public List<SelectItem> getClasseList() {
		return classeList;
	}

	public void setClasseList(List<SelectItem> classeList) {
		this.classeList = classeList;
	}

	public List<SelectItem> getEntidadeList() {
		return entidadeList;
	}

	public void setEntidadeList(List<SelectItem> entidadeList) {
		this.entidadeList = entidadeList;
	}

	public List<CustoEntidadeModel> getCustoEntidade() {
		return custoEntidade;
	}

	public void setCustoEntidade(List<CustoEntidadeModel> custoEntidade) {
		this.custoEntidade = custoEntidade;
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}

	public void select() {
	}

	public GestaoCustoEntidadeBean() {
		cancela();
	}

	protected void findClasse(int id) {
		modelo = (ClasseContabilModel) mapClasses.get(id);
	}

	protected List<SelectItem> mountClasse() {
		Iterator it = mapClasses.keySet().iterator();
		int id;
		List<SelectItem> l = new ArrayList<SelectItem>();
		while (it.hasNext()) {
			id = (Integer) it.next();

			SelectItem se = new SelectItem(String.valueOf(id),
					((ClasseContabilModel) mapClasses.get(id)).getDescricao()
							.toString());
			l.add(se);
		}
		return l;
	}

	public void montar() {

	}

	public boolean verificaValor() {
		if (valor < 0.0) {
			enove.Util.addMessageInfo("O valor não pode ser negativo");
			return false;
		}
		return true;
	}

	public String insere() {
		findClasse(Integer.parseInt(strClasse));
		if (modelo != null) {
			CustoEntidadeModel cu = new CustoEntidadeModel();
			cu.setNovo(true);
			cu.setId(i);
			if (verificaValor()) {
				cu.setValor(valor);
				cu.setIdClasseContabil(Integer.parseInt(strClasse));
				for (int e = 0; e < projentList.size(); e++) {
					String s = projentList.get(e).getIdentidade();
					if (strEntidade.compareTo(s) == 0) {
						cu.setEnt(projentList.get(e).getRazaosocial());
						break;
					}
				}
				cu.setIdPrjEntidade(strEntidade);
				if (verificaIgual(cu, custoEntidade)) {
					cu.setDes(modelo.getDescricao());
					if (cu.getStatus() != 1) {
						cu.setStatus(3);
					} else {
						cu.setStatus(1);
					}
					custoEntidade.add(cu);
					i++;
				}
			}
		}
		return null;
	}

	public String cancela() {
		valor=0.0;
		GestaoProjetoBean prj = (GestaoProjetoBean) Component
				.getInstance("GestaoProjetoBean");
		if ((prj == null) || (prj.getGestaoAtivo().getId() == 0))
			idprojeto = 0;
		else
			idprojeto = prj.getGestaoAtivo().getId();
		ClasseContabilBean clas = new ClasseContabilBean();
		clas.find();
		if ((clas == null) || (clas.getResultList().size() == 0))
			this.classe = new ArrayList<ClasseContabilModel>();
		else
			this.classe = clas.getResultList();
		GestaoEntidadeFacade facade = new GestaoEntidadeFacade(i);
		GestaoCustoEntidadeDAO facade2 = new GestaoCustoEntidadeDAO(i);
		projentList = facade.projentList(idprojeto);
		entidadeList = montaEntidade();
		mapClasses = facade2.classes(strEntidade);
		custoEntidade = facade2.montaLista(idprojeto);
		classeList = mountClasse();
		return "entidade-custo";
	}

	private List<SelectItem> montaEntidade() {
		List<SelectItem> en = new ArrayList<SelectItem>();
		for (int i = 0; i < projentList.size(); i++) {
			SelectItem item = new SelectItem("", "");
			item.setValue(projentList.get(i).getIdentidade());
			item.setLabel(projentList.get(i).getRazaosocial());
			en.add(item);
		}
		return en;
	}

	public String insertCusto() {

		return "entidade-custo";
	}

	public String exclue() {
		if (custoSelected != null) {
			GestaoCustoEntidadeDAO facade2 = new GestaoCustoEntidadeDAO(i);
			facade2.exclue(custoSelected, custoEntidade);
		}
		return null;
	}

	public String grava() {
		GestaoCustoEntidadeDAO facade = new GestaoCustoEntidadeDAO(i);
		facade.salvar(custoEntidade, idprojeto);
		enove.Util.addMessageInfo("Dados gravados");
		return null;
	}

	public void inicializa(PhaseEvent event) {
		if (event.getPhaseId() == javax.faces.event.PhaseId.RENDER_RESPONSE) {
			if (!event.getFacesContext().getRenderKit()
					.getResponseStateManager().isPostback(
							event.getFacesContext())) {
				cancela();
			}
		}
	}

	public boolean verificaIgual(CustoEntidadeModel modelo,List<CustoEntidadeModel> custoEntidade) {
		/*if(!modelo.isNovo()){
		EntityManager em = getEM();
		Query q = em.createNativeQuery("select count (*) as total "
				+ "from gestao_custo_entidade "
				+ "where upper(identidade) = upper('"
				+ modelo.getIdPrjEntidade() + "') and idclassecontabil = "
				+ modelo.getIdClasseContabil());
		Object o = q.getSingleResult();
		int ob = ((BigDecimal) o).intValue();
		if (ob > 0) {
			enove.Util
					.addMessageInfo("Este custo já foi definido para esta entidade");
			return false;
		}
		return true;
		}*/
		//else {
			for (CustoEntidadeModel item : custoEntidade) {
				if(item!=null){
					if(modelo.getIdPrjEntidade().equals(item.getIdPrjEntidade())&&(modelo.getIdClasseContabil()==item.getIdClasseContabil())){
						enove.Util
						.addMessageInfo("Este custo já foi definido para esta entidade");
						return false;
					}
				}
			}
			return true;
		//}
	}
}
