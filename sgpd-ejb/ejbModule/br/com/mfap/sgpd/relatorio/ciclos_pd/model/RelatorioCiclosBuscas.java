package br.com.mfap.sgpd.relatorio.ciclos_pd.model;

public class RelatorioCiclosBuscas {
private String ciclo;
	
	public RelatorioCiclosBuscas() {
	}

	public String getCiclo() { 
		return ciclo; 
	}
	
	public void setCiclo(String where) {
		this.ciclo = 
			"select to_date('01/' || to_char(dt_ini_rol, 'MM') || '/' || to_char(dt_ini_rol, 'YYYY')) as dt_ini_rol, " +
			"       add_months(to_date('01/' || to_char(dt_fim_rol, 'MM') || '/' || to_char(dt_fim_rol, 'YYYY')), 1) - 1 as dt_fim_rol, " +
			"       to_date('01/' || to_char(dt_ini_ofic_prog, 'MM') || '/' || to_char(dt_ini_ofic_prog, 'YYYY')) as dt_ini_ofic_prog, " +
			"       add_months(to_date('01/' || to_char(dt_fim_ofic_prog, 'MM') || '/' || to_char(dt_fim_ofic_prog, 'YYYY')), 1) - 1 as dt_fim_ofic_prog, " +
			"       a.perc_pd, a.perc_ee,   			" +
			"	    a.perc_fndct, a.perc_epe, to_char(a.data_base), a.sigla, f.nome, f.cpf, f.data_nascimento, b.data_inicio,   " +
			"	    b.data_fim, e.dt_prim_submissao, e.prot_prim_submissao, e.dt_seg_submissao, e.prot_seg_submissao,			" +
			"	    c.data, c.numero, d.proposta_recebida_interna, d.proposta_recebida_externa, d.proposta_aprovada_interna,	" +
			"	    d.proposta_aprovada_externa, d.submissao1_enviados_novos, d.submissao1_enviados_anda, 						" +
			"	    d.submissao1_aprovados_novos, d.submissao1_aprovados_anda, d.submissao1_reprovados_novos, 					" +
			"	    d.submissao1_reprovados_anda, d.submissao1_revisao_novos, d.submissao1_revisao_anda,   						" +
			"	    d.submissao2_enviados_novos, d.submissao2_enviados_anda, d.submissao2_aprovados_novos,						" +
			"	    d.submissao2_aprovados_anda, d.submissao2_reprovados_novos, d.submissao2_reprovados_anda, 					" +
			"	    d.execucao_projetos_novos, d.execucao_projetos_anda 														" +
			"from ciclo a, ciclo_coord b, ciclo_despacho c, ciclo_submissao d, ciclo_processo e, prj_pessoa f 				" +
			"where a.id = b.id_ciclo (+) and 																				" +
			"      a.id = c.id_ciclo (+) and 																				" +
			"      a.id = d.id_ciclo (+) and 																				" +
			"      a.id = e.id_ciclo (+) and 																				" +
			"      b.id_participante = f.id (+)" + where;
	}

}
