package br.com.mfap.sgpd.relatorio.fiscal.model;

public class RelatorioFiscalBuscas {
	private String previsao_anual;
	private String real_anual;
	private String aprov_anual;
	
	private String previsao_mensal;
	private String real_mensal;
	private String aprov_mensal;
	
	private String previsao_ciclo;
	private String real_ciclo;
	private String aprov_ciclo;
	
	private String retreave_ciclos;
	
	public RelatorioFiscalBuscas(){}

	
	
	public String getRetreave_ciclos() {
		return retreave_ciclos;
	}

	public void setRetreave_ciclos(int proj, int grupo, int ciclo) {
		this.retreave_ciclos = 
	  			"select a.sigla, b.Data_Inicio                         " +
	            "from ciclo a, ciclo_Projeto b, prj_ciclo_Projeto c " +
	            "where a.id = b.id_ciclo and                        " +
	            "      b.id_prj_ciclo_Projeto = c.id";
		if (proj > 0){
			this.retreave_ciclos = this.retreave_ciclos +
			       " and c.id_projeto = " + String.valueOf(proj);
		}
		if (ciclo > 0){
			this.retreave_ciclos = this.retreave_ciclos +
			       " and a.id = " + String.valueOf(ciclo);
		}
		if (grupo > 0){
			this.retreave_ciclos = this.retreave_ciclos +
			" and c.id_projeto in (                    " +
			"    select a.id                           " + 
			"    from   prj_projeto a,                 " +
			"           projeto b,                     " +
			"           projeto_prj_projeto c          " +
			"    where  a.id = c.id_prj_projeto and    " +
			"           b.id = c.id_projeto and        " +
			"           b.id = " + String.valueOf(grupo) + ")"; 
		}
	}

	
	public String getPrevisao_anual() {
		return previsao_anual;
	}

	public void setPrevisao_anual(String where) {
		this.previsao_anual = 
			"select to_char(ano), sum(valor) as previsao     " +
			"from (                                          " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_previsao_recurso_fisico                 " +
			"union All                                       " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_previsao_recurso_humano			 	 " +
			"where proponente_paga = 'S'                     " +
			") a                                             " +
			"where 0 = 0 " + where + 
			"group by ano                                " +
			"order by ano";
	}


	public String getReal_anual() {
		return real_anual;
	}

	public void setReal_anual(String where) {
		this.real_anual = 
			"select to_char(ano) as periodo, sum(valor) as real " +
			"from (                                          " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_lancamento_recurso_fisico                 " +
			"union All                                       " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_lancamento_recurso_humano			 	 " +
			") a                                             " +
			"where 0 = 0 " + where + 
			"group by ano                                " +
			"order by ano";			
	}

	public String getAprov_anual() {
		return aprov_anual;
	}

	public void setAprov_anual(String where) {
		this.aprov_anual = 
			"select to_char(ano) as periodo, sum(nvl(valor, 0)) as vl_aprovado " +
			"from( " +
			"	select e.sigla,							                                            " +
			"		to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||			" +
			"			to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'MM') || '/' ||	" +
			"		to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||to_char	" +
			"			(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY') as periodo,		" +
			"		a.valor_aprovador as valor,														" +
			"		b.id_projeto as projeto,														" +
			"		b.id as ciclo,																	" +
			"		a.id_rubrica_menor,																" +
			"		to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||			" +
			"			to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY')  as ano,	" +
			"		add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||					" +
			"			to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1) as data			" +
			"	from lancamento_fiscal a,															" +
			"		 prj_ciclo_projeto b,															" +
			"		 ciclo_projeto d,																" +
			"		 ciclo e																		" +
			"	where a.id_prj_ciclo_projeto = b.id and												" +
			"		  d.id_prj_ciclo_projeto = b.id and												" +
			"      	  d.id_ciclo = e.id																" +
			") a                                             										" +
			"where 0 = 0 " + where + 
			"group by ano                                										    " +
			"order by ano";			                      		  

	}

	
	public String getPrevisao_mensal() {
		return previsao_mensal;
	}

	public void setPrevisao_mensal(String where) {
		this.previsao_mensal =
			"select to_char(mes) || '/' || to_char(ano) as periodo, " +
			"       sum(nvl(valor, 0)) as valor               " +
			"from (                                          " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_previsao_recurso_fisico                 " +
			"union All                                       " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_previsao_recurso_humano			 	 " +
			"where proponente_paga = 'S'                     " +
			") a                                             " +
			"where 0 = 0 " + where + 
			"group by ano, mes                               " +
			"order by ano, mes";			                      
	}

	public String getReal_mensal() {
		return real_mensal;
	}

	public void setReal_mensal(String where) {
		this.real_mensal = 		  
			"select to_char(mes) || '/' || to_char(ano) as periodo, " +
			"       sum(nvl(valor, 0)) as valor               " +
			"from (                                          " +
			"	select sigla, periodo, valor, data, 		 " +
			"		id_prj_projeto as projeto, 				 " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"       to_number(to_char(data, 'YYYY')) as ano, " +
			"		to_number(to_char(data, 'MM')) as mes    " +
			"from vw_lancamento_recurso_fisico                 " +
			"union All                                       " +
			"	select sigla, periodo, valor, data, 		 " +
			"		id_prj_projeto as projeto, 				 " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"       to_number(to_char(data, 'YYYY')) as ano, " +
			"		to_number(to_char(data, 'MM')) as mes    "+
			"from vw_lancamento_recurso_humano			 	 " +
			")a                                              " +
			"where 0 = 0 " + where + 
			"group by ano, mes                               " +
			"order by ano, mes";			                      
	}

	public String getAprov_mensal() {
		return aprov_mensal;
	}

	public void setAprov_mensal(String where) {
		this.aprov_mensal = 
			"select to_char(mes) || '/' || to_char(ano) as periodo, " +
			"       sum(nvl(valor, 0)) as valor               " +
			"from( " +
			"	select e.sigla,					                                                     " +
			"		to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||			 " +
			"			to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'MM') || '/' ||	 " +
			"		to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||to_char	 " +
			"			(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY') as periodo,		 " +
			"		a.valor_aprovador as valor,														 " +
			"		b.id_projeto as projeto,														 " +
			"		b.id as ciclo,																	 " +
			"		a.id_rubrica_menor,																 " +
			"		to_number(to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||  " +
			"			to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY'))  as ano, " +
			"		to_number(to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||	 " +
			"			to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'MM'))  as mes,	 " +
			"		add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||					 " +
			"			to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1) as data			 " +
			"	from lancamento_fiscal a,															 " +
			"		 prj_ciclo_projeto b,															 " +
			"		 ciclo_projeto d,																 " +
			"		 ciclo e																		 " +
			"	where a.id_prj_ciclo_projeto = b.id and												 " +
			"		  d.id_prj_ciclo_projeto = b.id and												 " +
			"      	  d.id_ciclo = e.id																 " +
			") a                                             										 " +
			"where 0 = 0 " + where + 
			"group by ano, mes " +
			"order by ano, mes";			                      	                      
		}

	
	public String getPrevisao_ciclo() {
		return previsao_ciclo;
	}

	public void setPrevisao_ciclo(String where) {
		this.previsao_ciclo = 		
			"select sigla as periodo, sum(valor) as previsao " +
			"from (                                          " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_previsao_recurso_fisico                 " +
			"union All                                       " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_previsao_recurso_humano			 	 " +
			"where proponente_paga = 'S'                     " +
			") a                                             " +
			"where 0 = 0 " + where + 
			"group by sigla                                  " +
			"order by sigla";
	}

	public String getReal_ciclo() {
		return real_ciclo;
	}

	public void setReal_ciclo(String where) {
		this.real_ciclo = 		  
			"select sigla as periodo, sum(valor) as real      " +
			"from (                                          " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_lancamento_recurso_fisico                 " +
			"union All                                       " +
			"select sigla, periodo, valor, data,             " +
			"       id_prj_projeto as projeto,               " +
			"       id_prj_ciclo_projeto as ciclo,           " +
			"       id_rubrica_menor,                        " +
			"	    to_number(to_char(data, 'YYYY')) as ano, " +
			"       to_number(to_char(data, 'MM')) as mes    " +
			"from vw_lancamento_recurso_humano			 	 " +
			") a                                             " +
			"where 0 = 0 " + where + 
			"group by sigla                                  " +
			"order by sigla";
	}
	
	public String getAprov_ciclo() {
		return aprov_ciclo;
	}
	
	public void setAprov_ciclo(String where) {
		this.aprov_ciclo = 
			"select sigla as periodo, sum(nvl(valor, 0)) as vl_aprovado " +
			"from( " +
			"	select e.sigla,																        " +
			"		to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||			" +
			"			to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'MM') || '/' ||	" +
			"		to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||to_char	" +
			"			(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY') as periodo,		" +
			"		a.valor_aprovador as valor,														" +
			"		b.id_projeto as projeto,														" +
			"		b.id as ciclo,																	" +
			"		a.id_rubrica_menor,																" +
			"		add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||					" +
			"			to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1) as data			" +
			"	from lancamento_fiscal a,															" +
			"		 prj_ciclo_projeto b,															" +
			"		 ciclo_projeto d,																" +
			"		 ciclo e																		" +
			"	where a.id_prj_ciclo_projeto = b.id and												" +
			"		  d.id_prj_ciclo_projeto = b.id and												" +
			"      	  d.id_ciclo = e.id																" +
			") a                                             										" +
			"where 0 = 0 " + where + 
			"group by sigla                                										   " +
			"order by sigla";			                      		  
	}
	
}
