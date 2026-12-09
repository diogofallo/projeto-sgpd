package br.com.mfap.sgpd.relatorio.td_pub.model;

public class RelatorioTdPubBuscas {
	
	private String find_titularizacao;
	private String find_capacitacao;
	private String find_publicacao;
	

	public RelatorioTdPubBuscas(){}

	public String getFind_titularizacao() { return find_titularizacao; }
	public void setFind_titularizacao(String where) {
		this.find_titularizacao = 
				"select b.nome, c.descricao, to_char(a.data_conclusao,'yyyy') as ano, d.sigla " +
				"from titularizacao a,												   		  " +
				"	  prj_pessoa b,													   		  " +
				"	  prj_titulo_capacitacao c,										          " +
				"	  prj_entidade d,												          " +
				"	  prj_ciclo_projeto e,											          " +
				"	  ciclo_projeto f												          " +
				"where a.id_prj_pessoa = b.id and									          " +
				"	   a.id_prj_tit_capacitacao = c.id and							          " +
				"	   a.id_prj_entidade = d.id and									          " +
				"	   a.id_prj_ciclo_projeto = e.id and                                      " +
				"	   f.id_prj_ciclo_projeto = e.id " + where + "				              " +
				"order by ano";
	}

	public String getFind_capacitacao() { return find_capacitacao; }
	public void setFind_capacitacao(String where) {
		this.find_capacitacao = 
				"select b.descricao,                                         " +
				"       sum(a.numero_colaboradores) as numero_colaboradores, " +
				"       sum(a.numero_horas * a.numero_colaboradores) as numero_horas					 " +
				"from lancamento_capacitacao a,								 " +
				"	  tipo_capacitacao b,   								 " +
				"	  ciclo_projeto c,										 " +
				"	  prj_ciclo_projeto d									 " +
				"where	a.id_tipo_capacitacao = b.id and					 " +
				"		a.id_prj_ciclo_projeto = d.id and					 " +
				"		c.id_prj_ciclo_projeto = d.id " + where + "			 " +
				"group by b.id, b.descricao                                  " +
				"order by b.id";
	}

	public String getFind_publicacao() { return find_publicacao; }
	public void setFind_publicacao(String where) {
		this.find_publicacao = 
				"select " +
				"   to_char(add_months(to_date('01/'||to_char(c.data_inicio, 'MM')||'/'||to_char(c.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'MM') || '/' || " +  
                "   to_char(add_months(to_date('01/'||to_char(c.data_inicio, 'MM')||'/'||to_char(c.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY') as periodo,	" +
				"	a.origem as tipo, a.evento, a.local, a.artigo	 " +
				"from publicacoes a,								 " +
				"	  prj_ciclo_projeto d,							 " +
				"	  ciclo_projeto c								 " +
				"where a.id_prj_ciclo_projeto = d.id and			 " +
				"	   c.id_prj_ciclo_projeto = d.id " + where + "	 " +
				"order by add_months(c.data_inicio, a.mes - 1)		 ";
	}
	
}
