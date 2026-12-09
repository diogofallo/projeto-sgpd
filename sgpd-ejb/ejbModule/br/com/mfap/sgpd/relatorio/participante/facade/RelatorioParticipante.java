package br.com.mfap.sgpd.relatorio.participante.facade;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import org.jboss.seam.Component;

//import br.com.mfap.sgpd.relatorio.fiscal.model.RelatorioFiscalBuscas;
import br.com.mfap.sgpd.relatorio.participante.model.HorasPrevista;
import br.com.mfap.sgpd.relatorio.participante.model.HorasReais;
import br.com.mfap.sgpd.relatorio.participante.model.RelatorioParticipanteBuscas;
import br.com.mfap.sgpd.relatorio.participante.model.RelatorioParticipanteDados;
import br.com.mfap.sgpd.relatorio.financeiro.model.RelatorioCiclo;


import java.math.BigDecimal;

public class RelatorioParticipante {

	public void PreparaDados_Participante() {
		where = "";
		if (grupo > 0) {
			where = where + " and a.id_prj_projeto in (             "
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
			where = where + " and a.id_prj_projeto = " + String.valueOf(projeto);
		}
		
		if ((entidade.length() > 0) && (!entidade.equals("(0)"))) {
			where = " and id_prj_projeto in (                               "
					+ "       select a.id                              "
					+ "       from   prj_projeto a,                    "
					+ "              prj_projeto_entidade c            "
					+ "       where  a.id = c.id_projeto and           "
					+ "              c.id_Entidade = '" + entidade + "'"
					+ "     )                                          ";
		}
		
		if ((participante.length() > 0) && (!participante.equals("(0)"))) {
			where = where + " and a.id_pessoa = '" + participante + "'";
		}
		
		if ((mes_inicial > 0) && (ano_inicial > 0)) {
			where = where + " and a.data >= to_date('"
					+ String.valueOf(data_inicial.get(Calendar.DAY_OF_MONTH))
					+ "/" + String.valueOf(mes_inicial) + "/"
					+ String.valueOf(ano_inicial) + "', 'DD/MM/YYYY')";
		}
		if ((mes_final > 0) && (ano_final > 0)) {
			where = where + " and a.data <= to_date('"
					+ String.valueOf(data_final.get(Calendar.DAY_OF_MONTH))
					+ "/" + String.valueOf(mes_final) + "/"
					+ String.valueOf(ano_final) + "', 'DD/MM/YYYY')";
		}

	}

	// Parametros
	private int grupo;
	private int projeto;
	private int ciclo;
	private String entidade;
	private String participante;
	private String tipo_relatorio;
	private int mes_inicial;
	private int ano_inicial;
	private int mes_final;
	private int ano_final;
	private double hr_exed;
	private Calendar data_inicial;
	private Calendar data_final;
	
	// Estrutura interna dos dados do relatorio
	private HashMap horas_prev;
	private HashMap horas_real;
	private HashMap ret_ciclos;
	private HashMap ret_projetos;
	private String where = null;
	private RelatorioParticipanteBuscas rpb;
	private List<RelatorioParticipanteDados> dados;
	
	//Getters and Setters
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

	public int getCiclo() {
		return ciclo;
	}

	public void setCiclo(int ciclo) {
		this.ciclo = ciclo;
	}

	public String getEntidade() {
		return entidade;
	}

	public void setEntidade(String entidade) {
		this.entidade = entidade;
	}
	
	public String getParticipante() {
		return participante;
	}

	public void setParticipant(String participante) {
		this.participante = participante;
	}
	
	public String getTipo_relatorio() {
		return tipo_relatorio;
	}

	public void setTipo_relatorio(String tipo_relatorio) {
		this.tipo_relatorio = tipo_relatorio;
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
	
	public double getHr_exed() {
		return hr_exed;
	}

	public void setHr_exed(double hr_exed) {
		this.hr_exed = hr_exed;
	}
	
	protected EntityManager getEM() {
		return (EntityManager) Component.getInstance("em");
	}
	
	public List<HorasPrevista> getHoras_Prev(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<HorasPrevista> l2 = new ArrayList<HorasPrevista>();
		for (int x = 0; x < l.size(); x++) {
			HorasPrevista hp = new HorasPrevista();

			
			if(tipo_relatorio == "Geral"){
				if (l.get(x)[0] != null) hp.setProjeto((String)l.get(x)[0]); else hp.setProjeto("");
				if (l.get(x)[1] != null) hp.setCusto_horas(((BigDecimal)l.get(x)[1]).doubleValue()); else hp.setCusto_horas(0);
				if (l.get(x)[2] != null) hp.setEntidade((String)l.get(x)[2]); else hp.setEntidade("");
				if (l.get(x)[3] != null) hp.setHoras_pag_prev(((BigDecimal)l.get(x)[3]).doubleValue()); else hp.setHoras_pag_prev(0);
				if (l.get(x)[4] != null) hp.setHoras_prev(((BigDecimal)l.get(x)[4]).doubleValue()); else hp.setHoras_prev(0);
				if (l.get(x)[5] != null) hp.setNome_projeto((String)l.get(x)[5]); else hp.setNome_projeto("");
			}else {
				if (l.get(x)[0] != null) hp.setPeriodo((String)l.get(x)[0]); else hp.setPeriodo("");	
				if (l.get(x)[1] != null) hp.setHoras_pag_prev(((BigDecimal)l.get(x)[1]).doubleValue()); else hp.setHoras_pag_prev(0);
		        if (l.get(x)[2] != null) hp.setHoras_prev(((BigDecimal)l.get(x)[2]).doubleValue()); else hp.setHoras_prev(0);
			}
			
			l2.add(hp);			  
		}
		l.clear();
		l = null;
		return l2;
	}
	
	public List<HorasReais> getHoras_Real(String s){
		EntityManager em = getEM();		
		Query q = em.createNativeQuery(s);
		List<Object[]> l = q.getResultList();
		List<HorasReais> l2 = new ArrayList<HorasReais>();
		for (int x = 0; x < l.size(); x++) {
			HorasReais hr = new HorasReais();
			
			if(tipo_relatorio == "Geral"){
				if (l.get(x)[0] != null) hr.setProjeto((String)l.get(x)[0]); else hr.setProjeto("");
				if (l.get(x)[1] != null) hr.setCusto_horas(((BigDecimal)l.get(x)[1]).doubleValue()); else hr.setCusto_horas(0);
				if (l.get(x)[2] != null) hr.setEntidade((String)l.get(x)[2]); else hr.setEntidade("");
				if (l.get(x)[3] != null) hr.setHoras_pag_real(((BigDecimal)l.get(x)[3]).doubleValue()); else hr.setHoras_pag_real(0);
				if (l.get(x)[4] != null) hr.setHoras_real(((BigDecimal)l.get(x)[4]).doubleValue()); else hr.setHoras_real(0);
				if (l.get(x)[5] != null) hr.setNome_projeto((String)l.get(x)[5]); else hr.setNome_projeto("");
			}else {
				if (l.get(x)[0] != null) hr.setPeriodo((String)l.get(x)[0]); else hr.setPeriodo("");	
				if (l.get(x)[1] != null) hr.setHoras_pag_real(((BigDecimal)l.get(x)[1]).doubleValue()); else hr.setHoras_pag_real(0);
		        if (l.get(x)[2] != null) hr.setHoras_real(((BigDecimal)l.get(x)[2]).doubleValue()); else hr.setHoras_real(0);
			}
			l2.add(hr);			  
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
	
	
	// Construtor da Classe
	public RelatorioParticipante() {
		rpb = new RelatorioParticipanteBuscas();
		dados = new ArrayList<RelatorioParticipanteDados>();
		grupo = 0;
		projeto = 0;
		ciclo = 0;
		entidade = "";
		participante = "";
		mes_inicial = 0;
		ano_inicial = 0;
		mes_final = 0;
		ano_final = 0;
	}
		
	public boolean Relatorio_Geral() {
		tipo_relatorio = "Geral";
		rpb.setGeral_prev(where);
		rpb.setGeral_real(where);
		try {
			
			List<HorasPrevista> result1 = getHoras_Prev(rpb.getGeral_prev());
			this.horas_prev = new HashMap();
			for (int x = 0; x < result1.size(); x++) {
				horas_prev.put(result1.get(x).getProjeto(), result1.get(x));
			}
			
			List<HorasReais> result2 = getHoras_Real(rpb.getGeral_real());
			this.horas_real = new HashMap();
			for (int x = 0; x < result2.size(); x++) {
				horas_real.put(result2.get(x).getProjeto(), result2.get(x));
			}
			
			this.Monta_Relatorio_Geral();
			return true;
		}catch(Exception e){
			dados = null;
			return false;
		}		
	}
	
	public boolean Relatorio_Mensal() {
		tipo_relatorio = "Mensal";
		rpb.setMensal_prev(where);
		rpb.setMensal_real(where);
		try {
			
			List<HorasPrevista> result1 = getHoras_Prev(rpb.getMensal_prev());
			this.horas_prev = new HashMap();
			for (int x = 0; x < result1.size(); x++) {
				horas_prev.put(result1.get(x).getPeriodo(), result1.get(x));
			}
			
			List<HorasReais> result2 = getHoras_Real(rpb.getMensal_real());
			this.horas_real = new HashMap();
			for (int x = 0; x < result2.size(); x++) {
				horas_real.put(result2.get(x).getPeriodo(), result2.get(x));
			}
			
			this.Monta_Relatorio_Mensal();
			return true;
		}catch(Exception e){
			dados = null;
			return false;
		}		
	}
	
	public boolean Relatorio_Anual() {
		tipo_relatorio = "Anual";
		rpb.setAnual_prev(where);
		rpb.setAnual_real(where);
		try {

			List<HorasPrevista> result1 = getHoras_Prev(rpb.getAnual_prev());
			this.horas_prev = new HashMap();
			for (int x = 0; x < result1.size(); x++) {
				horas_prev.put(result1.get(x).getPeriodo(), result1.get(x));
			}
			
			List<HorasReais> result2 = getHoras_Real(rpb.getAnual_real());
			this.horas_real = new HashMap();
			for (int x = 0; x < result2.size(); x++) {
				horas_real.put(result2.get(x).getPeriodo(), result2.get(x));
			}
			
			this.Monta_Relatorio_Anual();
			return true;
		}catch(Exception e){
			dados = null;
			return false;
		}		
	}
	
	public boolean Relatorio_Ciclo() {
		tipo_relatorio = "Ciclo";
		rpb.setCiclo_prev(where);
		rpb.setCiclo_real(where);
		try {

			List<HorasPrevista> result1 = getHoras_Prev(rpb.getCiclo_prev());
			this.horas_prev = new HashMap();
			for (int x = 0; x < result1.size(); x++) {
				horas_prev.put(result1.get(x).getPeriodo(), result1.get(x));
			}
			
			List<HorasReais> result2 = getHoras_Real(rpb.getCiclo_real());
			this.horas_real = new HashMap();
			for (int x = 0; x < result2.size(); x++) {
				horas_real.put(result2.get(x).getPeriodo(), result2.get(x));
			}
			
			// Recupera Ciclos
			rpb.setRetreave_ciclos(projeto, grupo, ciclo);
			List<RelatorioCiclo> result3 = getCiclos(rpb.getRetreave_ciclos());
			this.ret_ciclos = new HashMap();
			for (int x = 0; x < result3.size(); x++) {
				ret_ciclos.put(result3.get(x).getCiclo(), result3.get(x).getDataInicio());
			}			
			
			this.Monta_Relatorio_Ciclo();
			return true;
		}catch(Exception e){
			dados = null;
			return false;
		}		
	}
	
	public void Monta_Relatorio_Geral(){
		
		String sProjeto;
		
		HorasPrevista prev_horas;
		HorasReais real_horas;
		prev_horas = new HorasPrevista();
		real_horas = new HorasReais();
		
		Iterator it = horas_prev.keySet().iterator();
		while (it.hasNext()) {
			RelatorioParticipanteDados linha = new RelatorioParticipanteDados();
			sProjeto = (String) it.next();
			
			if (horas_prev.containsKey(sProjeto)) {
				prev_horas = (HorasPrevista) horas_prev.get(sProjeto);
			} else {
				prev_horas.setEntidade("");
				prev_horas.setCusto_horas(0);
				prev_horas.setHoras_prev(0);
				prev_horas.setHoras_pag_prev(0);
			}
			
			if (horas_real.containsKey(sProjeto)) {
				real_horas = (HorasReais) horas_real.get(sProjeto);
			} else {
				real_horas.setHoras_real(0);
				real_horas.setHoras_pag_real(0);
			}
           
			linha.setPeriodo(prev_horas.getNome_projeto());
			linha.setEntidade(prev_horas.getEntidade());
			linha.setCusto_hora(prev_horas.getCusto_horas());
			linha.setHoras_prev(prev_horas.getHoras_prev());
			linha.setHoras_pag_prev(prev_horas.getHoras_pag_prev());
			linha.setHoras_real(real_horas.getHoras_real());
			linha.setHoras_pag_real(real_horas.getHoras_pag_real());
			
			dados.add(linha);
		}		
	}
	
	public void Monta_Relatorio_Mensal(){
		int mes = mes_inicial;
		int ano = ano_inicial;
		String sMes;
		String sPeriodo;
		
		HorasPrevista prev_horas;
		HorasReais real_horas;
		prev_horas = new HorasPrevista();
		real_horas = new HorasReais();
		
		Calendar data = Calendar.getInstance();
		while ((ano < ano_final) || ((ano == ano_final) && (mes <= mes_final))) {
			RelatorioParticipanteDados linha = new RelatorioParticipanteDados();
			sPeriodo = String.valueOf(mes) + "/" + String.valueOf(ano);
			
			if (horas_prev.containsKey(sPeriodo)) {
				prev_horas = (HorasPrevista) horas_prev.get(sPeriodo);
			} else {
				prev_horas.setHoras_prev(0);
				prev_horas.setHoras_pag_prev(0);
			}
			
			if (horas_real.containsKey(sPeriodo)) {
				real_horas = (HorasReais) horas_real.get(sPeriodo);
			} else {
				real_horas.setHoras_real(0);
				real_horas.setHoras_pag_real(0);
			}
			
			linha.setPeriodo(sPeriodo);
			linha.setHoras_exed(hr_exed);
			linha.setHoras_prev(prev_horas.getHoras_prev());
			linha.setHoras_pag_prev(prev_horas.getHoras_pag_prev());
			linha.setHoras_real(real_horas.getHoras_real());
			linha.setHoras_pag_real(real_horas.getHoras_pag_real());
			
			data.set(ano, mes, 1);
			linha.setData(data.getTime());
			
			dados.add(linha);
			if (mes == 12) {
				mes = 1;
				ano++;
			} else {
				mes++;
			}
		}
	}
	
    public void Monta_Relatorio_Anual(){
    	int ano = ano_inicial;
		String sPeriodo;
		
		HorasPrevista prev_horas;
		HorasReais real_horas;
		prev_horas = new HorasPrevista();
		real_horas = new HorasReais();
		
		Calendar data = Calendar.getInstance();
		while (ano <= ano_final) {
			RelatorioParticipanteDados linha = new RelatorioParticipanteDados();
			sPeriodo = String.valueOf(ano);
			
			if (horas_prev.containsKey(sPeriodo)) {
				prev_horas = (HorasPrevista) horas_prev.get(sPeriodo);
			} else {
				prev_horas.setHoras_prev(0);
				prev_horas.setHoras_pag_prev(0);
			}
			
			if (horas_real.containsKey(sPeriodo)) {
				real_horas = (HorasReais) horas_real.get(sPeriodo);
			} else {
				real_horas.setHoras_real(0);
				real_horas.setHoras_pag_real(0);
			}
			
			linha.setPeriodo(sPeriodo);
			linha.setHoras_prev(prev_horas.getHoras_prev());
			linha.setHoras_pag_prev(prev_horas.getHoras_pag_prev());
			linha.setHoras_real(real_horas.getHoras_real());
			linha.setHoras_pag_real(real_horas.getHoras_pag_real());
			
			data.set(ano, 1, 1);
			linha.setData(data.getTime());
			linha.setPeriodo(sPeriodo);
			dados.add(linha);
			ano++;
		}
	}
	
    public void Monta_Relatorio_Ciclo(){
    	String sPeriodo;
    	
    	HorasPrevista prev_horas;
		HorasReais real_horas;
		prev_horas = new HorasPrevista();
		real_horas = new HorasReais();
		
		Iterator it = ret_ciclos.keySet().iterator();
		while (it.hasNext()) {
			RelatorioParticipanteDados linha = new RelatorioParticipanteDados();
			sPeriodo = (String) it.next();
			
			if (horas_prev.containsKey(sPeriodo)) {
				prev_horas = (HorasPrevista) horas_prev.get(sPeriodo);
			} else {
				prev_horas.setHoras_prev(0);
				prev_horas.setHoras_pag_prev(0);
			}
			
			if (horas_real.containsKey(sPeriodo)) {
				real_horas = (HorasReais) horas_real.get(sPeriodo);
			} else {
				real_horas.setHoras_real(0);
				real_horas.setHoras_pag_real(0);
			}
			
			linha.setPeriodo(sPeriodo);
			linha.setHoras_prev(prev_horas.getHoras_prev());
			linha.setHoras_pag_prev(prev_horas.getHoras_pag_prev());
			linha.setHoras_real(real_horas.getHoras_real());
			linha.setHoras_pag_real(real_horas.getHoras_pag_real());
			
			linha.setData((Date)ret_ciclos.get(sPeriodo));
			linha.setPeriodo(sPeriodo);
			dados.add(linha);
		}
	}
	
    public List<RelatorioParticipanteDados> getDados() {
		return dados;
	}
}
