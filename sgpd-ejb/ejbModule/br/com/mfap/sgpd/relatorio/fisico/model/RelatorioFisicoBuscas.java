package br.com.mfap.sgpd.relatorio.fisico.model;

public class RelatorioFisicoBuscas {
	private String fisico;
	
	public RelatorioFisicoBuscas() {
	}

	public String getFisico() { 
		return fisico; 
	}
	
	public void setFisico(String where) {
		this.fisico = 
			"select to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1), 'MM') || '/' || " +
		    "       to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1), 'YYYY') as periodo, " +
		    "       to_char(b.numero_ciclo) as ciclo, to_char(a.numero_etapa) as etapa, nvl(c.valor_previsto, 0) as previsto, " +
		    "       nvl(c.valor_realizado, 0) as realizado, a.nome, a.texto_produto, a.descricao " +
		    "from prj_etapa_projeto a, prj_ciclo_projeto b, prj_cronograma_fisico c, ciclo_projeto d " +
		    "where a.id_ciclo = b.id and " +
		    "       c.id_etapa = a.id and " +
		    "       d.id_prj_ciclo_projeto = b.id " + where +
		    "order by b.numero_ciclo, a.numero_etapa, c.mes";
	}
}
