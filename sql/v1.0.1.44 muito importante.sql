update prj_area set id = substr(id,0,8) where length(id)>8;
update prj_area set id_area_pai = substr(id_area_pai,0,8) where length(id_area_pai)>8;
------------------------------------------------------------------------------------------------------------------------------------------
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('FA0x', 'Outro', 1040, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('GT0X', 'Outro', 1041, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('GB0X', 'Outro', 1042, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MA0X', 'Outro', 6, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('SE0X', 'Outro', 11, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('EE0X', 'Outro', 1, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('PL0X', 'Outro', 1020, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('OP0X', 'Outro', 1043, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('SC0X', 'Outro', 1044, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('QC0X', 'Outro', 1045, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF0X', 'Outro', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('OU0X', 'Outro', 1048, 'adm', '');
------------------------------------------------------------------------------------------------------------------------------------------
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('FA01', 'Alternativas energéticas sustentáveis de atendimento a pequenos sistemas isolados', 1040, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('FA02', 'Geração de energia a partir de resíduos sólidos urbanos', 1040, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('FA03', 'Novos materiais e equipamentos para geração de energia por fontes alternativas', 1040, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('FA04', 'Tecnologias para aproveitamento de novos combustíveis em plantas geradoras', 1040, 'adm', '');
------------------------------------------------------------------------------------------------------------------------------------------
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF01', 'Avaliação econômica para definição da perda mínima atingível', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF02', 'Estimação, análise e redução de perdas técnicas em sistemas elétricos', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF03', 'Desenvolvimento de tecnologias para combate à fraude e ao furto de energia elétrica', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF04', 'Diagnóstico, prospecção e redução da vulnerabilidade de sistemas elétricos ao furto e à fraude', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF05', 'Energia economizada e agregada ao mercado após regularização de fraudes', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF06', 'Uso de indicadores socioeconômicos, dados fiscais e gastos com outros insumos', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF07', 'Gerenciamento dos equipamentos de medição (qualidade e redução de falhas)', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF08', 'Impacto dos projetos de eficiência energética na redução de perdas comerciais', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF09', 'Sistemas centralizados de medição, controle e gerenciamento de energia em consumidores finais', 1046, 'adm', '');
insert into PD_TEMA_SUBTEMA_PROJETO (CODIGO, DESCRICAO, IDTEMA, USUARIO, COMENTARIOS)
values ('MF10', 'Sistemas de tarifação e novas estruturas tarifárias', 1046, 'adm', '');
------------------------------------------------------------------------------------------------------------------------------------------
update prj_pessoa set ind_nac_brasileira = 'B' where cpf is not null and ind_nac_brasileira <> 'B';
------------------------------------------------------------------------------------------------------------------------------------------
alter table prj_projeto modify (
   DESCRICAO_PRODUTO   varchar2( 300 CHAR),
   MOTIVACAO           varchar2(1000 CHAR),
   APLICABILIDADE      varchar2(1000 CHAR),
   RELEVANCIA          varchar2(1000 CHAR),
   RAZAO_B_CUSTOS      varchar2(1000 CHAR),
   PERQ_CORRELATA      varchar2(1000 CHAR),
   ORIGINALIDADE       varchar2(1000 CHAR),
   SEQUENCIAL          varchar2(1000 CHAR),
   IND_CONTINUACAO     varchar2(1000 CHAR),
   ID_CICLO_ATUAL      varchar2(1000 CHAR),
   ORCAMENTO_REALIZADO varchar2(4000 CHAR),
   SITUACAO            varchar2(4000 CHAR),
   CODIGO_ANEEL        varchar2( 100 CHAR),
   ARQUIVO_NOME        varchar2(1000 CHAR),
   OUTRO_TEMA          varchar2( 200 CHAR)
);   
------------------------------------------------------------------------------------------------------------------------------------------