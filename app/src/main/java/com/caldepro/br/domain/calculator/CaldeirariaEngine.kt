package com.caldepro.br.domain.calculator

import com.caldepro.br.domain.model.CalculationMode
import com.caldepro.br.domain.model.CylinderParams
import com.caldepro.br.domain.model.CylinderResult
import kotlin.math.PI

object CaldeirariaEngine {

    const val DENSIDADE_ACO_CARBONO = 7.85 // kg / (m² · mm)

    /**
     * Calcula o desenvolvimento da chapa para calandragem / fabricação de virolas cilíndricas.
     * Suporta diâmetro direto, diâmetro médio (linha neutra), análise comparativa de sobra de corte
     * e desconto de folga de solda (raiz).
     */
    fun calculateCylinder(params: CylinderParams): CylinderResult {
        require(params.diametroExterno > 0.0) { "O diâmetro deve ser maior que zero." }
        require(params.espessura >= 0.0) { "A espessura não pode ser negativa." }
        require(params.folgaSolda >= 0.0) { "A folga de solda não pode ser negativa." }

        val diametroMedio = (params.diametroExterno - params.espessura).coerceAtLeast(1.0)
        
        // Diâmetro de cálculo segundo o modo selecionado
        val dCalc = when (params.mode) {
            CalculationMode.EXTERNAL_DIAMETER -> params.diametroExterno
            CalculationMode.NEUTRAL_AXIS -> diametroMedio
            CalculationMode.INTERNAL_DIAMETER -> params.diametroExterno + params.espessura
        }

        // Comprimento bruto = π × Diâmetro
        val comprimentoBruto = PI * dCalc

        // Comprimento final da chapa cortada = Comprimento bruto - Folga de Solda
        val comprimentoChapa = (comprimentoBruto - params.folgaSolda).coerceAtLeast(0.0)

        // Comparações de fabricação (Dext vs Dm)
        val compDext = (PI * params.diametroExterno - params.folgaSolda).coerceAtLeast(0.0)
        val compDm = (PI * diametroMedio - params.folgaSolda).coerceAtLeast(0.0)
        val diferencaPerimetro = (PI * params.espessura).coerceAtLeast(0.0)

        // Área da chapa = Comprimento × Altura da virola
        val alturaEfetiva = if (params.altura > 0.0) params.altura else 1000.0
        val areaMm2 = comprimentoChapa * alturaEfetiva
        val areaM2 = areaMm2 / 1_000_000.0

        // Peso estimado (Aço Carbono padrão ABNT 1020 / ASTM A36)
        val pesoKg = if (params.espessura > 0.0) {
            areaM2 * params.espessura * DENSIDADE_ACO_CARBONO
        } else {
            0.0
        }

        val formulaDesc = when (params.mode) {
            CalculationMode.EXTERNAL_DIAMETER -> "C = π × Dext (${formatNumber(dCalc)}) - Folga (${formatNumber(params.folgaSolda)})"
            CalculationMode.NEUTRAL_AXIS -> "C = π × Dm = π × (Dext - e) = π × (${formatNumber(params.diametroExterno)} - ${formatNumber(params.espessura)}) - Folga (${formatNumber(params.folgaSolda)})"
            CalculationMode.INTERNAL_DIAMETER -> "C = π × (Dint + e) = π × (${formatNumber(params.diametroExterno)} + ${formatNumber(params.espessura)}) - Folga (${formatNumber(params.folgaSolda)})"
        }

        // Alerta de fabricação e calandragem para chapas com espessura
        val alerta = if (params.espessura > 0.0 && diferencaPerimetro >= 0.5) {
            "ATENÇÃO CALANDRAGEM: Cortar pelo Diâmetro Externo gera uma sobra de ${formatNumber(diferencaPerimetro)} mm na montagem em relação ao Diâmetro Médio (Dm). Para vasos e tanques, confirme se o procedimento da oficina é por Diâmetro Médio ou Externo, e se há compensação elástica (springback)."
        } else {
            null
        }

        return CylinderResult(
            diametroCalculado = dCalc,
            diametroMedio = diametroMedio,
            comprimentoBruto = comprimentoBruto,
            comprimentoChapa = comprimentoChapa,
            comprimentoDiametroExterno = compDext,
            comprimentoDiametroMedio = compDm,
            diferencaPerimetroSobra = diferencaPerimetro,
            areaChapaMm2 = areaMm2,
            areaChapaM2 = areaM2,
            pesoEstimadoKg = pesoKg,
            folgaAplicada = params.folgaSolda,
            formulaTexto = formulaDesc,
            alertaCalandragem = alerta
        )
    }

    fun formatNumber(value: Double, decimals: Int = 2): String {
        return String.format(java.util.Locale("pt", "BR"), "%.${decimals}f", value)
    }
}
