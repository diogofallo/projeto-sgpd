--PREVISTO
select sigla, sum(valor) as valor from (
select ano, sum(valor) as valor from (
select periodo, sum(valor) as valor from(
select sigla, periodo, valor, id_prj_projeto, id_prj_ciclo_projeto, id_rubrica_menor,
       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes
from vw_previsao_recurso_fisico
where proponente = 'S'
union All
select sigla, periodo, valor, id_prj_projeto, id_prj_ciclo_projeto, id_rubrica_menor, 
       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes
from vw_previsao_recurso_humano
where proponente_paga = 'S'
) a
where 0 = 0
group by periodo
group by ano
group by sigla


--REAL
select sigla, sum(valor) as valor from (
select ano, sum(valor) as valor from (
select periodo, sum(valor) as valor from( 
select sigla, periodo, valor, id_prj_projeto, id_prj_ciclo_projeto, id_rubrica_menor, 
       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes
from vw_lancamento_recurso_fisico
UNION All
select sigla, periodo, valor, id_prj_projeto, id_prj_ciclo_projeto, id_rubrica_menor, 
       to_number(to_char(data, 'YYYY')) as ano, to_number(to_char(data, 'MM')) as mes
from vw_lancamento_recurso_humano
) a
where 0 = 0 
group by periodo
group by ano
group by sigla


--APROVADO
select sigla, sum(valor) as valor from (
select ano, sum(valor) as valor from (
select periodo, sum(valor) as valor from( 
select e.sigla, 
       to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'MM') || '/' || 
             to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY') as periodo,
       a.valor_aprovador as valor,
       b.id_projeto as id_prj_projeto,
       b.id as id_prj_ciclo_projeto,
       a.id_rubrica_menor,
       to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'YYYY')  as ano,
       to_char(add_months(to_date('01/'||to_char(d.data_inicio, 'MM')||'/'||to_char(d.data_inicio, 'YYYY'), 'DD/MM/YYYY'), a.mes - 1), 'MM')  as mes
from lancamento_fiscal a,
     prj_ciclo_projeto b,
     ciclo_projeto d,
     ciclo e
where a.id_prj_ciclo_projeto = b.id and
      d.id_prj_ciclo_projeto = b.id and
      d.id_ciclo = e.id
) a
where 0 = 0 
group by periodo
group by ano
group by sigla
      
