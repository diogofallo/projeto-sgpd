package br.com.mfap.sgpd.relatorio.td_pub.facade;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import org.jboss.seam.Component;

import com.sun.tools.xjc.reader.xmlschema.bindinfo.BIConversion.Static;

import br.com.mfap.sgpd.relatorio.td_pub.model.RelatorioTitularizacaoDados;
import br.com.mfap.sgpd.relatorio.td_pub.model.RelatorioCapacitacaoDados;
import br.com.mfap.sgpd.relatorio.td_pub.model.RelatorioPublicacaoDados;
import br.com.mfap.sgpd.relatorio.td_pub.model.RelatorioTdPubBuscas;

import java.math.BigDecimal;

public class RelatorioTdPub {

	// Parametros
	private int grupo;
	private int projeto;
	private int mes_inicial;
	private int ano_inicial;
	private int mes_final;
	private int ano_final;
	private boolean titularizacao;
	private boolean capacitacao;
	private boolean publicacao;
	
	private Calendar data_inicial;
	private Calendar data_final;

	
	// Estrutura interna dos dados do relatorio
	private String where = null;
	private RelatorioTdPubBuscas reb;
	
	private List<RelatorioTitularizacaoDados> dados0;
	private List<RelatorioCapacitacaoDados> dados1;
	private List<RelatorioPublicacaoDados> dados2;
	
	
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
	
	public int getMes_inicial() {
		return mes_inicial;
	}

	public void setMes_inicial(int mes_inicial) {
		this.mes_inicial = mes_inicial;
	}

	public int getAno_inicial() {
		return ano_inicial;
	}

	public void setAno_inicial(int ano_inicial) {
		this.ano_inicial = ano_inicial;
	}

	public int getMes_final() {
		return mes_final;
	}

	public void setMes_final(int mes_final) {
		this.mes_final = mes_final;
	}

	public int getAno_final() {
		return ano_final;
	}

	public void setAno_final(int ano_final) {
		this.ano_final = ano_final;
	}
	
	public Calendar getData_inicial() {
		return data_inicial;
	}

	public void setData_inicial(Calendar data_inicial) {
		this.data_inicial = data_inicial;
	}

	public Calendar getData_final() {
		return data_final;
	}

	public void setData_final(Calendar data_final) {
		this.data_final = data_final;
	}

	
	public boolean getTitularizacao() {
		return titularizacao;
	}

	public void setTitularizacao(boolean titularizacao) {
		this.titularizacao = titularizacao;
	}

	public boolean getCapacitacao() {
		return capacitacao;
	}

	public void setCapacitacao(boolean capacitacao) {
		this.capacitacao = capacitacao;
	}

	public boolean getPublicacao() {
		return publicacao;
	}

	public void setPublicacao(boolean publicacao) {
		this.publicacao = publicacao;
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	// Construtor da Classe
	public RelatorioTdPub() {
		reb = new RelatorioTdPubBuscas();

		dados0 = new ArrayList<RelatorioTitularizacaoDados>();
		dados1 = new ArrayList<RelatorioCapacitacaoDados>();
		dados2 = new ArrayList<RelatorioPublicacaoDados>();
		
		
		grupo = 0;
		projeto = 121;
		mes_inicial = 0;
		ano_inicial = 0;
		mes_final = 0;
		ano_final = 0;
		titularizacao = false;
		capacitacao = false;
		publicacao = false;
		
	}
	
	public void PreparaDados_TdPub() {
		String tipo_data = "";
		where = "";
		if (projeto > 0) {
			if(titularizacao){
				where = where + " and e.id_projeto = " + String.valueOf(projeto);	
			}else {
				where = where + " and d.id_projeto = " + String.valueOf(projeto);
			}
		}
		
		if ((mes_inicial > 0) && (ano_inicial > 0)) {
			
			if(titularizacao){
				where = where + " and a.data_conclusao >= to_date('"
					+ String.valueOf(data_inicial.get(Calendar.DAY_OF_MONTH))
					+ "/" + String.valueOf(mes_inicial) + "/"
					+ String.valueOf(ano_inicial) + "', 'DD/MM/YYYY')";
			}else if(capacitacao || publicacao){
				where = where + " and add_months(c.data_inicio, a.mes - 1) >= to_date('"
					+ String.valueOf(data_inicial.get(Calendar.DAY_OF_MONTH))
					+ "/" + String.valueOf(mes_inicial) + "/"
					+ String.valueOf(ano_inicial) + "', 'DD/MM/YYYY')";
			}
		}
		if ((mes_final > 0) && (ano_final > 0)) {
			
			if(titularizacao){
				where = where + " and a.data_conclusao <= to_date('"
					+ String.valueOf(data_final.get(Calendar.DAY_OF_MONTH))
					+ "/" + String.valueOf(mes_final) + "/"
					+ String.valueOf(ano_final) + "', 'DD/MM/YYYY')";
			}else if(capacitacao || publicacao) {
				where = where + " and add_months(c.data_inicio, a.mes - 1) <= to_date('"
					+ String.valueOf(data_final.get(Calendar.DAY_OF_MONTH))
					+ "/" + String.valueOf(mes_final) + "/"
					+ String.valueOf(ano_final) + "', 'DD/MM/YYYY')";
			}
		}
	}

	public List<RelatorioTitularizacaoDados> getTitularizacao(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<RelatorioTitularizacaoDados> l2 = new ArrayList<RelatorioTitularizacaoDados>();
		for (int x = 0; x < l.size(); x++) {
			RelatorioTitularizacaoDados re = new RelatorioTitularizacaoDados();
			
			if (l.get(x)[0] != null) re.setNome((String)l.get(x)[0]); else re.setNome("");
			if (l.get(x)[1] != null) re.setTitulo((String)l.get(x)[1]); else re.setTitulo("");
			if (l.get(x)[2] != null) re.setAno((String)l.get(x)[2]); else re.setAno("");
			if (l.get(x)[3] != null) re.setUniversidade((String)l.get(x)[3]); else re.setUniversidade("");			
			
			l2.add(re);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public List<RelatorioCapacitacaoDados> getCapacitacao(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<RelatorioCapacitacaoDados> l2 = new ArrayList<RelatorioCapacitacaoDados>();
		for (int x = 0; x < l.size(); x++) {
			RelatorioCapacitacaoDados re = new RelatorioCapacitacaoDados();
			
			if (l.get(x)[0] != null) re.setDescricao((String)l.get(x)[0]); else re.setDescricao("");
			if (l.get(x)[1] != null) re.setQtd_colab(((BigDecimal)l.get(x)[1]).doubleValue()); else re.setQtd_colab(0);
			if (l.get(x)[2] != null) re.setQtd_hshomens(((BigDecimal)l.get(x)[2]).doubleValue()); else re.setQtd_hshomens(0);
			
			l2.add(re);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public List<RelatorioPublicacaoDados> getPublicacao(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<RelatorioPublicacaoDados> l2 = new ArrayList<RelatorioPublicacaoDados>();
		for (int x = 0; x < l.size(); x++) {
			RelatorioPublicacaoDados re = new RelatorioPublicacaoDados();
			
			if (l.get(x)[0] != null) re.setPeriodo((String)l.get(x)[0]); else re.setPeriodo("");
			if (l.get(x)[1] != null) re.setTipo((String)l.get(x)[1]); else re.setTipo("");
			if (l.get(x)[2] != null) re.setEvento((String)l.get(x)[2]); else re.setEvento("");
			if (l.get(x)[3] != null) re.setLocal((String)l.get(x)[3]); else re.setLocal("");
			if (l.get(x)[4] != null) re.setArtigo((String)l.get(x)[4]); else re.setArtigo("");
			
			l2.add(re);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public boolean Relatorio_TdPub() {
		try {
		    if(titularizacao){
		    	this.PreparaDados_TdPub();
		    	reb.setFind_titularizacao(where);
		    	dados0 = getTitularizacao(reb.getFind_titularizacao());
		    	titularizacao = false;
		    }
		    if(capacitacao){
		    	this.PreparaDados_TdPub();
		    	reb.setFind_capacitacao(where);
		    	dados1 = getCapacitacao(reb.getFind_capacitacao());
		    	capacitacao = false;
		    }
		    if(publicacao){
		    	this.PreparaDados_TdPub();
		    	reb.setFind_publicacao(where);
		    	dados2 = getPublicacao(reb.getFind_publicacao());
		    	publicacao = false;
		    }
			return true;
		}catch(Exception e){
			
			return false;
		}		
	}
	
    public List<RelatorioTitularizacaoDados> getDados0() {
		return dados0;
	}
    
    public List<RelatorioCapacitacaoDados> getDados1() {
		return dados1;
	}
    
    public List<RelatorioPublicacaoDados> getDados2() {
		return dados2;
	}    
}
