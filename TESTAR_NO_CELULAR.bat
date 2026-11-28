@echo off
chcp 65001 > nul
title CaldePro BR - Servidor para Celular
cls
node "%~dp0server_mobile.js"
pause
