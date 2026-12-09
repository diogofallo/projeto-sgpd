package br.com.mfap.sgpd.relatorio.entidade.model;

public class RelatorioEntidadeBuscas {
	private String find_entidades;
	
	public RelatorioEntidadeBuscas(){}

	public String getFind_entidades() { return find_entidades; }
	public void setFind_entidades(String where) {
		this.find_entidades = 
			"Select a.id as projeto, a.nome as nome_projeto, g.id as entidade,	   " +
			"   g.razao_social as nome_entidade, g.cnpj, e.nome as Coodernador,	   " +
			"   a.duracao as duracaoProj, nvl(to_char(min(d.data_inicio),          " +
			"	'DD/MM/YYYY'), 'Sem Previsão') as data_inicio,	                   " +
			"   f.total,g.sigla as sigla_ent 								       " +
			"From Prj_Projeto a,												   " +
			"     Prj_Projeto_Participante b,									   " +
			"	  Prj_Ciclo_Projeto c,                                      	   " +
			"     Ciclo_Projeto d,                                          	   " +
			"	  Prj_Pessoa e,													   " +
			"(select id_projeto, sum(total) as total from (						   " +
			"	   select id_projeto, sum(a.custo_hora * b.quantidade) as total    " +
			"	   from 													       " +
			"		  prj_projeto_participante a, prj_projeto_desemb_particip b    " +
			"	   where a.id = b.id_participante and b.quantidade is not null and " +
			"		     a.custo_hora is not null                                  " +
			"	   group by a.id_projeto										   " +
			"	   union all													   " +
			"	   select 														   " +
			"		  id_projeto,  sum(custo_total) as total				       " +
			"	   from 														   " +
			"		  prj_projeto_recurso										   " +
			"	   group by id_projeto) xyz 									   " +
			"group by id_projeto) f,											   " +
			"	   prj_entidade g,												   " +
			"	   prj_projeto_entidade h                                   	   " +
			"Where a.id = b.id_projeto   and									   " +
			"      a.id = c.id_projeto   and									   " +
			"      e.id = b.id_pessoa    and									   " +
			"      f.id_projeto = a.id   and									   " +
			"      a.id  = h.id_projeto	 and									   " +
			"      g.id  = h.id_entidade and                                       " +
			"	   c.id_projeto = d.id_prj_ciclo_projeto (+) and		           " +
			"      b.id_funcao_participante = 1									   " +
			" " + where + "														   " +
			"group by a.id, g.id, a.nome, e.nome, a.duracao, g.razao_social,	   " +
			"f.total, g.cnpj, g.sigla											   " +
			"order by g.razao_social											   ";
	}	
}
