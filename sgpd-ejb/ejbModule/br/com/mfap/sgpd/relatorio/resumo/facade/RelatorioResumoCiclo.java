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

public class RelatorioResumoCiclo {
	// Estrutura interna dos dados do relatorio
	private String where = null;
	
	// Parametros
	private int projeto;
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
			if (l.get(x)[3] != null) f.setCiclo((String)l.get(x)[3]); else f.setCiclo(null);
			if (l.get(x)[4] != null) f.setOdi((String)l.get(x)[4]); else f.setOdi(null);
			if (l.get(x)[5] != null) f.setOds((String)l.get(x)[5]); else f.setOds(null);
			if (l.get(x)[6] != null) f.setCci((String)l.get(x)[6]); else f.setCci(null);
			if (l.get(x)[7] != null) f.setCcd((String)l.get(x)[7]); else f.setCcd(null);
			if (l.get(x)[8] != null) f.setIniprevisto((Date)l.get(x)[8]); else f.setIniprevisto(null);
			if (l.get(x)[9] != null) f.setInireal((Date)l.get(x)[9]); else f.setInireal(null);
			if (l.get(x)[10] != null) f.setFimprevisto((Date)l.get(x)[10]); else f.setFimprevisto(null);
			if (l.get(x)[11] != null) f.setFimreal((Date)l.get(x)[11]); else f.setFimreal(null);
			if (l.get(x)[12] != null) f.setNcontrato((String)l.get(x)[12]); else f.setNcontrato(null);
			if (l.get(x)[13] != null) f.setNprojeto((String)l.get(x)[13]); else f.setNprojeto(null);
			l2.add(f);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	
	public boolean Relatorio() {
		RelatorioResumoBuscas rrb = new RelatorioResumoBuscas();
		rrb.setDadosciclo(where);
		rrb.setDadosproj(where);
		try {
			dados = getResDados(rrb.getDadosproj());
			dadosent = getResEnt(rrb.getDadosciclo());
			return true;
		}catch(Exception e){
			dados = null;
			dadosent = null;
			return false;
		}		
	}
	
	public List<RelatorioResumoDados> getDados() {
		return dados;
	}
	
	public List<RelatorioResumoEntidadeDados> getDadosEnt() {
		return dadosent;
	}

}
