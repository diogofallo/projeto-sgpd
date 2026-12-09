@echo off
echo Estas atualizacoes somente devem ser executadas apos todas as anteriores a versao 1.0.1.34.
echo.
pause 
echo.
sqlplus /nolog @atualizacao.sql
echo.
echo Atualizacoes concluida.
echo.
pause
