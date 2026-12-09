package br.com.mfap.sgpd.relatorio.resumo.model;

public class RelatorioResumoBuscas {
	private String dadosproj;
	private String dadosgeral;
	private String dadosciclo;
	public String getDadosproj() {
		return dadosproj;
	}
	public void setDadosproj(String where) {
		this.dadosproj = 
			"select titulo, nome, a.coordenador, a.gerente, duracao " +
			"from ( " +
			" select a.id as id_projeto, a.nome, a.titulo, a.duracao, d.nome as coordenador, e.nome as gerente " +
			" from prj_projeto a, prj_projeto_participante b, prj_projeto_participante c, prj_pessoa d, prj_pessoa e " +
			" where a.id = b.id_projeto and " +
			"       a.id = c.id_projeto and " +
			"       b.id_pessoa = d.id and " +
			"       c.id_pessoa = e.id and " +
			"       b.id_funcao_participante = 1 and " +
			"       c.id_funcao_participante = 3 " +
			") a " +
			"where rownum < 2" + where;
	}
	public String getDadosgeral() {
		return dadosgeral;
	}
	public void setDadosgeral(String where) {
		this.dadosgeral = 
			"select tipo, razao_social, sum(total) as total " +
            "from ( " +
            " select a.id_prj_projeto as id_projeto, a.id_prj_projeto_entidade, nvl(c.descricao, 'Proponente') as tipo, d.razao_social, sum(nvl(a.valor, 0)) as total " +
            " from vw_previsao_rec_fisico_tot a, prj_projeto_entidade b, prj_funcao_entidade c, prj_entidade d " +
            " where a.id_prj_projeto_entidade = b.id and " +
            "       b.id_funcao_entidade = c.id (+) and " +
            "       b.id_entidade = d.id " +
            " group by a.id_prj_projeto, a.id_prj_projeto_entidade, c.descricao, d.razao_social " +
            " union " +
            " select a.id_prj_projeto as id_projeto, a.id_projeto_entidade, nvl(c.descricao, 'Proponente'), d.razao_social, sum(nvl(a.valor, 0)) as total " +
            " from vw_previsao_recurso_humano a, prj_projeto_entidade b, prj_funcao_entidade c, prj_entidade d " +
            " where a.id_projeto_entidade = b.id and " +
            "       b.id_funcao_entidade = c.id (+) and " +
            "       b.id_entidade = d.id " +
            " group by a.id_prj_projeto, a.id_projeto_entidade, c.descricao, d.razao_social " +
            " ) a " +
            "where 0 = 0 " + where +
            " group by tipo, razao_social";
	}
	public String getDadosciclo() {
		return dadosciclo;
	}
	public void setDadosciclo(String where) {
		this.dadosciclo =
			"select tipo, razao_social, sum(total) as total, sigla, odi, ods, cci, ccd, " +
			"       to_date('01/' || to_char(iniof, 'MM') || '/' || to_char(iniof, 'YYYY')) as iniof, inireal, " +
			"       add_months(to_date('01/' || to_char(fimof, 'MM') || '/' || to_char(fimof, 'YYYY')), 1) - 1 as fimof, " +
			"       fimreal, nvl(numero_contrato, ' ') as numero_contrato, nvl(numero_aneel, ' ') as numero_aneel " +
			"from ( " +
			" select a.id_prj_projeto as id_projeto, a.id_prj_projeto_entidade, a.id_prj_ciclo_projeto, g.sigla, " + 
			"        nvl(c.descricao, 'Proponente') as tipo, d.razao_social, sum(nvl(a.valor, 0)) as total, " +
			"        h.numero as cci, i.numero as ccd, j.numero as odi, k.numero as ods,  " +
			"        g.dt_ini_ofic_prog as iniof, g.dt_fim_ofic_prog as fimof, " +
			"        f.data_inicio as inireal, f.data_fim as fimreal, f.numero_contrato, f.numero_aneel " +
			" from vw_previsao_rec_fisico_tot a, prj_projeto_entidade b, prj_funcao_entidade c, prj_entidade d, ciclo_projeto f, ciclo g, " +
			"      centro_custo h, centro_custo i, ordem j, ordem k " +
			" where a.id_prj_projeto_entidade = b.id and " +
			"       b.id_funcao_entidade = c.id (+) and " +
			"       b.id_entidade = d.id and " +
			"       f.id = a.id_prj_ciclo_projeto and " +
			"       h.id = f.id_centro_custo_investimento and " +
			"       i.id = f.id_centro_custo_despesa and " +
			"       j.id = f.id_ordem_investimento and " +
			"       k.id = f.id_ordem_despesa and " +
			"       g.id = f.id_ciclo " +
			" group by a.id_prj_projeto, a.id_prj_projeto_entidade, a.id_prj_ciclo_projeto, g.sigla, c.descricao, d.razao_social, " +
			"        h.numero, i.numero, j.numero, k.numero, g.dt_ini_ofic_prog, g.dt_fim_ofic_prog, " +
			"        f.data_inicio, f.data_fim, f.numero_contrato, f.numero_aneel " +
			" union " +
			" select a.id_prj_projeto as id_projeto, a.id_projeto_entidade as id_prj_projeto_entidade, a.id_prj_ciclo_projeto, " + 
			"        g.sigla, nvl(c.descricao, 'Proponente') as tipo, d.razao_social, sum(nvl(a.valor, 0)) as total, " +
			"        h.numero as cci, i.numero as ccd, j.numero as odi, k.numero as ods,  " +
			"        g.dt_ini_ofic_prog as iniof, g.dt_fim_ofic_prog as fimof, " +
			"        f.data_inicio as inireal, f.data_fim as fimreal, f.numero_contrato, f.numero_aneel " +
			" from vw_previsao_recurso_humano a, prj_projeto_entidade b, prj_funcao_entidade c, prj_entidade d, ciclo_projeto f, ciclo g, " +
			"      centro_custo h, centro_custo i, ordem j, ordem k " +
			" where a.id_projeto_entidade = b.id and " +
			"       b.id_funcao_entidade = c.id (+) and " +
			"       b.id_entidade = d.id and  " +
			"       f.id = a.id_prj_ciclo_projeto and " +
			"       h.id = f.id_centro_custo_investimento and " +
			"       i.id = f.id_centro_custo_despesa and " +
			"       j.id = f.id_ordem_investimento and " +
			"       k.id = f.id_ordem_despesa and " +
			"       g.id = f.id_ciclo " +
			" group by a.id_prj_projeto, a.id_projeto_entidade, a.id_prj_ciclo_projeto, g.sigla, c.descricao, d.razao_social, " +
			"        h.numero, i.numero, j.numero, k.numero, g.dt_ini_ofic_prog, g.dt_fim_ofic_prog, " +
			"        f.data_inicio, f.data_fim, f.numero_contrato, f.numero_aneel " +
			") a " +
			"where 0 = 0  " + where +
			" group by tipo, razao_social, sigla, odi, ods, cci, ccd, iniof, inireal, " +
			"         fimof, fimreal, numero_contrato, numero_aneel";
	}
	public RelatorioResumoBuscas() {
		super();
	}
}
