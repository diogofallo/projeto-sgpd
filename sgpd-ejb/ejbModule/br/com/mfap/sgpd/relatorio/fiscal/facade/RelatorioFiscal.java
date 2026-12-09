package br.com.mfap.sgpd.relatorio.fiscal.facade;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.relatorio.fiscal.model.RelatorioFiscalBuscas;
import br.com.mfap.sgpd.relatorio.fiscal.model.RelatorioFiscalDados;
import br.com.mfap.sgpd.relatorio.financeiro.model.RelatorioCiclo;
import java.math.BigDecimal;

public class RelatorioFiscal {

	public void PreparaDados_Fiscal() {
		where = "";
		if (grupo > 0) {
			where = where + " and projeto in (                            "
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
			where = where + " and projeto = " + String.valueOf(projeto);
		}
		if (ciclo > 0) {
			where = where + " and ciclo = " + String.valueOf(ciclo);
		}
		if (rubrica > 0) {
			where = where + " and id_rubrica_menor = " + String.valueOf(rubrica);
		}
		if ((mes_inicial > 0) && (ano_inicial > 0)) {
			where = where + " and data >= to_date('"
					+ String.valueOf(data_inicial.get(Calendar.DAY_OF_MONTH))
					+ "/" + String.valueOf(mes_inicial) + "/"
					+ String.valueOf(ano_inicial) + "', 'DD/MM/YYYY')";
		}
		if ((mes_final > 0) && (ano_final > 0)) {
			where = where + " and data <= to_date('"
					+ String.valueOf(data_final.get(Calendar.DAY_OF_MONTH))
					+ "/" + String.valueOf(mes_final) + "/"
					+ String.valueOf(ano_final) + "', 'DD/MM/YYYY')";
		}

	}

	// Estrutura interna dos dados do relatorio
	private HashMap real;
	private HashMap prev;
	private HashMap aprov;
	private HashMap ret_ciclos;
	private String where = null;
	private RelatorioFiscalBuscas rfb;
	private List<RelatorioFiscalDados> dados;

	// Construtor da Classe
	public RelatorioFiscal() {
		rfb = new RelatorioFiscalBuscas();
		dados = new ArrayList<RelatorioFiscalDados>();
		grupo = 0;
		projeto = 0;
		ciclo = 0;
		rubrica = 0;
		mes_inicial = 0;
		ano_inicial = 0;
		mes_final = 0;
		ano_final = 0;
	}

	// Parametros
	private int grupo;

	public int getGrupo() {
		return grupo;
	}

	public void setGrupo(int grupo) {
		this.grupo = grupo;
	}

	private int projeto;

	public int getProjeto() {
		return projeto;
	}

	public void setProjeto(int projeto) {
		this.projeto = projeto;
	}

	private int ciclo;

	public int getCiclo() {
		return ciclo;
	}

	public void setCiclo(int ciclo) {
		this.ciclo = ciclo;
	}

	private int rubrica;

	public int getRubrica() {
		return rubrica;
	}

	public void setRubrica(int rubrica) {
		this.rubrica = rubrica;
	}

	private int mes_inicial;

	public int getMes_inicial() {
		return mes_inicial;
	}

	public void setMes_inicial(int mes_inicial) {
		this.mes_inicial = mes_inicial;
	}

	private int ano_inicial;

	public int getAno_inicial() {
		return ano_inicial;
	}

	public void setAno_inicial(int ano_inicial) {
		this.ano_inicial = ano_inicial;
	}

	private int mes_final;

	public int getMes_final() {
		return mes_final;
	}

	public void setMes_final(int mes_final) {
		this.mes_final = mes_final;
	}

	private int ano_final;

	public int getAno_final() {
		return ano_final;
	}

	public void setAno_final(int ano_final) {
		this.ano_final = ano_final;
	}

	private Calendar data_inicial;

	public Calendar getData_inicial() {
		return data_inicial;
	}

	public void setData_inicial(Calendar data_inicial) {
		this.data_inicial = data_inicial;
	}

	private Calendar data_final;

	public Calendar getData_final() {
		return data_final;
	}

	public void setData_final(Calendar data_final) {
		this.data_final = data_final;
	}

	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public HashMap getDados(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		HashMap l2 = new HashMap();
		for (int x = 0; x < l.size(); x++) {
			l2.put((String)l.get(x)[0], ((BigDecimal)l.get(x)[1]).doubleValue());
			
		}
		l.clear();
		l = null;
		return l2;
	}
	
	
	public List<RelatorioCiclo> getCiclos(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<RelatorioCiclo> l2 = new ArrayList<RelatorioCiclo>();
		for (int x = 0; x < l.size(); x++) {
			RelatorioCiclo rc = new RelatorioCiclo();
			if (l.get(x)[0] != null) rc.setCiclo((String)l.get(x)[0]); else rc.setCiclo("");
			if (l.get(x)[1] != null) rc.setDataInicio((Date)l.get(x)[1]); else rc.setDataInicio(null);
			l2.add(rc);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public boolean Relatorio_Mensal() {
		rfb.setPrevisao_mensal(where);
		rfb.setReal_mensal(where);
		rfb.setAprov_mensal(where);
		try {
			//Previsto
			prev = new HashMap();
			prev = getDados(rfb.getPrevisao_mensal());
			
			//Realizado
			real = new HashMap();
			real = getDados(rfb.getReal_mensal());
			
			//Aprovado
			aprov = new HashMap();
			aprov = getDados(rfb.getAprov_mensal());
			
			this.calcula_mensal();
			return true;
		} catch (Exception e) {
			dados = null;
			return false;
		}
	}

	public void calcula_mensal() {
		int mes = mes_inicial;
		int ano = ano_inicial;
		String sMes;
		String sPeriodo;
		
		Calendar data = Calendar.getInstance();
		
		while ((ano < ano_final) || ((ano == ano_final) && (mes <= mes_final))) {
			
			RelatorioFiscalDados linha = new RelatorioFiscalDados();
			sPeriodo = String.valueOf(mes) + "/" + String.valueOf(ano);	

			
			if (prev.containsKey(sPeriodo)) {
				linha.setTotal_prev(((Double) prev.get(sPeriodo)).doubleValue());
			} else { 
				linha.setTotal_prev(0);
			}
			
			if (real.containsKey(sPeriodo)) {
				linha.setTotal_real(((Double) real.get(sPeriodo)).doubleValue());
			} else {
				linha.setTotal_real(0);
			}
			
			if (aprov.containsKey(sPeriodo)) {
				linha.setTotal_aprov(((Double) aprov.get(sPeriodo)).doubleValue());
			} else {
				linha.setTotal_aprov(0);
			}
			data.set(ano, mes, 1);
			linha.setData(data.getTime());
			linha.setPeriodo(sPeriodo);
			dados.add(linha);
			if (mes == 12) {
				mes = 1;
				ano++;
			} else {
				mes++;
			}
		}
	}

	public boolean Relatorio_Anual() {
		rfb.setPrevisao_anual(where);
		rfb.setReal_anual(where);
		rfb.setAprov_anual(where);
		try {
			//Previsto
			prev = new HashMap();
			prev = getDados(rfb.getPrevisao_anual());
			
			//Realizado
			real = new HashMap();
			real = getDados(rfb.getReal_anual());
			
			//Aprovado
			aprov = new HashMap();
			aprov = getDados(rfb.getAprov_anual());
			
			this.calcula_anual();
			return true;
		} catch (Exception e) {
			dados = null;
			return false;
		}
	}

	public void calcula_anual() {
		int ano = ano_inicial;
		String sPeriodo;
		Calendar data = Calendar.getInstance();
		while (ano <= ano_final) {
			sPeriodo = String.valueOf(ano);
			RelatorioFiscalDados linha = new RelatorioFiscalDados();
			if (prev.containsKey(sPeriodo)) {
				linha.setTotal_prev(((Double) prev.get(sPeriodo)).doubleValue());
			} else { 
				linha.setTotal_prev(0);
			}
			
			if (real.containsKey(sPeriodo)) {
				linha.setTotal_real(((Double) real.get(sPeriodo)).doubleValue());
			} else {
				linha.setTotal_real(0);
			}
			
			if (aprov.containsKey(sPeriodo)) {
				linha.setTotal_aprov(((Double) aprov.get(sPeriodo)).doubleValue());
			} else {
				linha.setTotal_aprov(0);
			}
			
			data.set(ano, 1, 1);
			linha.setData(data.getTime());
			linha.setPeriodo(sPeriodo);
			dados.add(linha);
			ano++;
		}	
	}
	
	
	public boolean Relatorio_Ciclo() {
		rfb.setPrevisao_ciclo(where);
		rfb.setReal_ciclo(where);
		rfb.setAprov_ciclo(where);
		
		try {
			//Previsto
			prev = new HashMap();
			prev = getDados(rfb.getPrevisao_ciclo());
			
			//Realizado
			real = new HashMap();
			real = getDados(rfb.getReal_ciclo());
			
			//Aprovado
			aprov = new HashMap();
			aprov = getDados(rfb.getAprov_ciclo());
			
			
			// Recupera Ciclos
			rfb.setRetreave_ciclos(projeto, grupo, ciclo);
			List<RelatorioCiclo> result5 = getCiclos(rfb.getRetreave_ciclos());
			this.ret_ciclos = new HashMap();
			for (int x = 0; x < result5.size(); x++) {
				ret_ciclos.put(result5.get(x).getCiclo(), result5.get(x).getDataInicio());
			}		
			
			this.calcula_ciclo();
			return true;
		} catch (Exception e) {
			dados = null;
			return false;
		}
	}

	public void calcula_ciclo() {
		String sPeriodo;
		Iterator it = ret_ciclos.keySet().iterator();
		
		while (it.hasNext()) {
			sPeriodo = (String) it.next();
			
			RelatorioFiscalDados linha = new RelatorioFiscalDados();
			if (prev.containsKey(sPeriodo)) {
				linha.setTotal_prev(((Double) prev.get(sPeriodo)).doubleValue());
			} else { 
				linha.setTotal_prev(0);
			}
			
			if (real.containsKey(sPeriodo)) {
				linha.setTotal_real(((Double) real.get(sPeriodo)).doubleValue());
			} else {
				linha.setTotal_real(0);
			}
			
			if (aprov.containsKey(sPeriodo)) {
				linha.setTotal_aprov(((Double) aprov.get(sPeriodo)).doubleValue());
			} else {
				linha.setTotal_aprov(0);
			}
			
			linha.setData((Date)ret_ciclos.get(sPeriodo));
			linha.setPeriodo(sPeriodo);
			dados.add(linha);	
		}
	}
	
	public List<RelatorioFiscalDados> getDados() {
		return dados;
	}
}
