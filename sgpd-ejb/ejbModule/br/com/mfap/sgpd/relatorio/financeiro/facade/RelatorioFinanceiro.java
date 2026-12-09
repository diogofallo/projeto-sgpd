package br.com.mfap.sgpd.relatorio.financeiro.facade;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import org.jboss.seam.Component;

import br.com.mfap.sgpd.relatorio.financeiro.model.Fisico;
import br.com.mfap.sgpd.relatorio.financeiro.model.RelatorioFinanceiroBuscas;
import br.com.mfap.sgpd.relatorio.financeiro.model.RelatorioFinanceiroDados;
import br.com.mfap.sgpd.relatorio.financeiro.model.RelatorioFinanceiroDadosTotal;
import br.com.mfap.sgpd.relatorio.financeiro.model.Rh;
import br.com.mfap.sgpd.relatorio.financeiro.model.RelatorioCiclo;
import java.math.BigDecimal;

public class RelatorioFinanceiro {

	public void PreparaDados_Financeiro() {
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
		if (classecontabil > 0) {
			where = where + " and id_classe_contabil = " + String.valueOf(classecontabil);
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
	private HashMap fis_prev;
	private HashMap fis_real;
	private HashMap rh_prev;
	private HashMap rh_real;
	private HashMap ret_ciclos;
	private String where = null;
	private RelatorioFinanceiroBuscas rfb;
	private List<RelatorioFinanceiroDados> dados;
	private List<RelatorioFinanceiroDadosTotal> rfdt_prev;
	private List<RelatorioFinanceiroDadosTotal> rfdt_real;
	private double total_despesa_previsto = 0;
	private double total_despesa_real = 0;
	private double total_investimento_previsto = 0;
	private double total_investimento_real = 0;
	private double total_mop_previsto = 0;
	private double total_mop_real = 0;

	// Construtor da Classe
	public RelatorioFinanceiro() {
		rfb = new RelatorioFinanceiroBuscas();
		dados = new ArrayList<RelatorioFinanceiroDados>();
		grupo = 0;
		projeto = 0;
		ciclo = 0;
		rubrica = 0;
		classecontabil = 0;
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

	private int classecontabil;

	public int getClasseContabil() {
		return classecontabil;
	}

	public void setClasseContabil(int classecontabil) {
		this.classecontabil = classecontabil;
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

	public List<Fisico> getFisico(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<Fisico> l2 = new ArrayList<Fisico>();
		for (int x = 0; x < l.size(); x++) {
			Fisico f = new Fisico();
			if (l.get(x)[0] != null) f.setPeriodo((String)l.get(x)[0]); else f.setPeriodo("");
			if (l.get(x)[1] != null) f.setInv(((BigDecimal)l.get(x)[1]).doubleValue()); else f.setInv(0);
			if (l.get(x)[2] != null) f.setDesp(((BigDecimal)l.get(x)[2]).doubleValue()); else f.setDesp(0);
			l2.add(f);			  
		}
		l.clear();
		l = null;
		return l2;
	}

	public List<Rh> getRh(String s) {
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		
		List<Object[]> l = q.getResultList();
		List<Rh> l2 = new ArrayList<Rh>();
		for (int x = 0; x < l.size(); x++) {
			Rh r = new Rh();
			if (l.get(x)[0] != null) r.setPeriodo((String)l.get(x)[0]); else r.setPeriodo("");
			if (l.get(x)[1] != null) r.setProprio(((BigDecimal)l.get(x)[1]).doubleValue()); else r.setProprio(0);
			if (l.get(x)[2] != null) r.setTerceiro(((BigDecimal)l.get(x)[2]).doubleValue()); else r.setTerceiro(0);
			l2.add(r);			  
		}
		l.clear();
		l = null;
		return l2;
	}

	public boolean Relatorio_Mensal() {
		rfb.setPrevisao_rh_mensal(where);
		rfb.setReal_rh_mensal(where);
		rfb.setPrevisao_fisico_mensal(where);
		rfb.setReal_fisico_mensal(where);
		try {
			// Fisico Previsto
			List<Fisico> result1 = getFisico(rfb.getPrevisao_fisico_mensal());
			this.fis_prev = new HashMap();
			for (int x = 0; x < result1.size(); x++) {
				fis_prev.put(result1.get(x).getPeriodo(), result1.get(x));
			}
			// Fisico Real
			List<Fisico> result2 = getFisico(rfb.getReal_fisico_mensal());
			this.fis_real = new HashMap();
			for (int x = 0; x < result2.size(); x++) {
				fis_real.put(result2.get(x).getPeriodo(), result2.get(x));
			}
			// RH Previsto
			List<Rh> result3 = getRh(rfb.getPrevisao_rh_mensal());
			this.rh_prev = new HashMap();
			for (int x = 0; x < result3.size(); x++) {
				rh_prev.put(result3.get(x).getPeriodo(), result3.get(x));
			}
			// RH Real
			List<Rh> result4 = getRh(rfb.getReal_rh_mensal());
			this.rh_real = new HashMap();
			for (int x = 0; x < result4.size(); x++) {
				rh_real.put(result4.get(x).getPeriodo(), result4.get(x));
			}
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
		Fisico prev_fis, real_fis;
		Rh prev_rh, real_rh;
		prev_fis = new Fisico();
		real_fis = new Fisico();
		prev_rh = new Rh();
		real_rh = new Rh();
		Calendar data = Calendar.getInstance();
		while ((ano < ano_final) || ((ano == ano_final) && (mes <= mes_final))) {
			// sMes = "000" + String.valueOf(mes);
			// sMes = sMes.substring(sMes.length() - 2, sMes.length());
			// sPeriodo = sMes + "/" + String.valueOf(ano);
			sPeriodo = String.valueOf(mes) + "/" + String.valueOf(ano);
			if (fis_prev.containsKey(sPeriodo)) {
				prev_fis = (Fisico) fis_prev.get(sPeriodo);
			} else {
				prev_fis.setDesp(0);
				prev_fis.setInv(0);
			}
			if (fis_real.containsKey(sPeriodo)) {
				real_fis = (Fisico) fis_real.get(sPeriodo);
			} else {
				real_fis.setDesp(0);
				real_fis.setInv(0);
			}
			if (rh_real.containsKey(sPeriodo)) {
				real_rh = (Rh) rh_real.get(sPeriodo);
			} else {
				real_rh.setProprio(0);
				real_rh.setTerceiro(0);
			}
			if (rh_prev.containsKey(sPeriodo)) {
				prev_rh = (Rh) rh_prev.get(sPeriodo);
			} else {
				prev_rh.setProprio(0);
				prev_rh.setTerceiro(0);
			}
			RelatorioFinanceiroDados linha = new RelatorioFinanceiroDados();
			linha.setDesp_prev(prev_fis.getDesp() + prev_rh.getTerceiro());
			linha.setDesp_real(real_fis.getDesp() + real_rh.getTerceiro());
			linha.setInv_prev(prev_fis.getInv());
			linha.setInv_real(real_fis.getInv());
			linha.setMop_prev(prev_rh.getProprio());
			linha.setMop_real(real_rh.getProprio());
			data.set(ano, mes, 1);
			linha.setData(data.getTime());
			linha.setPeriodo(sPeriodo);
			
			total_despesa_previsto += (prev_fis.getDesp() + prev_rh.getTerceiro());
			total_despesa_real += (real_fis.getDesp() + real_rh.getTerceiro());
			total_investimento_previsto += prev_fis.getInv();
			total_investimento_real += real_fis.getInv();
			total_mop_previsto += prev_rh.getProprio();
			total_mop_real += real_rh.getProprio();
			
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
		rfb.setPrevisao_fisico_anual(where);
		rfb.setPrevisao_rh_anual(where);
		rfb.setReal_fisico_anual(where);
		rfb.setReal_rh_anual(where);
		try {
			// Fisico Previsto
			List<Fisico> result1 = getFisico(rfb.getPrevisao_fisico_anual());
			this.fis_prev = new HashMap();
			for (int x = 0; x < result1.size(); x++) {
				fis_prev.put(result1.get(x).getPeriodo(), result1.get(x));
			}			
			// Fisico Real
			List<Fisico> result2 = getFisico(rfb.getReal_fisico_anual());
			this.fis_real = new HashMap();
			for (int x = 0; x < result2.size(); x++) {
				fis_real.put(result2.get(x).getPeriodo(), result2.get(x));
			}			
			// RH Previsto
			List<Rh> result3 = getRh(rfb.getPrevisao_rh_anual());
			this.rh_prev = new HashMap();
			for (int x = 0; x < result3.size(); x++) {
				rh_prev.put(result3.get(x).getPeriodo(), result3.get(x));
			}
			// RH Real
			List<Rh> result4 = getRh(rfb.getReal_rh_anual());
			this.rh_real = new HashMap();
			for (int x = 0; x < result4.size(); x++) {
				rh_real.put(result4.get(x).getPeriodo(), result4.get(x));
			}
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
		Fisico prev_fis, real_fis;
		Rh prev_rh, real_rh;
		prev_fis = new Fisico();
		real_fis = new Fisico();
		prev_rh = new Rh();
		real_rh = new Rh();
		Calendar data = Calendar.getInstance();
		while (ano <= ano_final) {
			sPeriodo = String.valueOf(ano);
			if (fis_prev.containsKey(sPeriodo)) {
				prev_fis = (Fisico) fis_prev.get(sPeriodo);
			} else {
				prev_fis.setDesp(0);
				prev_fis.setInv(0);
			}
			if (fis_real.containsKey(sPeriodo)) {
				real_fis = (Fisico) fis_real.get(sPeriodo);
			} else {
				real_fis.setDesp(0);
				real_fis.setInv(0);
			}
			if (rh_real.containsKey(sPeriodo)) {
				real_rh = (Rh) rh_real.get(sPeriodo);
			} else {
				real_rh.setProprio(0);
				real_rh.setTerceiro(0);
			}
			if (rh_prev.containsKey(sPeriodo)) {
				prev_rh = (Rh) rh_prev.get(sPeriodo);
			} else {
				prev_rh.setProprio(0);
				prev_rh.setTerceiro(0);
			}
			RelatorioFinanceiroDados linha = new RelatorioFinanceiroDados();
			linha.setDesp_prev(prev_fis.getDesp() + prev_rh.getTerceiro());
			linha.setDesp_real(real_fis.getDesp() + real_rh.getTerceiro());
			linha.setInv_prev(prev_fis.getInv());
			linha.setInv_real(real_fis.getInv());
			linha.setMop_prev(prev_rh.getProprio());
			linha.setMop_real(real_rh.getProprio());
			data.set(ano, 1, 1);
			linha.setData(data.getTime());
			linha.setPeriodo(sPeriodo);
			dados.add(linha);
			
			total_despesa_previsto += (prev_fis.getDesp() + prev_rh.getTerceiro());
			total_despesa_real += (real_fis.getDesp() + real_rh.getTerceiro());
			total_investimento_previsto += prev_fis.getInv();
			total_investimento_real += real_fis.getInv();
			total_mop_previsto += prev_rh.getProprio();
			total_mop_real += real_rh.getProprio();
			
			ano++;
		}
	}

	public boolean Relatorio_Ciclo() {
		rfb.setPrevisao_fisico_ciclo(where);
		rfb.setPrevisao_rh_ciclo(where);
		rfb.setReal_fisico_ciclo(where);
		rfb.setReal_rh_ciclo(where);
		try {
			// Fisico Previsto
			List<Fisico> result1 = getFisico(rfb.getPrevisao_fisico_ciclo());
			this.fis_prev = new HashMap();
			for (int x = 0; x < result1.size(); x++) {
				fis_prev.put(result1.get(x).getPeriodo(), result1.get(x));
			}			
			// Fisico Real
			List<Fisico> result2 = getFisico(rfb.getReal_fisico_ciclo());
			this.fis_real = new HashMap();
			for (int x = 0; x < result2.size(); x++) {
				fis_real.put(result2.get(x).getPeriodo(), result2.get(x));
			}			
			// RH Previsto
			List<Rh> result3 = getRh(rfb.getPrevisao_rh_ciclo());
			this.rh_prev = new HashMap();
			for (int x = 0; x < result3.size(); x++) {
				rh_prev.put(result3.get(x).getPeriodo(), result3.get(x));
			}
			// RH Real
			List<Rh> result4 = getRh(rfb.getReal_rh_ciclo());
			this.rh_real = new HashMap();
			for (int x = 0; x < result4.size(); x++) {
				rh_real.put(result4.get(x).getPeriodo(), result4.get(x));
			}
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
		Fisico prev_fis, real_fis;
		Rh prev_rh, real_rh;
		prev_fis = new Fisico();
		real_fis = new Fisico();
		prev_rh = new Rh();
		real_rh = new Rh();
		Iterator it = ret_ciclos.keySet().iterator();
		while (it.hasNext()) {
			sPeriodo = (String) it.next();
			if (fis_prev.containsKey(sPeriodo)) {
				prev_fis = (Fisico) fis_prev.get(sPeriodo);
			} else {
				prev_fis.setDesp(0);
				prev_fis.setInv(0);
			}
			if (fis_real.containsKey(sPeriodo)) {
				real_fis = (Fisico) fis_real.get(sPeriodo);
			} else {
				real_fis.setDesp(0);
				real_fis.setInv(0);
			}
			if (rh_real.containsKey(sPeriodo)) {
				real_rh = (Rh) rh_real.get(sPeriodo);
			} else {
				real_rh.setProprio(0);
				real_rh.setTerceiro(0);
			}
			if (rh_prev.containsKey(sPeriodo)) {
				prev_rh = (Rh) rh_prev.get(sPeriodo);
			} else {
				prev_rh.setProprio(0);
				prev_rh.setTerceiro(0);
			}
			RelatorioFinanceiroDados linha = new RelatorioFinanceiroDados();
			linha.setDesp_prev(prev_fis.getDesp() + prev_rh.getTerceiro());
			linha.setDesp_real(real_fis.getDesp() + real_rh.getTerceiro());
			linha.setInv_prev(prev_fis.getInv());
			linha.setInv_real(real_fis.getInv());
			linha.setMop_prev(prev_rh.getProprio());
			linha.setMop_real(real_rh.getProprio());
			linha.setData((Date)ret_ciclos.get(sPeriodo));
			linha.setPeriodo(sPeriodo);
			dados.add(linha);
			
			total_despesa_previsto += (prev_fis.getDesp() + prev_rh.getTerceiro());
			total_despesa_real += (real_fis.getDesp() + real_rh.getTerceiro());
			total_investimento_previsto += prev_fis.getInv();
			total_investimento_real += real_fis.getInv();
			total_mop_previsto += prev_rh.getProprio();
			total_mop_real += real_rh.getProprio();
		}
	}
	
	public void CalculaTotal(){
		rfdt_prev = new ArrayList<RelatorioFinanceiroDadosTotal>();
		rfdt_prev.add(new RelatorioFinanceiroDadosTotal("Despesa", 
				                                   total_despesa_previsto, 
				                                   (total_despesa_previsto/(total_despesa_previsto + 
				                                		                           total_investimento_previsto + 
				                                		                                      total_mop_previsto))*100));
		rfdt_prev.add(new RelatorioFinanceiroDadosTotal("Investimento", 
                total_investimento_previsto, 
                (total_investimento_previsto/(total_despesa_previsto + 
             		                           total_investimento_previsto + 
             		                                      total_mop_previsto))*100));
		rfdt_prev.add(new RelatorioFinanceiroDadosTotal("MOP", 
                total_mop_previsto, 
                (total_mop_previsto/(total_despesa_previsto + 
             		                           total_investimento_previsto + 
             		                                      total_mop_previsto))*100));
		
		rfdt_real = new ArrayList<RelatorioFinanceiroDadosTotal>();
		rfdt_real.add(new RelatorioFinanceiroDadosTotal("Despesa", 
				                                   total_despesa_real, 
				                                   (total_despesa_real/(total_despesa_real + 
				                                		                           total_investimento_real + 
				                                		                                      total_mop_real))*100));
		rfdt_real.add(new RelatorioFinanceiroDadosTotal("Investimento", 
                total_investimento_real, 
                (total_investimento_real/(total_despesa_real + 
             		                           total_investimento_real + 
             		                                      total_mop_real))*100));
		rfdt_real.add(new RelatorioFinanceiroDadosTotal("MOP", 
                total_mop_real, 
                (total_mop_real/(total_despesa_real + 
             		                           total_investimento_real + 
             		                                      total_mop_real))*100));
	}

	public List<RelatorioFinanceiroDados> getDados() {
		return dados;
	}

	public List<RelatorioFinanceiroDadosTotal> getRfdt_prev() {
		return rfdt_prev;
	}

	public List<RelatorioFinanceiroDadosTotal> getRfdt_real() {
		return rfdt_real;
	}

}
