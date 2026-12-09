select a.id, d.Razao_Social as Origem, e.Razao_Social as Destino, f.descricao as Rubrica, a.Valor
from   xml_Entidade_Recurso a, 
       prj_projeto_entidade b,
       prj_projeto_entidade c,
       prj_entidade d,
       prj_entidade e,
       prj_rubrica_aneel f
where  a.id_rubrica_aneel = f.id and
       a.id_entidade_pagadora = b.id and
       a.id_entidade_recebedora = c.id and
       b.id_entidade = d.id and
       c.id_entidade = e.id and
       b.id_projeto = 341
order by d.razao_social, e.Razao_Social, f.Descricao, a.Valor       
