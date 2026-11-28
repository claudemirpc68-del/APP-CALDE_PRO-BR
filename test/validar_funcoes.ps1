# CaldePro BR - Script PowerShell de Validação
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8

$scriptPath = Join-Path $PSScriptRoot "validar_funcoes.js"
node $scriptPath


CALDEPRO BR - Relatório de Corte de Cilindro
---------------------------------------------
Diâmetro: 1300 mm
Espessura: 12 mm
Folga Solda: 2 mm
Altura Virola: 2100 mm

RESULTADOS:
Comprimento de Corte: 4.082,07 mm
Área da Chapa: 8,5723 m²
Peso Estimado: 807,52 kg
Modo: π × Diâmetro