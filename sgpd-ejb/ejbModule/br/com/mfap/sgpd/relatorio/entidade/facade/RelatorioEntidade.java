package br.com.mfap.sgpd.relatorio.entidade.facade;


import java.util.List;
import java.util.ArrayList;
import java.math.BigDecimal;

import javax.persistence.Query;
import org.jboss.seam.Component;
import javax.persistence.EntityManager;

import br.com.mfap.sgpd.relatorio.entidade.model.RelatorioEntidadeDados;
import br.com.mfap.sgpd.relatorio.entidade.model.RelatorioEntidadeBuscas;


public class RelatorioEntidade {
	
	// Parametros
	private int grupo;
	private int projeto;
	private String entidade;
	
	// Estrutura interna dos dados do relatorio
	private String where = null;
	private RelatorioEntidadeBuscas reb;
	private List<RelatorioEntidadeDados> dados;
	
	public int getGrupo() {
		return grupo;
	}

	public void setGrupo(int grupo) {
		this.grupo = grupo;
	}
	
	public int getProjeto() {
		return projeto;
	}

	public void setProjeto(int projeto) {
		this.projeto = projeto;
	}
	
	public String getEntidade() {
		return entidade;
	}

	public void setEntidade(String entidade) {
		this.entidade = entidade;
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	// Construtor da Classe
	public RelatorioEntidade() {
		reb = new RelatorioEntidadeBuscas();
		dados = new ArrayList<RelatorioEntidadeDados>();
		grupo = 0;
		projeto = 121;
		entidade = "";
	}
	
	public void PreparaDados_Entidade() {
		where = "";
		if (grupo > 0) {
			where = " and a.id in (                            "
					+ "       select a.id                           "
					+ "       from   prj_projeto a,                 "
					+ "              projeto b,                     "
					+ "              projeto_prj_projeto c          "
					+ "       where  a.id = c.id_prj_projeto and    "
					+ "              b.id = c.id_projeto and        "
					+ "              b.id = " + String.valueOf(grupo)
					+ "     )                                       ";
		
		}
		if (projeto > 0) {
			where = where + " and a.id = " + String.valueOf(projeto);
		}
		
		if ((entidade.length() > 0) && (!entidade.equals("(0)"))) {
			where = where + " and g.id = '" + entidade + "'";
//			where = " and a.id in (                               "
//					+ "       select a.id                              "
//					+ "       from   prj_projeto a,                    "/
//					+ "              prj_projeto_entidade c            "
//					+ "       where  a.id = c.id_projeto and           "
//					+ "              c.id_Entidade = '" + entidade + "'"
//					+ "     )                                          ";
		}
	}
	

	public List<RelatorioEntidadeDados> getEntidade(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<RelatorioEntidadeDados> l2 = new ArrayList<RelatorioEntidadeDados>();
		for (int x = 0; x < l.size(); x++) {
			RelatorioEntidadeDados re = new RelatorioEntidadeDados();
			
			if (l.get(x)[1] != null) re.setProjeto((String)l.get(x)[1]); else re.setProjeto("");			
			if (l.get(x)[2] != null) re.setEntidade((String)l.get(x)[2]); else re.setEntidade("");
			if (l.get(x)[3] != null) re.setNome_entidade((String)l.get(x)[3]); else re.setNome_entidade("");
			if (l.get(x)[4] != null) re.setCnpj((String)l.get(x)[4]); else re.setCnpj("");
			if (l.get(x)[5] != null) re.setCoordenador((String)l.get(x)[5]); else re.setCoordenador("");
			if (l.get(x)[6] != null) re.setDuracao(((BigDecimal)l.get(x)[6]).intValue()); else re.setDuracao(0);
			if (l.get(x)[7] != null) re.setData((String)l.get(x)[7]); else re.setData("Sem Previsão");
			if (l.get(x)[8] != null) re.setTotal_prev(((BigDecimal)l.get(x)[8]).doubleValue()); else re.setTotal_prev(0);
			if (l.get(x)[9] != null) re.setSigla_entid((String)l.get(x)[9]); else re.setSigla_entid("");
			
			l2.add(re);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public boolean Relatorio_Geral() {
		reb.setFind_entidades(where);
		try {
		    dados = getEntidade(reb.getFind_entidades());
			return true;
		}catch(Exception e){
			dados = null;
			return false;
		}		
	}
	
	public List<RelatorioEntidadeDados> getDados() {
		return dados;
	}
}
