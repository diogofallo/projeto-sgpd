CONN &&USUARIO/&&PASSWORD@&&TNS
spool v1.0.1.40.log

prompt 
prompt Executanto script v1.0.1.40.sql
prompt =================================== 
prompt 

alter table ciclo_projeto
add NUMERO_CONTRATO VARCHAR2(15);

update menu
set action = 'rel-resumo'
where id = 53;

update menu
set action = 'rel-financeiro'
where id = 54;

update menu
set action = 'rel-entidade'
where id = 55;

update menu
set action = 'rel-participante'
where id = 56;

update menu
set action = 'rel-td_pub'
where id = 57;

update menu
set action = 'rel-fiscal'
where id = 58;

update menu
set action = 'rel-fisico'
where id = 59;

update menu
set action = 'rel-ciclos'
where id = 60;

CREATE OR REPLACE FORCE VIEW "SGPD"."VW_HORAS_CICLO_PARTICIPANTE" ("ID_PRJ_CICLO_PROJETO", "ID_PRJ_PROJETO_PARTICIPANTE", "HORAS") AS 
select e.id as id_prj_ciclo_projeto, b.id as id_prj_projeto_participante, sum(nvl(quantidade, 0)) as horas
from PRJ_PROJETO_DESEMB_Particip a,
     prj_projeto_participante b,
     PRJ_CRONOGRAMA_FISICO c,
     prj_etapa_projeto d,
     prj_ciclo_projeto e
where a.id_participante = b.id and
      a.ID_CRONOGRAMA_FISICO = c.ID and
      c.id = a.id_cronograma_fisico and
      d.id = c.id_etapa and
      d.id_ciclo = e.id
group by e.id, b.id;

CREATE OR REPLACE FORCE VIEW "SGPD"."VW_RECURSO_FISICO_CALCULO" ("ID_RECURSO", "ID_CICLO", "CUSTO_TOTAL", "TOTAL") AS 
select a.id_recurso, d.id_ciclo, b.custo_total, sum(nvl(a.quantidade, 0)) as total
from   PRJ_PROJETO_DESEMBOLSO_RECURSO a, 
       PRJ_PROJETO_RECURSO b,
       PRJ_CRONOGRAMA_FISICO c,
       PRJ_Etapa_Projeto d
where  a.ID_RECURSO = b.ID and
       a.id_cronograma_fisico = c.id and
       c.id_etapa = d.id
group by a.id_recurso, b.custo_total, d.id_ciclo;

CREATE OR REPLACE FORCE VIEW "SGPD"."VW_LANCAMENTO_RECURSO_FISICO" ("ID_PRJ_PROJETO", "ID_PRJ_PROJETO_RECURSO", "ID_PRJ_CICLO_PROJETO", "SIGLA", "ID_RUBRICA_MENOR", "ID_CLASSE_CONTABIL", "PERIODO", "VALOR", "ID_TIPO_CENTRO_CUSTO", "DATA") AS 
select b.id_projeto as id_prj_projeto, a.id_recurso_fisico as id_prj_projeto_recurso, e.id as id_prj_ciclo_projeto, f.sigla, a.id_rubrica_menor, a.id_classe_contabil,
       to_char(add_months(to_date('01/'||to_char(e.data_inicio, 'MM')||'/'||to_char(e.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'MM') || '/' ||
             to_char(add_months(to_date('01/'||to_char(e.data_inicio, 'MM')||'/'||to_char(e.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY') as periodo,
       nvl(a.valor, 0) as valor, d.id_tipo_centro_custo, add_months(to_date('01/'||to_char(e.data_inicio, 'MM')||'/'||to_char(e.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1) as data
from Lancamento_Recurso_Fisico a,
     prj_ciclo_projeto b,
     prj_projeto_recurso c,
     ordem d,
     ciclo_projeto e,
     ciclo f
where a.id_prj_ciclo_projeto = b.id and
      a.id_recurso_fisico = c.id and
      a.id_ordem = d.id and
      b.id = e.id_prj_ciclo_projeto and
      f.id = e.id_ciclo;

CREATE OR REPLACE FORCE VIEW "SGPD"."VW_LANCAMENTO_RECURSO_HUMANO" ("ID_PRJ_PROJETO", "ID_PRJ_CICLO_PROJETO", "ID_PRJ_PROJETO_PARTICIPANTE", "SIGLA", "ID_RUBRICA_MENOR", "PERIODO", "VALOR", "ID_CLASSE_CONTABIL", "DATA", "PROPRIO", "CUSTO_HORA", "ID_PESSOA", "ID_ENTIDADE_EMPREGADORA") AS 
select b.id_projeto as id_prj_projeto, f.id as id_prj_ciclo_projeto, c.id as id_prj_projeto_participante, g.sigla, c.id_rubrica_menor,
       to_char(add_months(to_date('01/'||to_char(f.data_inicio, 'MM')||'/'||to_char(f.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'MM') || '/' ||
                      to_char(add_months(to_date('01/'||to_char(f.data_inicio, 'MM')||'/'||to_char(f.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY') as periodo,
       nvl(a.valor, 0) as valor, a.id_classe_contabil,
       add_months(to_date('01/'||to_char(f.data_inicio, 'MM')||'/'||to_char(f.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1) as data,
       e.proponente as Proprio, c.custo_hora, c.id_pessoa, c.id_entidade_empregadora
from lancamento_recurso_humano a,
     prj_ciclo_projeto b,
     prj_projeto_participante c,
     prj_entidade d,
     prj_projeto_entidade e,
     ciclo_projeto f,
     ciclo g
where a.id_prj_ciclo_projeto = b.id and
      a.id_recurso_humano = c.id and
      c.id_entidade_empregadora = d.id and
      d.id = e.id_entidade and
      f.id_prj_ciclo_projeto = b.id and
      e.id_projeto = b.id_projeto and
      g.id = f.id_ciclo;

CREATE OR REPLACE FORCE VIEW "SGPD"."VW_PREVISAO_REC_FISICO_TOT" ("ID_PRJ_PROJETO", "ID_PRJ_CICLO_PROJETO", "ID_PRJ_RECURSO_PROJETO", "SIGLA", "ID_RUBRICA_MENOR", "PERIODO", "VALOR", "ID_PRJ_PROJETO_ENTIDADE", "PROPONENTE", "ID_TIPO_CENTRO_CUSTO", "DATA") AS 
select e.id_projeto as id_prj_projeto, g.id as id_prj_Ciclo_Projeto, b.id as id_prj_recurso_projeto, h.sigla, b.id_rubrica_menor,
       to_char(add_months(to_date('01/'||to_char(g.data_inicio, 'MM')||'/'||to_char(g.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1), 'MM') || '/' ||
       to_char(add_months(to_date('01/'||to_char(g.data_inicio, 'MM')||'/'||to_char(g.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1), 'YYYY') as periodo,
       sum((nvl(j.valor, 0) / nvl(i.total, 1)) * nvl(a.quantidade, 0)) as valor, j.id_projeto_entidade as id_prj_projeto_entidade, k.proponente, b.id_tipo_centro_custo,
       add_months(to_date('01/'||to_char(g.data_inicio, 'MM')||'/'||to_char(g.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1) as data
from   PRJ_PROJETO_DESEMBOLSO_RECURSO a,
       PRJ_PROJETO_RECURSO b,
       PRJ_CRONOGRAMA_FISICO c,
       PRJ_ETAPA_PROJETO d,
       PRJ_CICLO_PROJETO e,
       prj_recurso_etapa f,
       ciclo_projeto g,
       ciclo h,
       VW_RECURSO_FISICO_CALCULO i,
       dist_recurso_fisico_custeador j,
       prj_projeto_entidade k
where  c.ID_ETAPA = d.ID and
       d.ID_CICLO = e.ID and
       a.ID_RECURSO = b.ID and
       a.ID_CRONOGRAMA_FISICO = c.ID and
       f.id_etapa_projeto = d.id and
       f.id_projeto_recurso = b.id and
       g.id_ciclo = h.id and
       g.id_prj_ciclo_projeto = e.id and
       i.ID_Recurso = a.ID_Recurso and
       j.ID_Projeto_Recurso = b.id and
       j.ID_PRJ_Ciclo_Projeto = e.id and
       j.ID_Projeto_Entidade = k.id and
       i.id_ciclo = e.id
group by e.id_projeto, g.id, b.id, g.data_inicio, c.mes, j.id_projeto_entidade, k.proponente, b.id_tipo_centro_custo, h.sigla, b.id_rubrica_menor;

CREATE OR REPLACE FORCE VIEW "SGPD"."VW_PREVISAO_RECURSO_FISICO" ("ID_PRJ_PROJETO", "ID_PRJ_CICLO_PROJETO", "ID_PRJ_RECURSO_PROJETO", "SIGLA", "ID_RUBRICA_MENOR", "ID_CLASSE_CONTABIL", "PERIODO", "VALOR", "ID_PRJ_PROJETO_ENTIDADE", "PROPONENTE", "ID_TIPO_CENTRO_CUSTO", "DATA") AS 
select e.id_projeto as id_prj_projeto, g.id as id_prj_Ciclo_Projeto, b.id as id_prj_recurso_projeto, h.sigla, b.id_rubrica_menor, j.id_classe_contabil,
       to_char(add_months(to_date('01/'||to_char(g.data_inicio, 'MM')||'/'||to_char(g.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1), 'MM') || '/' ||
       to_char(add_months(to_date('01/'||to_char(g.data_inicio, 'MM')||'/'||to_char(g.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1), 'YYYY') as periodo,
       sum((nvl(j.valor, 0) / nvl(i.total, 1)) * nvl(a.quantidade, 0)) as valor, j.id_projeto_entidade as id_prj_projeto_entidade, k.proponente, b.id_tipo_centro_custo,
       add_months(to_date('01/'||to_char(g.data_inicio, 'MM')||'/'||to_char(g.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1) as data
from   PRJ_PROJETO_DESEMBOLSO_RECURSO a,
       PRJ_PROJETO_RECURSO b,
       PRJ_CRONOGRAMA_FISICO c,
       PRJ_ETAPA_PROJETO d,
       PRJ_CICLO_PROJETO e,
       prj_recurso_etapa f,
       ciclo_projeto g,
       ciclo h,
       VW_RECURSO_FISICO_CALCULO i,
       distribuicao_recurso_fisico j,
       prj_projeto_entidade k
where  c.ID_ETAPA = d.ID and
       d.ID_CICLO = e.ID and
       a.ID_RECURSO = b.ID and
       a.ID_CRONOGRAMA_FISICO = c.ID and
       f.id_etapa_projeto = d.id and
       f.id_projeto_recurso = b.id and
       g.id_ciclo = h.id and
       g.id_prj_ciclo_projeto = e.id and
       i.ID_Recurso = a.ID_Recurso and
       j.ID_Recurso = b.id and
       j.ID_Ciclo_Projeto = e.id and
       j.ID_Projeto_Entidade = k.id and
       i.id_ciclo = e.id
group by e.id_projeto, g.id, b.id, g.data_inicio, c.mes, j.id_projeto_entidade, k.proponente, b.id_tipo_centro_custo, h.sigla, b.id_rubrica_menor, j.id_classe_contabil;

CREATE OR REPLACE FORCE VIEW "SGPD"."VW_PREVISAO_RECURSO_HUMANO" ("ID_PRJ_PROJETO", "ID_PRJ_CICLO_PROJETO", "ID_PRJ_PROJETO_PARTICIPANTE", "SIGLA", "ID_RUBRICA_MENOR", "PERIODO", "VALOR", "ID_CLASSE_CONTABIL", "DATA", "PROPONENTE_PAGA", "PROPRIO", "ID_ENTIDADE_EMPREGADORA", "ID_PESSOA", "CUSTO_HORA", "ID_PROJETO_ENTIDADE") AS 
select e.id_projeto as id_prj_projeto, g.id as id_prj_ciclo_projeto, b.id as id_prj_projeto_participante, h.sigla, b.id_rubrica_menor,
       to_char(add_months(to_date('01/'||to_char(g.data_inicio, 'MM')||'/'||to_char(g.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1), 'MM') || '/' ||
            to_char(add_months(to_date('01/'||to_char(g.data_inicio, 'MM')||'/'||to_char(g.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1), 'YYYY') as periodo,
       sum((nvl(i.Valor, 0) / nvl(k.horas, 1)) * nvl(a.quantidade, 0)) as valor, i.id_classe_contabil,
       add_months(to_date('01/'||to_char(g.data_inicio, 'MM')||'/'||to_char(g.data_inicio, 'YYYY'), 'DD/MM/YYYY'), c.mes - 1) as data,
       j.proponente as Proponente_Paga, l.proponente as Proprio, b.id_entidade_empregadora, b.id_pessoa, b.custo_hora, i.id_projeto_entidade
from   PRJ_PROJETO_DESEMB_Particip a,
       prj_projeto_participante b,
       PRJ_CRONOGRAMA_FISICO c,
       PRJ_ETAPA_PROJETO d,
       PRJ_CICLO_PROJETO e,
       prj_participante_etapa f,
       ciclo_projeto g,
       ciclo h,
       distribuicao_recurso_humano i,
       prj_projeto_entidade j,
       vw_horas_ciclo_participante k,
       prj_projeto_entidade l
where  c.ID_ETAPA = d.ID and
       d.ID_CICLO = e.ID and
       a.id_participante = b.ID and
       a.ID_CRONOGRAMA_FISICO = c.ID and
       f.id_etapa_projeto = d.id and
       f.id_projeto_participante = b.id and
       g.id_ciclo = h.id and
       g.id_prj_ciclo_projeto = e.id and
       i.id_participante = b.id and
       i.id_ciclo_projeto = e.id and
       j.id = i.id_projeto_Entidade and
       k.id_prj_ciclo_projeto = e.id and
       k.id_prj_projeto_participante = b.id and
       b.ID_Entidade_Empregadora = l.id_Entidade and
       l.ID_Projeto = e.id_projeto
group by g.data_inicio, c.mes, j.id, j.proponente, g.id, e.id_projeto, l.proponente, b.ID, h.sigla, 
         b.id_rubrica_menor, i.id_classe_contabil, b.id_entidade_empregadora, b.id_pessoa, b.custo_hora, i.id_projeto_entidade;

commit;

spool off