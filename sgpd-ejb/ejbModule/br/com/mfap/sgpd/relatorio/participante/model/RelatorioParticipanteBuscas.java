package br.com.mfap.sgpd.relatorio.participante.model;

public class RelatorioParticipanteBuscas {
	
	private String geral_prev;
	private String mensal_prev;
	private String anual_prev;
	private String ciclo_prev;
	
	private String geral_real;
	private String mensal_real;
	private String anual_real;
	private String ciclo_real;
	
	
	private String retreave_ciclos;
	
	public RelatorioParticipanteBuscas(){
	}
	
	public String getGeral_prev() { return geral_prev; }
	public void setGeral_prev(String where) {
		this.geral_prev = 
				"select to_char(a.id_prj_projeto), a.custo_hora,    " +
				"	 b.razao_social , sum(a.valor) as valor,        " +
				"	 sum(a.valor) / a.custo_hora as horas, d.nome  	" +
				"from												" +
				"	vw_previsao_recurso_humano a,					" +
				"	prj_entidade b,									" +
				"	prj_pessoa c,                                   " +
				"   prj_projeto d									" +
				"where											    " +
				"	a.id_entidade_empregadora = b.id and			" +
				"	a.id_pessoa = c.id and                          " +
				"	d.id = a.id_prj_projeto  and					" +
				"	a.proponente_paga = 'S' and a.valor > 0	" + where + "              " +
				"group by a.id_prj_projeto, a.custo_hora,			" +
				"b.razao_social, d.nome		           			    " ;
	}	
		
	public String getMensal_prev() { return mensal_prev; }
	public void setMensal_prev(String where) {
		this.mensal_prev = "" +
				"select to_char(mes) || '/' || to_char(ano) as periodo,			  		" +
				"	sum(valor) as valor, sum(horas) as horas			          		" +
				"from (															  		" +
				"	select a.id_prj_projeto, a.custo_hora,							  	" +
				"	 	a.id_prj_projeto_participante, b.id , sum(a.valor) as valor, 	" +
				"	 	sum(a.valor) / a.custo_hora as horas,						  	" +
				"    	to_number(to_char(a.data, 'YYYY')) as ano, 				  		" +
				"	 	to_number(to_char(a.data, 'MM')) as mes, a.data, a.id_pessoa    " +
				"	from																" +
				"		vw_previsao_recurso_humano a,								    " +
				"		prj_entidade b,												    " +
				"		prj_pessoa c												    " +
				"	where																" +
				"		a.id_entidade_empregadora = b.id and					      	" +
				"		a.id_pessoa = c.id and										  	" +
				"		a.proponente_paga = 'S' and a.valor > 0						  	" +
				"	group by a.id_prj_projeto, a.custo_hora,						  	" +
				"	a.id_prj_projeto_participante, b.id, a.data, a.id_pessoa			" +
				") a where 0 = 0 " + where + "  group by mes, ano  order by mes, ano    " ;			
	}	
	
	public String getAnual_prev() { return anual_prev; }
	public void setAnual_prev(String where) {
		this.anual_prev = 
				"select to_char(ano) as periodo,			  							" +
				"	sum(valor) as valor, sum(horas) as horas			          		" +
				"from (															  		" +
				"	select a.id_prj_projeto,a.custo_hora,							  	" +
				"	 	a.id_prj_projeto_participante, b.id , sum(a.valor) as valor, 	" +
				"	 	sum(a.valor) / a.custo_hora as horas,						  	" +
				"    	to_number(to_char(a.data, 'YYYY')) as ano, 				  		" +
				"	 	to_number(to_char(a.data, 'MM')) as mes, a.data, a.id_pessoa    " +
				"	from																" +
				"		vw_previsao_recurso_humano a,								    " +
				"		prj_entidade b,												    " +
				"		prj_pessoa c												    " +
				"	where																" +
				"		a.id_entidade_empregadora = b.id and					      	" +
				"		a.id_pessoa = c.id and										  	" +
				"		a.proponente_paga = 'S' and a.valor > 0						  	" +
				"	group by a.id_prj_projeto, a.custo_hora,						  	" +
				"	a.id_prj_projeto_participante, b.id, a.data, a.id_pessoa			" +
				") a where 0 = 0 " + where + "  group by ano  order by ano    			";
	}	

	public String getCiclo_prev() { return ciclo_prev; }
	public void setCiclo_prev(String where) {
		this.ciclo_prev = 
				"select a.sigla as periodo,			  							        " +
				"	sum(valor) as valor, sum(horas) as horas			          		" +
				"from (															  		" +
				"	select a.id_prj_projeto,a.custo_hora,							  	" +
				"	 	a.id_prj_projeto_participante, b.id , sum(a.valor) as valor, 	" +
				"	 	sum(a.valor) / a.custo_hora as horas,						  	" +
				"    	to_number(to_char(a.data, 'YYYY')) as ano, 				  		" +
				"	 	to_number(to_char(a.data, 'MM')) as mes, a.sigla, 			    " +
				"       a.id_pessoa, a.data                                             " +
				"	from																" +
				"		vw_previsao_recurso_humano a,								    " +
				"		prj_entidade b,												    " +
				"		prj_pessoa c												    " +
				"	where																" +
				"		a.id_entidade_empregadora = b.id and					      	" +
				"		a.id_pessoa = c.id and										  	" +
				"		a.proponente_paga = 'S' and a.valor > 0						  	" +
				"	group by a.id_prj_projeto, a.custo_hora,						  	" +
				"	a.id_prj_projeto_participante, b.id, a.data, a.sigla, a.id_pessoa  	" +
				") a where 0 = 0 " + where + "  group by a.sigla  order by a.sigla    	";
	}	

	public String getGeral_real() { return geral_real; }
	public void setGeral_real(String where) {
		this.geral_real = 
			"select to_char(a.id_prj_projeto),a.custo_hora,   " +
			"	 b.razao_social , sum(a.valor) as valor,      " +
			"	 sum(a.valor) / a.custo_hora as horas, d.nome " +
			"from											  " +
			"	vw_lancamento_recurso_humano a,				  " +
			"	prj_entidade b,								  " +
			"	prj_pessoa c,                                 " +
			"   prj_projeto d								  " +
			"where											  " +
			"	a.id_entidade_empregadora = b.id and		  " +
			"	a.id_pessoa = c.id and						  " +
			"	d.id = a.id_prj_projeto  and				  " +
			"	a.valor > 0	" + where + "          			  " +
			"group by a.id_prj_projeto, a.custo_hora,		  " +
			"b.razao_social, d.nome		  	      			  " ;
	}	
		
	public String getMensal_real() { return mensal_real; }
	public void setMensal_real(String where) {
		this.mensal_real = 
				"select to_char(mes) || '/' || to_char(ano) as periodo,			  		" +
				"	sum(valor) as valor, sum(horas) as horas			          		" +
				"from (															  		" +
				"	select a.id_prj_projeto,a.custo_hora,							  	" +
				"	 	a.id_prj_projeto_participante, b.id , sum(a.valor) as valor, 	" +
				"	 	sum(a.valor) / a.custo_hora as horas,						  	" +
				"    	to_number(to_char(a.data, 'YYYY')) as ano, 				  		" +
				"	 	to_number(to_char(a.data, 'MM')) as mes, a.data, a.id_pessoa    " +
				"	from																" +
				"		vw_lancamento_recurso_humano a,								    " +
				"		prj_entidade b,												    " +
				"		prj_pessoa c												    " +
				"	where																" +
				"		a.id_entidade_empregadora = b.id and					      	" +
				"		a.id_pessoa = c.id and										  	" +
				"		a.valor > 0						  								" +
				"	group by a.id_prj_projeto, a.custo_hora,						  	" +
				"	a.id_prj_projeto_participante, b.id, a.data, a.id_pessoa			" +
				") a where 0 = 0 " + where + "  group by mes, ano  order by mes, ano    " ;			
	}	
	
	public String getAnual_real() { return anual_real; }
	public void setAnual_real(String where) {
		this.anual_real = 
				"select to_char(ano) as periodo,			  							" +
				"	sum(valor) as valor, sum(horas) as horas			          		" +
				"from (															  		" +
				"	select a.id_prj_projeto,a.custo_hora,							  	" +
				"	 	a.id_prj_projeto_participante, b.id , sum(a.valor) as valor, 	" +
				"	 	sum(a.valor) / a.custo_hora as horas,						  	" +
				"    	to_number(to_char(a.data, 'YYYY')) as ano, 				  		" +
				"	 	to_number(to_char(a.data, 'MM')) as mes , a.data, a.id_pessoa   " +
				"	from																" +
				"		vw_lancamento_recurso_humano a,								    " +
				"		prj_entidade b,												    " +
				"		prj_pessoa c												    " +
				"	where																" +
				"		a.id_entidade_empregadora = b.id and					      	" +
				"		a.id_pessoa = c.id and										  	" +
				"		a.valor > 0						  							    " +
				"	group by a.id_prj_projeto, a.custo_hora,						  	" +
				"	a.id_prj_projeto_participante, b.id, a.data, a.id_pessoa			" +
				") a where 0 = 0 " + where + "  group by ano  order by ano    			";
	}	

	public String getCiclo_real() { return ciclo_real; }
	public void setCiclo_real(String where) {
		this.ciclo_real = 
				"select a.sigla as periodo,			  							        " +
				"	sum(valor) as valor, sum(horas) as horas			          		" +
				"from (															  		" +
				"	select a.id_prj_projeto,a.custo_hora,							  	" +
				"	 	a.id_prj_projeto_participante, b.id , sum(a.valor) as valor, 	" +
				"	 	sum(a.valor) / a.custo_hora as horas,						  	" +
				"    	to_number(to_char(a.data, 'YYYY')) as ano, 				  		" +
				"	 	to_number(to_char(a.data, 'MM')) as mes, a.data, a.sigla, a.id_pessoa " +
				"	from																" +
				"		vw_lancamento_recurso_humano a,								    " +
				"		prj_entidade b,												    " +
				"		prj_pessoa c												    " +
				"	where																" +
				"		a.id_entidade_empregadora = b.id and					      	" +
				"		a.id_pessoa = c.id and										  	" +
				"		a.valor > 0						  								" +
				"	group by a.id_prj_projeto, a.custo_hora,						  	" +
				"	a.id_prj_projeto_participante, b.id, a.data, a.sigla, a.id_pessoa  	" +
				") a where 0 = 0 " + where + "  group by a.sigla  order by a.sigla    	";
	}	

	
	
	public String getRetreave_ciclos() { return retreave_ciclos; }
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
	
}
