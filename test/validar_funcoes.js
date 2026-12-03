/**
 * CaldePro BR - Script de Teste e Validação Automatizada de Funções
 * Validação rigorosa dos cálculos de caldeiraria, conformação e fórmulas industriais.
 */

const fs = require('fs');
const path = require('path');

// Cores para exibição no terminal
const RESET = "\x1b[0m";
const BOLD = "\x1b[1m";
const GREEN = "\x1b[32m";
const RED = "\x1b[31m";
const CYAN = "\x1b[36m";
const YELLOW = "\x1b[33m";
const ORANGE = "\x1b[38;5;208m";

let totalTests = 0;
let passedTests = 0;
let failedTests = 0;

function assert(condition, testName, details = "") {
    totalTests++;
    if (condition) {
        passedTests++;
        console.log(`  ${GREEN}✔ [PASS]${RESET} ${testName} ${details ? `${CYAN}(${details})${RESET}` : ""}`);
    } else {
        failedTests++;
        console.log(`  ${RED}✖ [FAIL]${RESET} ${testName} ${details ? `${YELLOW}${details}${RESET}` : ""}`);
    }
}

function formatPtBr(num, decimals = 2, useGrouping = false) {
    return num.toLocaleString('pt-BR', {
        minimumFractionDigits: decimals,
        maximumFractionDigits: decimals,
        useGrouping: useGrouping
    });
}

// ==========================================
// 1. MOTOR DE CÁLCULO (Espelho exato do CaldeirariaEngine.kt)
// ==========================================
class CaldeirariaEngineJS {
    static DENSIDADE_ACO_CARBONO = 7.85; // kg / (m² · mm)

    static calculateCylinder({ diametroExterno, espessura = 0, folgaSolda = 0, altura = 1000, mode = 'NEUTRAL_AXIS' }) {
        if (diametroExterno <= 0) {
            throw new Error("O diâmetro deve ser maior que zero.");
        }
        if (espessura < 0) {
            throw new Error("A espessura não pode ser negativa.");
        }
        if (folgaSolda < 0) {
            throw new Error("A folga de solda não pode ser negativa.");
        }

        const diametroMedio = Math.max(1.0, diametroExterno - espessura);

        let dCalc = diametroExterno;
        if (mode === 'NEUTRAL_AXIS') {
            dCalc = diametroMedio;
        } else if (mode === 'INTERNAL_DIAMETER') {
            dCalc = diametroExterno + espessura;
        }

        // Comprimento bruto = π × D
        const comprimentoBruto = Math.PI * dCalc;

        // Comprimento final da chapa cortada = Comprimento bruto - Folga
        const comprimentoChapa = Math.max(0.0, comprimentoBruto - folgaSolda);

        // Comparações de Fabricação
        const comprimentoDiametroExterno = Math.max(0.0, Math.PI * diametroExterno - folgaSolda);
        const comprimentoDiametroMedio = Math.max(0.0, Math.PI * diametroMedio - folgaSolda);
        const diferencaPerimetroSobra = Math.PI * espessura;

        // Área da chapa
        const alturaEfetiva = altura > 0 ? altura : 1000.0;
        const areaMm2 = comprimentoChapa * alturaEfetiva;
        const areaM2 = areaMm2 / 1_000_000.0;

        // Peso estimado em aço carbono
        const pesoKg = espessura > 0 ? (areaM2 * espessura * this.DENSIDADE_ACO_CARBONO) : 0.0;

        const alerta = (espessura > 0 && diferencaPerimetroSobra >= 0.5)
            ? `ATENÇÃO CALANDRAGEM: Cortar pelo Diâmetro Externo gera sobra de ${diferencaPerimetroSobra.toFixed(2)} mm em relação ao Diâmetro Médio (Dm).`
            : null;

        return {
            diametroCalculado: dCalc,
            diametroMedio,
            comprimentoBruto,
            comprimentoChapa,
            comprimentoDiametroExterno,
            comprimentoDiametroMedio,
            diferencaPerimetroSobra,
            areaMm2,
            areaM2,
            pesoKg,
            alerta
        };
    }
}

console.log(`\n${BOLD}${ORANGE}======================================================================${RESET}`);
console.log(`${BOLD}${ORANGE}     CALDEPRO BR - SUÍTE DE TESTES E VALIDAÇÃO DE FUNÇÕES            ${RESET}`);
console.log(`${BOLD}${ORANGE}======================================================================${RESET}\n`);

// ==========================================
// TESTE 1: CASO DE REFERÊNCIA DO USUÁRIO
// ==========================================
console.log(`${BOLD}${YELLOW}1. Teste do Caso de Referência do Usuário (D = 500 mm)${RESET}`);
try {
    const res = CaldeirariaEngineJS.calculateCylinder({
        diametroExterno: 500,
        espessura: 0,
        folgaSolda: 0,
        altura: 1000,
        mode: 'EXTERNAL_DIAMETER'
    });

    const compFormatado = formatPtBr(res.comprimentoChapa, 2);
    assert(compFormatado === "1570,80", "Comprimento exato de desenvolvimento", `Valor: ${compFormatado} mm | Esperado: 1570,80 mm`);
    
    const areaFormatada = formatPtBr(res.areaM2, 4);
    assert(areaFormatada === "1,5708", "Área da chapa em m² (H = 1000mm)", `Valor: ${areaFormatada} m²`);
    
    assert(Math.abs(res.comprimentoChapa - (Math.PI * 500)) < 0.0001, "Precisão de ponto flutuante com Math.PI");
} catch (e) {
    assert(false, "Falha crítica no teste de referência", e.message);
}

// ==========================================
// TESTE 2: DESCONTO DE FOLGA DE SOLDA (RAIZ)
// ==========================================
console.log(`\n${BOLD}${YELLOW}2. Teste de Desconto de Folga de Solda (Abertura de Raiz)${RESET}`);
try {
    const folga = 2.5; // 2,5 mm de folga para abertura de raiz
    const res = CaldeirariaEngineJS.calculateCylinder({
        diametroExterno: 500,
        espessura: 0,
        folgaSolda: folga,
        altura: 1000,
        mode: 'EXTERNAL_DIAMETER'
    });

    const esperado = (Math.PI * 500) - folga; // 1570.7963 - 2.5 = 1568.2963
    const obtido = res.comprimentoChapa;
    assert(Math.abs(obtido - esperado) < 0.001, `Desconto de ${folga}mm na chapa`, `Obtido: ${formatPtBr(obtido)} mm | Esperado: ${formatPtBr(esperado)} mm`);
} catch (e) {
    assert(false, "Falha no teste de folga de solda", e.message);
}

// ==========================================
// TESTE 3: LINHA NEUTRA INDUSTRIAL (CALANDRAGEM REAL)
// ==========================================
console.log(`\n${BOLD}${YELLOW}3. Teste do Modo Linha / Fibra Neutra (Dext - e)${RESET}`);
const espessurasParaTestar = [
    { nome: "Chapa 1/8\" (3,18 mm)", esp: 3.18, dExt: 600 },
    { nome: "Chapa 1/4\" (6,35 mm)", esp: 6.35, dExt: 600 },
    { nome: "Chapa 3/8\" (9,53 mm)", esp: 9.53, dExt: 800 },
    { nome: "Chapa 1/2\" (12,70 mm)", esp: 12.70, dExt: 1000 }
];

espessurasParaTestar.forEach(item => {
    const dNeutroEsperado = item.dExt - item.esp;
    const res = CaldeirariaEngineJS.calculateCylinder({
        diametroExterno: item.dExt,
        espessura: item.esp,
        folgaSolda: 0,
        altura: 1200,
        mode: 'NEUTRAL_AXIS'
    });

    assert(
        Math.abs(res.diametroCalculado - dNeutroEsperado) < 0.0001,
        `Diâmetro Neutro para ${item.nome}`,
        `Dneutro = ${formatPtBr(res.diametroCalculado)} mm (Dext ${item.dExt} - esp ${item.esp})`
    );

    const compEsperado = Math.PI * dNeutroEsperado;
    assert(
        Math.abs(res.comprimentoChapa - compEsperado) < 0.001,
        `Perímetro pela fibra neutra em ${item.nome}`,
        `L = ${formatPtBr(res.comprimentoChapa)} mm`
    );
});

// ==========================================
// TESTE 4: CASO CRÍTICO DE VASO / TANQUE E CRITÉRIO DE CALANDRAGEM (D = 3500 mm, e = 12.5 mm)
// ==========================================
console.log(`\n${BOLD}${YELLOW}4. Teste de Critério de Fabricação: Diâmetro Médio vs Externo (D = 3500 mm, e = 12.5 mm)${RESET}`);
try {
    const res = CaldeirariaEngineJS.calculateCylinder({
        diametroExterno: 3500,
        espessura: 12.5,
        folgaSolda: 0,
        altura: 2000,
        mode: 'NEUTRAL_AXIS'
    });

    assert(res.diametroMedio === 3487.5, "Diâmetro Médio Dm = 3500 - 12.5", `Dm: ${res.diametroMedio} mm`);
    
    const compMedioFmt = formatPtBr(res.comprimentoDiametroMedio, 2, true);
    assert(compMedioFmt === "10.956,30", "Comprimento pelo Diâmetro Médio C = π × 3487,5", `Valor: ${compMedioFmt} mm | Esperado: 10.956,30 mm`);

    const compExtFmt = formatPtBr(res.comprimentoDiametroExterno, 2, true);
    assert(compExtFmt === "10.995,57", "Comprimento pelo Diâmetro Externo C = π × 3500", `Valor: ${compExtFmt} mm | Esperado: 10.995,57 mm`);

    const diferencaFmt = formatPtBr(res.diferencaPerimetroSobra, 2, true);
    assert(diferencaFmt === "39,27", "Diferença / Sobra de Chapa ΔC = π × 12.5", `Divergência: ${diferencaFmt} mm | Esperado: 39,27 mm`);

    assert(res.alerta !== null, "Geração de alerta preventivo de calandragem e montagem");
} catch (e) {
    assert(false, "Falha no teste do caso de vaso/tanque D=3500 e=12.5", e.message);
}

// ==========================================
// TESTE 5: CÁLCULO DE PESO EM AÇO CARBONO
// ==========================================
console.log(`\n${BOLD}${YELLOW}5. Teste de Cálculo de Massa / Peso (Aço Carbono: 7,85 kg/m²/mm)${RESET}`);
try {
    // Chapa de 1m x 1m x 10mm de espessura -> Área = 1 m² -> Peso = 1 * 10 * 7.85 = 78.5 kg
    const res = CaldeirariaEngineJS.calculateCylinder({
        diametroExterno: 1000 / Math.PI, // Diâmetro que gera perímetro de 1000 mm (1 metro)
        espessura: 10.0,
        folgaSolda: 0,
        altura: 1000, // 1 metro
        mode: 'EXTERNAL_DIAMETER'
    });

    const pesoFormatado = formatPtBr(res.pesoKg, 1);
    assert(pesoFormatado === "78,5", "Massa teórica do Aço Carbono (1m² × 10mm × 7,85)", `Peso obtido: ${pesoFormatado} kg | Esperado: 78,5 kg`);
} catch (e) {
    assert(false, "Falha no teste de peso", e.message);
}

// ==========================================
// TESTE 6: MODO DIÂMETRO INTERNO (Dint + e)
// ==========================================
console.log(`\n${BOLD}${YELLOW}6. Teste do Modo Diâmetro Interno (Cota interna livre)${RESET}`);
try {
    const dInt = 500;
    const esp = 8;
    const res = CaldeirariaEngineJS.calculateCylinder({
        diametroExterno: dInt,
        espessura: esp,
        folgaSolda: 0,
        altura: 1000,
        mode: 'INTERNAL_DIAMETER'
    });

    const dCalcEsperado = dInt + esp; // 508 mm
    assert(res.diametroCalculado === dCalcEsperado, "Diâmetro de cálculo ajustado com Dint + e", `Dcalc: ${res.diametroCalculado} mm`);
    const compEsperado = Math.PI * 508;
    assert(Math.abs(res.comprimentoChapa - compEsperado) < 0.001, "Comprimento correspondente a Dint + e");
} catch (e) {
    assert(false, "Falha no teste de diâmetro interno", e.message);
}

// ==========================================
// TESTE 7: TRATAMENTO DE ERROS E CASOS DE BORDA
// ==========================================
console.log(`\n${BOLD}${YELLOW}7. Teste de Robustez e Casos Limite${RESET}`);
try {
    let caughtZero = false;
    try {
        CaldeirariaEngineJS.calculateCylinder({ diametroExterno: 0 });
    } catch (e) {
        caughtZero = true;
    }
    assert(caughtZero, "Rejeita Diâmetro menor ou igual a zero com exceção");

    let caughtNegThickness = false;
    try {
        CaldeirariaEngineJS.calculateCylinder({ diametroExterno: 500, espessura: -5 });
    } catch (e) {
        caughtNegThickness = true;
    }
    assert(caughtNegThickness, "Rejeita Espessura negativa com exceção");

    let caughtNegWeldGap = false;
    try {
        CaldeirariaEngineJS.calculateCylinder({ diametroExterno: 500, folgaSolda: -2 });
    } catch (e) {
        caughtNegWeldGap = true;
    }
    assert(caughtNegWeldGap, "Rejeita Folga de Solda negativa com exceção");

    // Folga maior que o perímetro não deve produzir valor negativo de chapa
    const resFolgaGrande = CaldeirariaEngineJS.calculateCylinder({
        diametroExterno: 100,
        folgaSolda: 5000 // folga excessiva
    });
    assert(resFolgaGrande.comprimentoChapa === 0, "Tratamento de folga excessiva não permite chapa negativa (clamp em 0)");

} catch (e) {
    assert(false, "Falha nos testes de robustez", e.message);
}

// ==========================================
// TESTE 8: INTEGRIDADE DOS ARQUIVOS DO PROJETO ANDROID E SIMULADOR
// ==========================================
console.log(`\n${BOLD}${YELLOW}8. Auditoria de Arquivos e Integridade do Projeto${RESET}`);
const baseDir = path.resolve(__dirname, '..');

const arquivosEssenciais = [
    { caminho: 'CaldePro_BR_Simulador.html', desc: 'Simulador Offline HTML/Mobile' },
    { caminho: 'index.html', desc: 'Página GitHub Pages (Mobile)' },
    { caminho: 'README.md', desc: 'Documentação Técnica' },
    { caminho: 'build.gradle.kts', desc: 'Build Gradle Root' },
    { caminho: 'app/build.gradle.kts', desc: 'Build Gradle App (Compose)' },
    { caminho: 'app/src/main/AndroidManifest.xml', desc: 'Manifest Android' },
    { caminho: 'app/src/main/java/com/caldepro/br/MainActivity.kt', desc: 'MainActivity' },
    { caminho: 'app/src/main/java/com/caldepro/br/domain/calculator/CaldeirariaEngine.kt', desc: 'Motor Kotlin CaldeirariaEngine' },
    { caminho: 'app/src/main/java/com/caldepro/br/ui/screens/HomeScreen.kt', desc: 'Tela Inicial (2 Funcionalidades)' },
    { caminho: 'app/src/main/java/com/caldepro/br/ui/screens/CylinderScreen.kt', desc: 'Tela Módulo 1 (Cilindro)' },
    { caminho: 'app/src/test/java/com/caldepro/br/CaldeirariaEngineTest.kt', desc: 'Testes Unitários JUnit' }
];

arquivosEssenciais.forEach(item => {
    const fullPath = path.join(baseDir, item.caminho);
    const existe = fs.existsSync(fullPath);
    assert(existe, `Arquivo: ${item.caminho}`, item.desc);
});

// Verifica se apenas as 2 funcionalidades principais estão presentes no HomeScreen.kt e no Simulador HTML
try {
    const homeKt = fs.readFileSync(path.join(baseDir, 'app/src/main/java/com/caldepro/br/ui/screens/HomeScreen.kt'), 'utf8');
    const simuladorHtml = fs.readFileSync(path.join(baseDir, 'CaldePro_BR_Simulador.html'), 'utf8');
    const indexHtml = fs.readFileSync(path.join(baseDir, 'index.html'), 'utf8');

    const botoesEsperados = [
        "Desenvolvimento de Cilindro",
        "Desenvolvimento de Cone"
    ];

    const botoesRemovidos = [
        "Redução Concêntrica",
        "Curva de Gomos",
        "Peso da Chapa",
        "Peso do Tubo",
        "Volume de Tanques",
        "Pitágoras",
        "Conversor mm/pol"
    ];

    let todosKt = botoesEsperados.every(b => homeKt.includes(b)) && botoesRemovidos.every(b => !homeKt.includes(b));
    assert(todosKt, "HomeScreen.kt mantém apenas as 2 funcionalidades principais");

    let todosHtml = botoesEsperados.every(b => simuladorHtml.includes(b)) && botoesRemovidos.every(b => !simuladorHtml.includes(b));
    assert(todosHtml, "CaldePro_BR_Simulador.html mantém apenas as 2 funcionalidades principais");

    assert(simuladorHtml === indexHtml, "index.html está 100% sincronizado com CaldePro_BR_Simulador.html");

} catch (e) {
    assert(false, "Erro ao inspecionar arquivos", e.message);
}

// ==========================================
// RESUMO FINAL
// ==========================================
console.log(`\n${BOLD}${ORANGE}----------------------------------------------------------------------${RESET}`);
console.log(`${BOLD}RESUMO GERAL DA VALIDAÇÃO:${RESET}`);
console.log(`  Total de verificações realizadas: ${BOLD}${totalTests}${RESET}`);
console.log(`  Verificações aprovadas:           ${GREEN}${BOLD}${passedTests}${RESET}`);
console.log(`  Verificações reprovadas:          ${failedTests > 0 ? RED : GREEN}${BOLD}${failedTests}${RESET}`);

if (failedTests === 0) {
    console.log(`\n${GREEN}${BOLD}✔ TODOS OS TESTES PASSARAM COM 100% DE SUCESSO!${RESET}`);
    console.log(`${CYAN}O motor de cálculo e os arquivos do CaldePro BR estão validados e em conformidade.${RESET}\n`);
    process.exit(0);
} else {
    console.log(`\n${RED}${BOLD}✖ HOUVE FALHA EM ${failedTests} TESTE(S)!${RESET}\n`);
    process.exit(1);
}
