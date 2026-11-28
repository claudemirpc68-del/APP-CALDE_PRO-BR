package com.caldepro.br.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.caldepro.br.domain.calculator.CaldeirariaEngine
import com.caldepro.br.domain.model.CalculationMode
import com.caldepro.br.domain.model.CylinderParams
import com.caldepro.br.ui.components.IndustrialInputField
import com.caldepro.br.ui.components.PlateCanvasPreview
import com.caldepro.br.ui.components.ResultHighlightCard
import com.caldepro.br.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CylinderScreen(navController: NavController) {
    val context = LocalContext.current

    // Estados dos campos de entrada (Valores Reais de Calandra)
    var diametroText by remember { mutableStateOf("3500") }
    var espessuraText by remember { mutableStateOf("12.5") }
    var folgaSoldaText by remember { mutableStateOf("0") }
    var alturaText by remember { mutableStateOf("2000") }
    var selectedMode by remember { mutableStateOf(CalculationMode.NEUTRAL_AXIS) }

    // Parse numérico com suporte a vírgula e ponto
    val diametroVal = diametroText.replace(',', '.').toDoubleOrNull() ?: 0.0
    val espessuraVal = espessuraText.replace(',', '.').toDoubleOrNull() ?: 0.0
    val folgaVal = folgaSoldaText.replace(',', '.').toDoubleOrNull() ?: 0.0
    val alturaVal = alturaText.replace(',', '.').toDoubleOrNull() ?: 1000.0

    // Cálculo em tempo real através do CaldeirariaEngine
    val calculationResult = remember(diametroVal, espessuraVal, folgaVal, alturaVal, selectedMode) {
        if (diametroVal > 0.0) {
            try {
                CaldeirariaEngine.calculateCylinder(
                    CylinderParams(
                        diametroExterno = diametroVal,
                        espessura = espessuraVal,
                        folgaSolda = folgaVal,
                        altura = alturaVal,
                        mode = selectedMode
                    )
                )
            } catch (e: Exception) {
                null
            }
        } else {
            null
        }
    }

    Scaffold(
        containerColor = IndustrialBackground,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Desenvolvimento de Cilindro",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Módulo 1 • Virola & Calandragem",
                            style = MaterialTheme.typography.bodyMedium,
                            color = IndustrialOrangeLight,
                            fontSize = 12.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            diametroText = ""
                            espessuraText = "0"
                            folgaSoldaText = "0"
                            alturaText = "1000"
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Limpar",
                            tint = TextSecondary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = IndustrialSurface
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(4.dp))
                // Card de Fórmula e Modo de Cálculo
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = IndustrialCard,
                    border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialCardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = IndustrialAmber,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "FÓRMULA INDUSTRIAL",
                                style = MaterialTheme.typography.labelLarge,
                                color = IndustrialAmber,
                                fontSize = 12.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Desenvolvimento = π × Diâmetro",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        // Seletor de Modo (Diâmetro Médio vs Externo)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(IndustrialSurface, RoundedCornerShape(8.dp))
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            val modes = listOf(
                                CalculationMode.NEUTRAL_AXIS to "Diâmetro Médio (Dm) ⭐",
                                CalculationMode.EXTERNAL_DIAMETER to "Diâmetro Externo (π×Dext)"
                            )
                            modes.forEach { (mode, label) ->
                                val isSelected = selectedMode == mode
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { selectedMode = mode },
                                    shape = RoundedCornerShape(6.dp),
                                    color = if (isSelected) IndustrialOrange else Color.Transparent
                                ) {
                                    Text(
                                        text = label,
                                        modifier = Modifier.padding(vertical = 8.dp),
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) Color.Black else TextSecondary,
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Predefinições de Oficina / Calandra Real
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            diametroText = "3500"
                            espessuraText = "12.5"
                            folgaSoldaText = "0"
                            alturaText = "2000"
                            selectedMode = CalculationMode.NEUTRAL_AXIS
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = WeldCyan
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.5.dp, WeldCyan)
                    ) {
                        Text(
                            text = "⚡ Vaso de Pressão / Tanque (D = 3500 mm • e = 12,5 mm)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                diametroText = "600"
                                espessuraText = "6.35"
                                folgaSoldaText = "2.0"
                                alturaText = "1500"
                                selectedMode = CalculationMode.NEUTRAL_AXIS
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = IndustrialOrangeLight
                            ),
                            border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialOrangeLight)
                        ) {
                            Text(
                                text = "⚡ Calandra 1/4\" (D = 600 • 2mm raiz)",
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                diametroText = "1200"
                                espessuraText = "9.53"
                                folgaSoldaText = "0"
                                alturaText = "2000"
                                selectedMode = CalculationMode.NEUTRAL_AXIS
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = IndustrialAmber
                            ),
                            border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialAmber)
                        ) {
                            Text(
                                text = "⚡ Duto Pesado 3/8\" (D = 1200)",
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }

            // Campos de Entrada de Dados
            item {
                Text(
                    text = "PARÂMETROS DE FABRICAÇÃO",
                    style = MaterialTheme.typography.labelLarge,
                    color = IndustrialOrangeLight,
                    fontSize = 12.sp,
                    letterSpacing = 1.sp
                )
            }

            item {
                IndustrialInputField(
                    label = "Diâmetro Externo (mm)",
                    value = diametroText,
                    onValueChange = { diametroText = it },
                    unit = "mm",
                    hint = "Ex: 500"
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    IndustrialInputField(
                        label = "Espessura (mm)",
                        value = espessuraText,
                        onValueChange = { espessuraText = it },
                        unit = "mm",
                        hint = "0 para nominal",
                        modifier = Modifier.weight(1f)
                    )

                    IndustrialInputField(
                        label = "Folga Solda (mm)",
                        value = folgaSoldaText,
                        onValueChange = { folgaSoldaText = it },
                        unit = "mm",
                        hint = "Abertura raiz",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                IndustrialInputField(
                    label = "Altura da Virola (mm) [Para Área]",
                    value = alturaText,
                    onValueChange = { alturaText = it },
                    unit = "mm",
                    hint = "Ex: 1000"
                )
            }

            // Resultados
            item {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "RESULTADOS DO DESENVOLVIMENTO",
                    style = MaterialTheme.typography.labelLarge,
                    color = WeldCyan,
                    fontSize = 12.sp,
                    letterSpacing = 1.sp
                )
            }

            if (calculationResult != null) {
                val formattedComprimento = CaldeirariaEngine.formatNumber(calculationResult.comprimentoChapa, 2)
                val formattedAreaM2 = CaldeirariaEngine.formatNumber(calculationResult.areaChapaM2, 4)
                val formattedAreaMm2 = CaldeirariaEngine.formatNumber(calculationResult.areaChapaMm2, 0)
                val formattedPeso = CaldeirariaEngine.formatNumber(calculationResult.pesoEstimadoKg, 2)

                // 1. Comprimento da Chapa (Principal)
                item {
                    ResultHighlightCard(
                        label = "Comprimento da Chapa (Corte)",
                        value = formattedComprimento,
                        unit = "mm",
                        highlight = true,
                        formulaNote = calculationResult.formulaTexto
                    )
                }

                // 2. Área da Chapa
                item {
                    ResultHighlightCard(
                        label = "Área da Chapa",
                        value = "$formattedAreaM2 m²",
                        unit = "($formattedAreaMm2 mm²)",
                        highlight = false,
                        formulaNote = "Área = Comprimento (${formattedComprimento} mm) × Altura (${CaldeirariaEngine.formatNumber(alturaVal, 0)} mm)"
                    )
                }

                // 3. Peso Estimado (Aço Carbono) se houver espessura
                if (espessuraVal > 0.0) {
                    item {
                        ResultHighlightCard(
                            label = "Peso Estimado (Aço Carbono)",
                            value = formattedPeso,
                            unit = "kg",
                            highlight = false,
                            formulaNote = "Densidade: 7,85 kg/m²/mm • Espessura: ${CaldeirariaEngine.formatNumber(espessuraVal, 2)} mm"
                        )
                    }
                }

                // 4. Card Comparativo de Critérios de Calandragem (Externo vs Médio)
                item {
                    val compMedioFmt = CaldeirariaEngine.formatNumber(calculationResult.comprimentoDiametroMedio, 2)
                    val compExternoFmt = CaldeirariaEngine.formatNumber(calculationResult.comprimentoDiametroExterno, 2)
                    val diferencaFmt = CaldeirariaEngine.formatNumber(calculationResult.diferencaPerimetroSobra, 2)

                    Text(
                        text = "CRITÉRIOS DE FABRICAÇÃO & CALANDRAGEM",
                        style = MaterialTheme.typography.labelLarge,
                        color = IndustrialAmber,
                        fontSize = 12.sp,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = IndustrialCard,
                        border = androidx.compose.foundation.BorderStroke(1.5.dp, IndustrialAmber)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "⚡ COMPARATIVO: EXTERNO vs MÉDIO",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = IndustrialAmber
                                )
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = IndustrialAmber.copy(alpha = 0.2f),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialAmber)
                                ) {
                                    Text(
                                        text = "PADRÃO VASOS & TANQUES",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = IndustrialAmber,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp),
                                    color = IndustrialSurface,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialCardBorder)
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text(
                                            text = "DIÂMETRO MÉDIO (Dm)",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextSecondary
                                        )
                                        Text(
                                            text = "$compMedioFmt mm",
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Black,
                                            color = IndustrialGreen
                                        )
                                        Text(
                                            text = "Dm = Dext - e (Recomendado)",
                                            fontSize = 9.sp,
                                            color = TextSecondary
                                        )
                                    }
                                }

                                Surface(
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp),
                                    color = IndustrialSurface,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialCardBorder)
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text(
                                            text = "DIÂMETRO EXTERNO (Dext)",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextSecondary
                                        )
                                        Text(
                                            text = "$compExternoFmt mm",
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "Dext direto (sem desconto)",
                                            fontSize = 9.sp,
                                            color = TextSecondary
                                        )
                                    }
                                }
                            }

                            if (espessuraVal > 0.0) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0x2BFF3D00),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x66FF3D00))
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "⚠️ SOBRA SE CORTAR POR Dext:",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFFFF5252)
                                            )
                                            Text(
                                                text = "+$diferencaFmt mm",
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.Black,
                                                color = Color(0xFFFF5252)
                                            )
                                        }
                                        Text(
                                            text = "Fórmula da divergência: ΔC = π × e = π × Espessura",
                                            fontSize = 10.sp,
                                            color = TextSecondary
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                color = IndustrialSurface,
                                border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialCardBorder)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(
                                        text = "📌 Observação de Oficina & Montagem:",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = IndustrialOrangeLight
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Para fabricação de vasos de pressão e tanques (normas ASME / ABNT NBR 7821), o desenvolvimento é feito normalmente pelo diâmetro médio / linha neutra (Dm = Dext - e). Cortar pelo diâmetro externo gera sobra de cerca de $diferencaFmt mm na montagem com tampos e flanges.",
                                        fontSize = 11.sp,
                                        color = Color(0xFFCAD1DB),
                                        lineHeight = 15.sp
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "✔ Procedimentos da calandragem a confirmar:\n• 1. Desenvolvimento por Diâmetro Médio (Dm);\n• 2. Desenvolvimento por Diâmetro Externo (Dext);\n• 3. Compensação elástica (springback para conformação a frio).",
                                        fontSize = 10.sp,
                                        color = IndustrialAmber,
                                        lineHeight = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }

                // Diagrama 2D Cotado da Chapa Aberta
                item {
                    Text(
                        text = "PLANIFICAÇÃO 2D DA CHAPA",
                        style = MaterialTheme.typography.labelLarge,
                        color = IndustrialAmber,
                        fontSize = 12.sp,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    PlateCanvasPreview(
                        comprimentoMm = calculationResult.comprimentoChapa,
                        alturaMm = alturaVal,
                        espessuraMm = espessuraVal
                    )
                }

                // Campo Visível: Relatório de Corte do Cilindro
                item {
                    val compMedioFmt = CaldeirariaEngine.formatNumber(calculationResult.comprimentoDiametroMedio, 2)
                    val compExternoFmt = CaldeirariaEngine.formatNumber(calculationResult.comprimentoDiametroExterno, 2)
                    val diferencaFmt = CaldeirariaEngine.formatNumber(calculationResult.diferencaPerimetroSobra, 2)

                    val relatorioTexto = """
╔════════════════════════════════════════════════════════════════╗
║             CALDEPRO BR - RELATÓRIO TÉCNICO DE CORTE           ║
║            MEMÓRIA DE CÁLCULO E ORDEM DE FABRICAÇÃO            ║
╚════════════════════════════════════════════════════════════════╝
• PEÇA / COMPONENTE: Virola Cilíndrica Calandrada
• APLICAÇÃO:         Caldeiraria Pesada, Tanques e Vasos
• NORMAS TÉCNICAS:   ABNT NBR 7821 / ASME Seção VIII Div. 1 / NR-13
• STATUS:            Cálculo Validado (100% Offline)
──────────────────────────────────────────────────────────────────
1. PARÂMETROS NOMINAIS DE PROJETO:
   • Diâmetro Externo (Dext):     ${CaldeirariaEngine.formatNumber(diametroVal, 2)} mm
   • Espessura da Chapa (e):      ${CaldeirariaEngine.formatNumber(espessuraVal, 2)} mm
   • Folga de Solda / Raiz (f):   ${CaldeirariaEngine.formatNumber(folgaVal, 2)} mm
   • Altura da Virola / Cota H:   ${CaldeirariaEngine.formatNumber(alturaVal, 0)} mm
   • Material Base Padrão:        Aço Carbono ABNT 1020 / ASTM A-36
   • Densidade Teórica:           7,85 kg/(m²·mm)
   • Modo Selecionado:            ${selectedMode.title}
──────────────────────────────────────────────────────────────────
2. ANÁLISE COMPARATIVA DE CRITÉRIOS DE DESENVOLVIMENTO:
   [A] DIÂMETRO MÉDIO / LINHA NEUTRA (Dm = Dext - e):
       • Diâmetro Médio (Dm):     ${CaldeirariaEngine.formatNumber(calculationResult.diametroMedio, 2)} mm
       • Comprimento da Chapa (Cm):$compMedioFmt mm  👉 [RECOMENDADO]
       (Garante o diâmetro nominal exato após calandragem mecânica)

   [B] DIÂMETRO EXTERNO DIRETO (Dext):
       • Comprimento da Chapa (Cext): $compExternoFmt mm
       (Fórmula básica π × Dext - gera dilatação na montagem)

   [C] DIVERGÊNCIA / SOBRA DE PERÍMETRO (ΔC = π × e):
       • Sobra se cortar por Dext:    +$diferencaFmt mm de chapa
       ⚠️ ALERTA CRÍTICO DE MONTAGEM:
       ${if (espessuraVal > 0.0) 
         "Cortar a chapa por Dext geraria uma SOBRA de cerca de $diferencaFmt mm no perímetro, inviabilizando o acoplamento perfeito com tampos torisféricos/elípticos e flanges. Para vasos e tanques, adote SEMPRE o Diâmetro Médio (Dm = ${CaldeirariaEngine.formatNumber(calculationResult.diametroMedio, 2)} mm)."
         else "Chapa de espessura nominal zero ou desprezível. Perímetro direto de cálculo."}
──────────────────────────────────────────────────────────────────
3. PLANO DE CORTE DEFINITIVO (COTAS PARA GUILHOTINA / PLASMA / LASER):
   ⭐ COMPRIMENTO DE CORTE (L):   $formattedComprimento mm
   ⭐ LARGURA DE CORTE (H):       ${CaldeirariaEngine.formatNumber(alturaVal, 0)} mm
   ⭐ ESPESSURA NOMINAL (e):      ${CaldeirariaEngine.formatNumber(espessuraVal, 2)} mm
   • Dimensão da Chapa Plana:     $formattedComprimento × ${CaldeirariaEngine.formatNumber(alturaVal, 0)} × ${CaldeirariaEngine.formatNumber(espessuraVal, 2)} mm
   • Área de Chapa Utilizada:     $formattedAreaM2 m² ($formattedAreaMm2 mm²)
   • Peso Teórico da Virola:      $formattedPeso kg
──────────────────────────────────────────────────────────────────
4. RECOMENDAÇÕES DE CALANDRAGEM & OFICINA:
   [x] Sentido de conformação: Rolamento paralelo à Altura (${CaldeirariaEngine.formatNumber(alturaVal, 0)} mm).
   [x] Preparação de chanfro em V/X antes da calandragem conforme EPS/WPS.
   [x] Procedimento calandra: 1. Diâmetro Médio; 2. Externo; 3. Springback.
   [x] Conferência de esquadro: Diagonais cruzadas (D1 = D2) antes de calandrar.
   [x] Quebra prévia das pontas da chapa para evitar trecho plano na união.
══════════════════════════════════════════════════════════════════
RESPONSÁVEL TÉCNICO: CALDEPRO BR • ENGENHARIA DE FABRICAÇÃO
══════════════════════════════════════════════════════════════════
                    """.trimIndent()

                    Text(
                        text = "RELATÓRIO TÉCNICO DE CORTE (CAMPO DE EXIBIÇÃO)",
                        style = MaterialTheme.typography.labelLarge,
                        color = WeldCyan,
                        fontSize = 12.sp,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFF14181F),
                        border = androidx.compose.foundation.BorderStroke(1.5.dp, WeldCyan.copy(alpha = 0.7f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        shape = RoundedCornerShape(4.dp),
                                        color = WeldCyan,
                                        modifier = Modifier.size(8.dp)
                                    ) {}
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "MEMÓRIA DE CÁLCULO INDUSTRIAL",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = WeldCyan
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = Color(0xFF222730),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialCardBorder)
                                ) {
                                    Text(
                                        text = "OFICINA & CAMPO",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = IndustrialOrangeLight,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Texto Monospaçado do Relatório
                            Text(
                                text = relatorioTexto,
                                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                                fontSize = 11.sp,
                                color = TextPrimary,
                                lineHeight = 16.sp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFF0D0F13), RoundedCornerShape(8.dp))
                                    .border(1.dp, IndustrialCardBorder, RoundedCornerShape(8.dp))
                                    .padding(12.dp)
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Botão Copiar
                            Button(
                                onClick = {
                                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                    clipboard.setPrimaryClip(ClipData.newPlainText("Relatório CaldePro BR", relatorioTexto))
                                    Toast.makeText(context, "Relatório copiado com sucesso!", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = IndustrialOrange),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(imageVector = Icons.Default.ContentCopy, contentDescription = null, tint = Color.Black)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Copiar Relatório de Corte",
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            } else {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = IndustrialSurface,
                        border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialCardBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Informe o Diâmetro Externo acima para ver os resultados.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = TextMuted,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
