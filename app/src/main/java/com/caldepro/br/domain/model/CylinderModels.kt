package com.caldepro.br.domain.model

enum class CalculationMode(val title: String, val description: String) {
    NEUTRAL_AXIS("Diâmetro Médio / Linha Neutra (Dm = Dext - e)", "Padrão Vasos & Tanques: mais comum para calandragem pesada, evita sobra na montagem"),
    EXTERNAL_DIAMETER("Diâmetro Externo (π × Dext)", "Gera o diâmetro externo direto (atenção: avaliar sobra de corte)"),
    INTERNAL_DIAMETER("Diâmetro Interno (Dint + e)", "Utilizado quando a cota nominal de projeto é o vão livre interno")
}

data class CylinderParams(
    val diametroExterno: Double,
    val espessura: Double = 0.0,
    val folgaSolda: Double = 0.0,
    val altura: Double = 1000.0, // altura padrão da virola em mm para cálculo de área
    val mode: CalculationMode = CalculationMode.NEUTRAL_AXIS
)

data class CylinderResult(
    val diametroCalculado: Double,
    val diametroMedio: Double,
    val comprimentoBruto: Double,
    val comprimentoChapa: Double,
    val comprimentoDiametroExterno: Double,
    val comprimentoDiametroMedio: Double,
    val diferencaPerimetroSobra: Double,
    val areaChapaMm2: Double,
    val areaChapaM2: Double,
    val pesoEstimadoKg: Double,
    val folgaAplicada: Double,
    val formulaTexto: String,
    val alertaCalandragem: String?
)
