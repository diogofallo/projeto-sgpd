delete from MENU where ACTION = 'cad-contasrol-find';
update menu set ORDEM = ORDEM+1 where id<=61 and ORDEM >= (select ordem from MENU where id=19) and (select count(*) from MENU where ACTION = 'cad-contasrol-find') = 0;
insert into MENU (ID, ACTION, NOME, ID_MENU_PAI, ORDEM) 
values ((Select max(ID) + 1 from MENU), 'cad-contasrol-find', 'CAD-FIN-CONTASROL', 13, 19)

delete from MENU where ACTION = 'amd-download_prj';
update menu set ORDEM = ORDEM+1 where id<=61 and ORDEM >= (select ordem from MENU where id=21) and (select count(*) from MENU where ACTION = 'amd-download_prj') = 0;
insert into MENU (ID, ACTION, NOME, ID_MENU_PAI, ORDEM) 
values ((Select max(ID) + 1 from MENU), 'amd-download_prj', 'PRJ-DOWNLOAD_PRJ', 19, 22);

delete from MENU where ACTION = 'cad-interesse-find';
update menu set ORDEM = ORDEM+1 where id<=61 and ORDEM >= (select ordem from MENU where id=35) and (select count(*) from MENU where ACTION = 'cad-interesse-find') = 0;
insert into MENU (ID, ACTION, NOME, ID_MENU_PAI, ORDEM) 
values ((Select max(ID) + 1 from MENU), 'cad-interesse-find', 'DA-INTERESSE', 32, 37);

delete from MENU where ACTION = 'ace-relfinal-find';
update menu set ORDEM = ORDEM+1 where id<=61 and ORDEM >= (select ordem from MENU where id=51) and (select count(*) from MENU where ACTION = 'ace-relfinal-find') = 0;
insert into MENU (ID, ACTION, NOME, ID_MENU_PAI, ORDEM) 
values ((Select max(ID) + 1 from MENU), 'ace-relfinal-find', 'ACE-RELFINAL', 42, 53);

delete from MENU where ACTION = 'ace-relauditoria-find';
update menu set ORDEM = ORDEM+1 where id<=61 and ORDEM >= (select ordem from MENU where id=51) and (select count(*) from MENU where ACTION = 'ace-relauditoria-find') = 0;
insert into MENU (ID, ACTION, NOME, ID_MENU_PAI, ORDEM) 
values ((Select max(ID) + 1 from MENU), 'ace-relauditoria-find', 'ACE-RELAUDITORIA', 42, 54);

update menu set ordem = 55 where id=50;

delete from MENU where ACTION = 'rel-movimentacaorol';
update menu set ORDEM = ORDEM+1 where id<=61 and ORDEM >= (select ordem from MENU where id=61) and (select count(*) from MENU where ACTION = 'rel-movimentacaorol') = 0;
insert into MENU (ID, ACTION, NOME, ID_MENU_PAI, ORDEM) 
values ((Select max(ID) + 1 from MENU), 'rel-movimentacaorol', 'REL-MOVIMENTACAOROL', 52, 66);

delete from MENU where ACTION = 'rel-planejestrategico';
update menu set ORDEM = ORDEM+1 where ORDEM >= (select ordem from MENU where id=61) and (select count(*) from MENU where ACTION = 'rel-planejestrategico') = 0;
insert into MENU (ID, ACTION, NOME, ID_MENU_PAI, ORDEM) 
values ((Select max(ID) + 1 from MENU), 'rel-planejestrategico', 'REL-PLANEJESTRATEGICO', 52, 67);

delete from MENU where ACTION = 'rel-finalauditoria';
update menu set ORDEM = ORDEM+1 where id<=61 and ORDEM >= (select ordem from MENU where id=61) and (select count(*) from MENU where ACTION = 'rel-finalauditoria') = 0;
insert into MENU (ID, ACTION, NOME, ID_MENU_PAI, ORDEM) 
values ((Select max(ID) + 1 from MENU), 'rel-finalauditoria', 'REL-FINALAUDITORIA', 52, 68);

insert into grupo_permissao (ID,ID_MENU,ID_GRUPO,INSERIR,ALTERAR,REMOVER,VISUALIZAR)
select SEQ_ID_GRUPO_PERMISSAO.nextval as ID, id as ID_MENU, 1 as ID_GRUPO, 'S' as INSERIR, 'S' as ALTERAR, 'S' as REMOVER, 'S' as VISUALIZAR
from menu
where action in ('cad-contasrol-find','amd-download_prj','cad-interesse-find',
                 'ace-relfinal-find','ace-relauditoria-find','rel-movimentacaorol',
                 'rel-planejestrategico','rel-finalauditoria') and
      id not in (select id_menu from grupo_permissao)

commit;
