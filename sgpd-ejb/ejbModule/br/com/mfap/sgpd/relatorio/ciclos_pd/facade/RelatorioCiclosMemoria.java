package br.com.mfap.sgpd.relatorio.ciclos_pd.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.jboss.seam.Component;

import br.com.mfap.sgpd.relatorio.ciclos_pd.model.MemoriasBuscas;
import br.com.mfap.sgpd.relatorio.ciclos_pd.model.MemoriasDados;

public class RelatorioCiclosMemoria {
	// Estrutura interna dos dados do relatorio
	private String where = null;
	
	// Parametros
	private int ciclo;
	private List<MemoriasDados> dados;
	
	
	public int getCiclo() {
		return ciclo;
	}

	public void setCiclo(int ciclo) {
		this.ciclo = ciclo;
	}


	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public void PreparaDadosFisico() {
		where = "";
		if (ciclo > 0) {
			where = where + " and a.id_ciclo = " + String.valueOf(ciclo) + " ";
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
	
	
	public boolean Relatorio() {
		MemoriasBuscas rfb = new MemoriasBuscas(where);
		//List<RelatorioCiclosDados> dados;
		try {
			dados = getMemorias(rfb.getMemorias());
			return true;
		}catch(Exception e){
			dados = null;
			return false;
		}		
	}
	
	public List<MemoriasDados> getDados() {
		return dados;
	}
}
