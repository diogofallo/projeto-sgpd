package br.com.mfap.sgpd.relatorio.fisico.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.relatorio.fisico.model.RelatorioFisicoDados;
import br.com.mfap.sgpd.relatorio.fisico.model.RelatorioFisicoBuscas;

public class RelatorioFisico {
	// Estrutura interna dos dados do relatorio
	private String where = null;
	
	// Parametros
	private int projeto;

	public int getProjeto() {
		return projeto;
	}

	public void setProjeto(int projeto) {
		this.projeto = projeto;
	}


	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public void PreparaDadosFisico() {
		where = "";
		if (projeto > 0) {
			where = where + " and b.id_projeto = " + String.valueOf(projeto) + " ";
		}
	}
	
	public List<RelatorioFisicoDados> getDados(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<RelatorioFisicoDados> l2 = new ArrayList<RelatorioFisicoDados>();
		int etapa = 1;
		String setapa = "";
		String sciclo = "";
		for (int x = 0; x < l.size(); x++) {
			RelatorioFisicoDados f = new RelatorioFisicoDados();
			if (l.get(x)[0] != null) f.setPeriodo((String)l.get(x)[0]); else f.setPeriodo("");
			if (l.get(x)[1] != null) {
				f.setCiclo("Ciclo " + (String)l.get(x)[1]);
				if (!sciclo.equals((String)l.get(x)[1])){
					etapa = 0;
					sciclo = (String)l.get(x)[1];
				}
			} else f.setCiclo("Ciclo");
			if (l.get(x)[2] != null){ 
				if (!setapa.equals((String)l.get(x)[2])){
					etapa++;
					setapa = (String)l.get(x)[2];
				}
				f.setEtapa("Etapa " + String.valueOf(etapa));
			} else f.setEtapa("Etapa");
			if (l.get(x)[3] != null) f.setPrevisto(((BigDecimal)l.get(x)[3]).doubleValue()); else f.setPrevisto(0);
			if (l.get(x)[4] != null) f.setRealizado(((BigDecimal)l.get(x)[4]).doubleValue()); else f.setRealizado(0);
			if (l.get(x)[5] != null) f.setNome((String)l.get(x)[5]); else f.setNome("");
			if (l.get(x)[6] != null) f.setProduto((String)l.get(x)[6]); else f.setProduto("");
			if (l.get(x)[7] != null) f.setComplemento((String)l.get(x)[7]); else f.setComplemento("");
			l2.add(f);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public List<RelatorioFisicoDados> Relatorio() {
		RelatorioFisicoBuscas rfb = new RelatorioFisicoBuscas();
		rfb.setFisico(where);
		List<RelatorioFisicoDados> dados;
		try {
            dados = getDados(rfb.getFisico());
			return dados;
		} catch (Exception e) {
			dados = null;
		}
		return dados;
	}

}
