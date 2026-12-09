package br.com.mfap.sgpd.relatorio.financeiro.model;

public class RelatorioFinanceiroBuscas {
	private String previsao_rh_mensal;
	private String real_rh_mensal;
	private String previsao_fisico_mensal;
	private String real_fisico_mensal;

	private String previsao_fisico_anual;
	private String previsao_rh_anual;
	private String real_fisico_anual;
	private String real_rh_anual;
	
	private String previsao_fisico_ciclo;
	private String previsao_rh_ciclo;
	private String real_fisico_ciclo;
	private String real_rh_ciclo;
	
	private String retreave_ciclos;
	
	public RelatorioFinanceiroBuscas(){}
	
	public String getRetreave_ciclos() { return retreave_ciclos; }

	public void setRetreave_ciclos(int proj, int grupo, int ciclo) {
		this.retreave_ciclos = 
	  			"select a.sigla, b.Data_Inicio                         " +
	            "from ciclo a, ciclo_Projeto b, prj_ciclo_Projeto c " +
	            "where a.id = b.id_ciclo and                        " +
	            "      b.id_prj_ciclo_Projeto = c.id ";
		if (proj > 0){
			this.retreave_ciclos = this.retreave_ciclos +
			       " and c.id_projeto = " + String.valueOf(proj);
		}
		if (ciclo > 0){
			this.retreave_ciclos = this.retreave_ciclos +
			       " and b.id = " + String.valueOf(ciclo);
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

	
	public String getPrevisao_fisico_anual() { return previsao_fisico_anual; }
	public void setPrevisao_fisico_anual(String where) {
		this.previsao_fisico_anual = 
			"select to_char(ano) as periodo,                                                          " +
			  "       sum(investimento) as investimento, sum(despesa) as despesa                      " +
			  "from (                                                                                 " +
			  "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, id_rubrica_menor,     " +
			  "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
			  "       Case when id_tipo_centro_custo = 1 then sum(valor) else 0 end as investimento,  " +
			  "       Case when id_tipo_centro_custo = 2 then sum(valor) else 0 end as despesa, data, " +
			  "       id_classe_contabil                                                              " +
			  "from vw_previsao_recurso_fisico                                                        " +
			  "group by id_prj_projeto, id_prj_ciclo_projeto, data, id_tipo_centro_custo, id_rubrica_menor, id_classe_contabil " +
			  ") a where 0 = 0 " + where + "   group by ano   order by ano                            ";
	}

	public String getPrevisao_rh_anual() { return previsao_rh_anual; }
	public void setPrevisao_rh_anual(String where) {
		this.previsao_rh_anual = 
			"select to_char(ano) as periodo,                                 " +
		      "       sum(propria) as propria, sum(terceiro) as terceiro                              " +
		      "from (                                                                                 " +
		      "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, id_rubrica_menor,     " +
		      "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
		      "       Case when Proprio = 'S' then sum(valor) else 0 end as propria,                  " +
		      "       Case when Proprio = 'N' then sum(valor) else 0 end as terceiro, data,           " +
			  "       id_classe_contabil                                                              " +
		      "from vw_previsao_recurso_humano                                                        " +
		      "where proponente_paga = 'S'                                                            " +
		      "group by id_prj_projeto, id_prj_ciclo_projeto, data, Proprio, id_rubrica_menor, id_classe_contabil " +
		      ") a where 0 = 0 " + where + "  group by ano  order by ano                    ";
	}

	public String getReal_fisico_anual() { return real_fisico_anual; }
	public void setReal_fisico_anual(String where) {
		this.real_fisico_anual = 
			"select to_char(ano) as periodo,                                 " +
	      	  "       sum(investimento) as investimento, sum(despesa) as despesa                      " +
	      	  "from (                                                                                 " +
	      	  "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, id_rubrica_menor,     " +
	      	  "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
	      	  "       Case when id_tipo_centro_custo = 1 then sum(valor) else 0 end as investimento,  " +
	      	  "       Case when id_tipo_centro_custo = 2 then sum(valor) else 0 end as despesa, data, " +
			  "       id_classe_contabil                                                              " +
	      	  "from vw_lancamento_recurso_fisico                                                      " +
	      	  "group by id_prj_projeto, id_prj_ciclo_projeto, data, id_tipo_centro_custo, id_rubrica_menor, id_classe_contabil " +
	      	  ") a where 0 = 0 " + where + "  group by ano  order by ano                    ";
	}

	public String getReal_rh_anual() { return real_rh_anual; }
	public void setReal_rh_anual(String where) {
		this.real_rh_anual = 
			"select to_char(ano) as periodo,                                 " +
	          "       sum(propria) as propria, sum(terceiro) as terceiro                              " +
	          "from (                                                                                 " +
	          "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, id_rubrica_menor,     " +
	          "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
	          "       Case when Proprio = 'S' then sum(valor) else 0 end as propria,                  " +
	          "       Case when Proprio = 'N' then sum(valor) else 0 end as terceiro, data,           " +
			  "       id_classe_contabil                                                              " +
	          "from vw_lancamento_recurso_humano                                                      " +
	          "group by id_prj_projeto, id_prj_ciclo_projeto, data, Proprio, id_rubrica_menor, id_classe_contabil " +
	          ") a where 0 = 0 " + where + "  group by ano  order by ano                    ";
	}


	public String getPrevisao_rh_mensal() { return previsao_rh_mensal; }
	public void setPrevisao_rh_mensal(String where) {
		this.previsao_rh_mensal = 
			  "select to_char(mes) || '/' || to_char(ano) as periodo,                                 " +
		      "       sum(propria) as propria, sum(terceiro) as terceiro                              " +
		      "from (                                                                                 " +
		      "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, id_rubrica_menor,     " +
		      "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
		      "       Case when Proprio = 'S' then sum(valor) else 0 end as propria,                  " +
		      "       Case when Proprio = 'N' then sum(valor) else 0 end as terceiro, data,           " +
			  "       id_classe_contabil                                                              " +
		      "from vw_previsao_recurso_humano                                                        " +
		      "where proponente_paga = 'S'                                                            " +
		      "group by id_prj_projeto, id_prj_ciclo_projeto, data, Proprio, id_rubrica_menor, id_classe_contabil " +
		      ") a where 0 = 0 " + where + "  group by ano, mes  order by ano, mes                    ";
	}
	public String getReal_rh_mensal() { return real_rh_mensal; }
	public void setReal_rh_mensal(String where) {
		this.real_rh_mensal = 
			  "select to_char(mes) || '/' || to_char(ano) as periodo,                                 " +
	          "       sum(propria) as propria, sum(terceiro) as terceiro                              " +
	          "from (                                                                                 " +
	          "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, id_rubrica_menor,     " +
	          "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
	          "       Case when Proprio = 'S' then sum(valor) else 0 end as propria,                  " +
	          "       Case when Proprio = 'N' then sum(valor) else 0 end as terceiro, data,           " +
			  "       id_classe_contabil                                                              " +
	          "from vw_lancamento_recurso_humano                                                      " +
	          "group by id_prj_projeto, id_prj_ciclo_projeto, data, Proprio, id_rubrica_menor, id_classe_contabil " +
	          ") a where 0 = 0 " + where + "  group by ano, mes  order by ano, mes                    ";
	}

	public String getPrevisao_fisico_mensal() { return previsao_fisico_mensal; }
	public void setPrevisao_fisico_mensal(String where) {
		this.previsao_fisico_mensal =
			  "select to_char(mes) || '/' || to_char(ano) as periodo,                                 " +
			  "       sum(investimento) as investimento, sum(despesa) as despesa                      " +
			  "from (                                                                                 " +
			  "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, id_rubrica_menor,     " +
			  "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
			  "       Case when id_tipo_centro_custo = 1 then sum(valor) else 0 end as investimento,  " +
			  "       Case when id_tipo_centro_custo = 2 then sum(valor) else 0 end as despesa, data, " +
			  "       id_classe_contabil                                                              " +
			  "from vw_previsao_recurso_fisico                                                        " +
			  "group by id_prj_projeto, id_prj_ciclo_projeto, data, id_tipo_centro_custo, id_rubrica_menor, id_classe_contabil " +
			  ") a where 0 = 0 " + where + "   group by ano, mes   order by ano, mes                  ";

	}
	public String getReal_fisico_mensal() { return real_fisico_mensal; }
	public void setReal_fisico_mensal(String where) {
		this.real_fisico_mensal = 
			  "select to_char(mes) || '/' || to_char(ano) as periodo,                                 " +
	      	  "       sum(investimento) as investimento, sum(despesa) as despesa                      " +
	      	  "from (                                                                                 " +
	      	  "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, id_rubrica_menor,     " +
	      	  "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
	      	  "       Case when id_tipo_centro_custo = 1 then sum(valor) else 0 end as investimento,  " +
	      	  "       Case when id_tipo_centro_custo = 2 then sum(valor) else 0 end as despesa, data, " +
			  "       id_classe_contabil                                                              " +
	      	  "from vw_lancamento_recurso_fisico                                                      " +
	      	  "group by id_prj_projeto, id_prj_ciclo_projeto, data, id_tipo_centro_custo, id_rubrica_menor, id_classe_contabil " +
	      	  ") a where 0 = 0 " + where + "  group by ano, mes  order by ano, mes                    ";
	}


	
	public String getPrevisao_fisico_ciclo() {
		return previsao_fisico_ciclo;
	}

	public void setPrevisao_fisico_ciclo(String where) {
		this.previsao_fisico_ciclo = 
			"select sigla as periodo,                                 " +
			  "       sum(investimento) as investimento, sum(despesa) as despesa                      " +
			  "from (                                                                                 " +
			  "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, sigla, id_rubrica_menor, " +
			  "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
			  "       Case when id_tipo_centro_custo = 1 then sum(valor) else 0 end as investimento,  " +
			  "       Case when id_tipo_centro_custo = 2 then sum(valor) else 0 end as despesa, data, " +
			  "       id_classe_contabil                                                              " +
			  "from vw_previsao_recurso_fisico                                                        " +
			  "group by id_prj_projeto, id_prj_ciclo_projeto, data, id_tipo_centro_custo, sigla, id_rubrica_menor, id_classe_contabil " +
			  ") a where 0 = 0 " + where + "   group by sigla   order by sigla                  ";
	}

	public String getPrevisao_rh_ciclo() {
		return previsao_rh_ciclo;
	}

	public void setPrevisao_rh_ciclo(String where) {
		this.previsao_rh_ciclo = 
			"select sigla as periodo,                                 " +
		      "       sum(propria) as propria, sum(terceiro) as terceiro                              " +
		      "from (                                                                                 " +
		      "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, sigla, id_rubrica_menor, " +
		      "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
		      "       Case when Proprio = 'S' then sum(valor) else 0 end as propria,                  " +
		      "       Case when Proprio = 'N' then sum(valor) else 0 end as terceiro, data,           " +
			  "       id_classe_contabil                                                              " +
		      "from vw_previsao_recurso_humano                                                        " +
		      "where proponente_paga = 'S'                                                            " +
		      "group by id_prj_projeto, id_prj_ciclo_projeto, data, Proprio, sigla, id_rubrica_menor, id_classe_contabil " +
		      ") a where 0 = 0 " + where + "  group by sigla  order by sigla                    ";
	}

	public String getReal_fisico_ciclo() {
		return real_fisico_ciclo;
	}

	public void setReal_fisico_ciclo(String where) {
		this.real_fisico_ciclo = 
			"select sigla as periodo,                                 " +
	      	  "       sum(investimento) as investimento, sum(despesa) as despesa                      " +
	      	  "from (                                                                                 " +
	      	  "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, sigla, id_rubrica_menor, " +
	      	  "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
	      	  "       Case when id_tipo_centro_custo = 1 then sum(valor) else 0 end as investimento,  " +
	      	  "       Case when id_tipo_centro_custo = 2 then sum(valor) else 0 end as despesa, data, " +
			  "       id_classe_contabil                                                              " +
	      	  "from vw_lancamento_recurso_fisico                                                      " +
	      	  "group by id_prj_projeto, id_prj_ciclo_projeto, data, id_tipo_centro_custo, sigla, id_rubrica_menor, id_classe_contabil " +
	      	  ") a where 0 = 0 " + where + "  group by sigla  order by sigla                    ";
	}

	public String getReal_rh_ciclo() {
		return real_rh_ciclo;
	}

	public void setReal_rh_ciclo(String where) {
		this.real_rh_ciclo = 
			"select sigla as periodo,                                 " +
	          "       sum(propria) as propria, sum(terceiro) as terceiro                              " +
	          "from (                                                                                 " +
	          "select id_prj_projeto as projeto, id_prj_ciclo_projeto as ciclo, sigla, id_rubrica_menor, " +
	          "       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes, " + 
	          "       Case when Proprio = 'S' then sum(valor) else 0 end as propria,                  " +
	          "       Case when Proprio = 'N' then sum(valor) else 0 end as terceiro, data,           " +
			  "       id_classe_contabil                                                              " +
	          "from vw_lancamento_recurso_humano                                                      " +
	          "group by id_prj_projeto, id_prj_ciclo_projeto, data, Proprio, sigla, id_rubrica_menor, id_classe_contabil " +
	          ") a where 0 = 0 " + where + "  group by sigla  order by sigla                    ";
	}
	
	

}
