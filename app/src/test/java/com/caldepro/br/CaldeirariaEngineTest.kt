package com.caldepro.br

import com.caldepro.br.domain.calculator.CaldeirariaEngine
import com.caldepro.br.domain.model.CalculationMode
import com.caldepro.br.domain.model.CylinderParams
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class CaldeirariaEngineTest {

    @Test
    fun testUserExampleDiameter500() {
        val params = CylinderParams(
            diametroExterno = 500.0,
            espessura = 0.0,
            folgaSolda = 0.0,
            altura = 1000.0,
            mode = CalculationMode.EXTERNAL_DIAMETER
        )
        val result = CaldeirariaEngine.calculateCylinder(params)
        
        val formatted = CaldeirariaEngine.formatNumber(result.comprimentoChapa, 2)
        assertEquals("1570,80", formatted)
    }

    @Test
    fun testCylinderWithWeldGap() {
        val params = CylinderParams(
            diametroExterno = 500.0,
            espessura = 6.35,
            folgaSolda = 2.0,
            altura = 1200.0,
            mode = CalculationMode.EXTERNAL_DIAMETER
        )
        val result = CaldeirariaEngine.calculateCylinder(params)
        
        val formatted = CaldeirariaEngine.formatNumber(result.comprimentoChapa, 2)
        assertEquals("1568,80", formatted)
    }

    @Test
    fun testCylinderNeutralAxis() {
        val params = CylinderParams(
            diametroExterno = 500.0,
            espessura = 10.0,
            folgaSolda = 0.0,
            altura = 1000.0,
            mode = CalculationMode.NEUTRAL_AXIS
        )
        val result = CaldeirariaEngine.calculateCylinder(params)
        
        val formatted = CaldeirariaEngine.formatNumber(result.comprimentoChapa, 2)
        assertEquals("1539,38", formatted)
    }

    @Test
    fun testVesselManufacturingCriteriaD3500_E12_5() {
        // Caso de fabricação de vaso/tanque industrial:
        // Dext = 3500 mm, e = 12.5 mm
        // Dm = 3500 - 12.5 = 3487.5 mm
        // C_ext = π * 3500 = 10.995,57 mm
        // C_medio = π * 3487.5 = 10.956,30 mm
        // Diferença = 39,27 mm
        val params = CylinderParams(
            diametroExterno = 3500.0,
            espessura = 12.5,
            folgaSolda = 0.0,
            altura = 2000.0,
            mode = CalculationMode.NEUTRAL_AXIS
        )
        val result = CaldeirariaEngine.calculateCylinder(params)

        assertEquals("3487,50", CaldeirariaEngine.formatNumber(result.diametroMedio, 2))
        assertEquals("10956,30", CaldeirariaEngine.formatNumber(result.comprimentoDiametroMedio, 2).replace(".", ""))
        assertEquals("10995,57", CaldeirariaEngine.formatNumber(result.comprimentoDiametroExterno, 2).replace(".", ""))
        assertEquals("39,27", CaldeirariaEngine.formatNumber(result.diferencaPerimetroSobra, 2))
        assertNotNull(result.alertaCalandragem)
    }
}
