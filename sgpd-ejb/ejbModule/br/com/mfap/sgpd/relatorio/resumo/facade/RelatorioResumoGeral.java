package br.com.mfap.sgpd.relatorio.resumo.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.relatorio.ciclos_pd.model.MemoriasBuscas;
import br.com.mfap.sgpd.relatorio.ciclos_pd.model.MemoriasDados;
import br.com.mfap.sgpd.relatorio.resumo.model.RelatorioResumoBuscas;
import br.com.mfap.sgpd.relatorio.resumo.model.RelatorioResumoDados;
import br.com.mfap.sgpd.relatorio.resumo.model.RelatorioResumoEntidadeDados;

public class RelatorioResumoGeral {
	// Estrutura interna dos dados do relatorio
	private String where = null;
	
	// Parametros
	private int projeto;
	private List<MemoriasDados> dadosmem;
	private List<RelatorioResumoEntidadeDados> dadosent;
	private List<RelatorioResumoDados> dados;
	
	
	public int getProjeto() {
		return projeto;
	}

	public void setProjeto(int projeto) {
		this.projeto = projeto;
	}


	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public void PreparaDados() {
		where = "";
		if (projeto > 0) {
			where = where + " and a.id_projeto = " + String.valueOf(projeto) + " ";
		}
	}
	
	public List<MemoriasDados> getMemorias(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<MemoriasDados> l2 = new ArrayList<MemoriasDados>();
		for (int x = 0; x < l.size(); x++) {
			MemoriasDados f = new MemoriasDados();
			//Geral
			if (l.get(x)[0] != null) f.setTipomemoria("Memórias " + (String)l.get(x)[0]); else f.setTipomemoria("Memória");
			if (l.get(x)[1] != null) f.setMemoria((String)l.get(x)[1]); else f.setMemoria(null);
			if (l.get(x)[2] != null) f.setTitulo((String)l.get(x)[2]); else f.setTitulo(null);
			if (l.get(x)[3] != null) f.setData((Date)l.get(x)[3]); else f.setData(null);
			if (l.get(x)[4] != null) f.setArquivo((String)l.get(x)[4]); else f.setArquivo(null);
			l2.add(f);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public List<RelatorioResumoDados> getResDados(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<RelatorioResumoDados> l2 = new ArrayList<RelatorioResumoDados>();
		for (int x = 0; x < l.size(); x++) {
			RelatorioResumoDados f = new RelatorioResumoDados();
			//Geral
			if (l.get(x)[0] != null) f.setNome((String)l.get(x)[0]); else f.setNome(null);
			if (l.get(x)[1] != null) f.setNome_fantasia((String)l.get(x)[1]); else f.setNome_fantasia(null);
			if (l.get(x)[2] != null) f.setCordenador((String)l.get(x)[2]); else f.setCordenador(null);
			if (l.get(x)[3] != null) f.setGerente((String)l.get(x)[3]); else f.setGerente(null);
			if (l.get(x)[4] != null) f.setDuracao(((BigDecimal)l.get(x)[4]).intValue()); else f.setDuracao(0);
			l2.add(f);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public List<RelatorioResumoEntidadeDados> getResEnt(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<RelatorioResumoEntidadeDados> l2 = new ArrayList<RelatorioResumoEntidadeDados>();
		for (int x = 0; x < l.size(); x++) {
			RelatorioResumoEntidadeDados f = new RelatorioResumoEntidadeDados();
			//Geral
			if (l.get(x)[0] != null) f.setEntidadetipo((String)l.get(x)[0]); else f.setEntidadetipo(null);
			if (l.get(x)[1] != null) f.setEntidade((String)l.get(x)[1]); else f.setEntidade(null);
			if (l.get(x)[2] != null) f.setPrevisto(((BigDecimal)l.get(x)[2]).doubleValue()); else f.setPrevisto(0);
			l2.add(f);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	
	public boolean Relatorio() {
		MemoriasBuscas rfb = new MemoriasBuscas();
		rfb.setMemoriasproj(where);
		RelatorioResumoBuscas rrb = new RelatorioResumoBuscas();
		rrb.setDadosgeral(where);
		rrb.setDadosproj(where);
		try {
			dados = getResDados(rrb.getDadosproj());
			dadosent = getResEnt(rrb.getDadosgeral());
			dadosmem = getMemorias(rfb.getMemoriasproj());
			return true;
		}catch(Exception e){
			dados = null;
			dadosent = null;
			dadosmem = null;
			return false;
		}		
	}
	
	public List<RelatorioResumoDados> getDados() {
		return dados;
	}
	
	public List<MemoriasDados> getDadosMem() {
		return dadosmem;
	}
	
	public List<RelatorioResumoEntidadeDados> getDadosEnt() {
		return dadosent;
	}

}
