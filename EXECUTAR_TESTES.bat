@echo off
chcp 65001 > nul
title CaldePro BR - Testes Automatizados
cls
echo ======================================================================
echo           CALDEPRO BR - EXECUTANDO BATERIA DE TESTES
echo ======================================================================
echo.

node "%~dp0test\validar_funcoes.js"
if %ERRORLEVEL% EQU 0 (
    echo.
    echo ======================================================================
    echo           STATUS: BATERIA CONCLUIDA COM SUCESSO!
    echo ======================================================================
) else (
    echo.
    echo ======================================================================
    echo           STATUS: ERROS DETECTADOS NA VALIDACAO!
    echo ======================================================================
)

echo.
pause
