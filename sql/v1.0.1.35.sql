CONN &&USUARIO/&&PASSWORD@&&TNS
spool v1.0.1.35.log

prompt 
prompt Executanto script v1.0.1.35.sql
prompt =================================== 
prompt 

DECLARE
  v_count NUMBER(1) := 0;
BEGIN
  SELECT 1
  INTO v_count
  FROM USER_TAB_COLUMNS
  WHERE table_name = 'DISTRIBUICAO_RECURSO_HUMANO'
  AND column_name = 'ID_CLASSE_CONTABIL';  
EXCEPTION
  WHEN NO_DATA_FOUND THEN
  BEGIN    
    EXECUTE IMMEDIATE 'ALTER TABLE DISTRIBUICAO_RECURSO_HUMANO ADD ( ID_CLASSE_CONTABIL  number )';
  END;
END;
/
update DISTRIBUICAO_RECURSO_HUMANO a
set a.ID_CLASSE_CONTABIL = (
  SELECT (Select d.ID 
        from CLASSE_CONTABIL d 
        where rownum <= 1 and 
              d.ID_RUBRICA_MENOR = c.ID_RUBRICA_MENOR) as CLASSE
  FROM PRJ_PROJETO_ENTIDADE b,
       PRJ_PROJETO_PARTICIPANTE c
  WHERE a.ID_PROJETO_ENTIDADE = b.ID and
       c.ID_PROJETO = b.ID_PROJETO and
       c.ID = a.ID_PARTICIPANTE 
) where a.ID_CLASSE_CONTABIL is null and nvl(a.valor,0.0)>0;    

commit;

spool off