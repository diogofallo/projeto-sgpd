CONN &&USUARIO/&&PASSWORD@&&TNS
spool v1.0.1.34.log

prompt 
prompt Executanto script v1.0.1.34.sql
prompt =================================== 
prompt 

update MENU set ID_MENU_PAI=1 where nome='SITES';
update MENU set ORDEM=2 where nome='ADM-GRUPOS';
update MENU set ORDEM=3 where nome='CADASTRO-USUARIO';
update MENU set ORDEM=4 where nome='ADM-NOTICIAS';
update MENU set ORDEM=5 where nome='ADM-MATERIAL_APOIO';
update MENU set ORDEM=6 where nome='SITES';
update MENU set ORDEM=7 where nome='CADASTRO';
update MENU set ORDEM=8 where nome='CAD-CICLO';
update MENU set ORDEM=9 where nome='CAD-PARTICIPANTE';
update MENU set ORDEM=10 where nome='CAD-ENTIDADE';
ALTER TABLE usuario MODIFY ID_IDIOMA DEFAULT 1;

commit;

spool off 