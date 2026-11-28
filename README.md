# APP-CALDE_PRO-BR: Cálculos Industriais de Caldeiraria e Conformação 📱⚙️

[![Plataforma](https://img.shields.io/badge/Plataforma-Android%20%7C%20Web%20Offline-orange?style=for-the-badge&logo=android)](https://github.com/claudemirpc68-del/APP-CALDE_PRO-BR)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.22-purple?style=for-the-badge&logo=kotlin)](https://kotlinlang.org/)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-green?style=for-the-badge&logo=android)](https://developer.android.com/jetpack/compose)
[![Licença](https://img.shields.io/badge/Licen%C3%A7a-Propriet%C3%A1ria-blue?style=for-the-badge)](https://github.com/claudemirpc68-del/APP-CALDE_PRO-BR)

O **CaldePro BR** é uma suíte de engenharia e aplicação móvel voltada para **chão de fábrica, caldeiraria pesada, soldagem, tubulação industrial e montagem de campo**. Projetado para operar **100% offline**, elimina a dependência de internet em ambientes industriais remotos e oficinas metalúrgicas.

---

## 🛠️ Dashboard Industrial (11 Módulos Especializados)

A interface foi projetada em **alto contraste (Dark Mode Industrial)** com botões de toque amplo para uso com luvas e sob forte iluminação de galpão:

1. **[ Desenvolvimento de Cilindro ]** *(Módulo 1 - Totalmente Operacional e Parametrizado)*
2. **[ Desenvolvimento de Cone ]** *(Cones retos e truncados, geratrizes e ângulos)*
3. **[ Redução Concêntrica ]** *(Transições de diâmetros para dutos e tubulações)*
4. **[ Curva de Gomos ]** *(Curvas de 90°, 45° ou qualquer ângulo em N gomos)*
5. **[ Peso da Chapa ]** *(Aço Carbono, Inox e Alumínio com cálculo por m²)*
6. **[ Peso do Tubo ]** *(Tubos Schedule e milimétricos com opção cheio d'água)*
7. **[ Área da Chapa ]** *(Metragem quadrada para requisição, compra e pintura)*
8. **[ Volume de Tanques ]** *(Cilíndricos verticais/horizontais e tampos torisféricos)*
9. **[ Pitágoras & Esquadro ]** *(Regra 3-4-5, hipotenusa e conferência de diagonais)*
10. **[ Conversor mm / pol ]** *(Milímetros para frações de polegada 1/16", 1/8", decimal)*
11. **[ Configurações ]** *(Precisão de casas decimais e tolerâncias de oficina)*

---

## 📐 Módulo 1: Desenvolvimento de Cilindro (Virolas e Calandragem)

O módulo analisa a conformação plástica da chapa durante o calandramento, considerando o comportamento das fibras externas (tração), internas (compressão) e da **linha neutra**.

### Modos de Cálculo Disponíveis:
* **Diâmetro Médio / Linha Neutra ($D_m = D_{ext} - e$) [RECOMENDADO PARA VASOS & TANQUES]:**
  Padrão técnico adotado em conformidade com as normas **ASME Seção VIII Div. 1** e **ABNT NBR 7821**. Garante que após o calandramento o diâmetro nominal seja atingido com exatidão matemática, eliminando sobras no acoplamento com tampos abaulados, torisféricos e flanges.
* **Diâmetro Externo Direto ($\pi \times D_{ext}$):**
  Utilizado para chapas finas ou quando a especificação requer corte direto pela cota externa sem desconto da fibra neutra.

---

### ⚠️ Observação Crítica de Fabricação: Diâmetro Externo vs Diâmetro Médio

Ao calandrar chapas com espessura ($e > 0$), o traçado pelo Diâmetro Externo gera uma **sobra dimensional sistemática** de:
$$\Delta C = \pi \times D_{ext} - \pi \times (D_{ext} - e) = \pi \times e$$

#### Caso Real Validado em Oficina (Vaso / Tanque Industrial):
* **Diâmetro Externo Nominal ($D_{ext}$):** $3500\text{ mm}$
* **Espessura da Chapa ($e$):** $12,5\text{ mm}$
* **Diâmetro Médio Calculado:** $D_m = 3500 - 12,5 = 3487,50\text{ mm}$
* **Desenvolvimento por Diâmetro Médio ($D_m$):** **$10.956,30\text{ mm}$** ⭐ *(Cota Exata de Corte)*
* **Desenvolvimento por Diâmetro Externo ($D_{ext}$):** **$10.995,57\text{ mm}$**
* **Diferença / Sobra de Chapa na Montagem:** **$+39,27\text{ mm}$** ($\pi \times 12,5$)

> [!WARNING]
> Cortar a virola pelo Diâmetro Externo geraria **quase 40 mm de sobra no perímetro**, gerando desajuste crítico na montagem com os tampos do vaso de pressão. O CaldePro BR alerta o caldeireiro automaticamente em tempo real!

---

### Fórmulas Aplicadas:
$$\text{Diâmetro Médio: } D_m = D_{ext} - e$$
$$\text{Comprimento Bruto: } C_b = \pi \times D_{calc}$$
$$\text{Comprimento de Corte Efetivo: } C = C_b - \text{Folga de Solda (Raiz)}$$
$$\text{Divergência de Perímetro: } \Delta C = \pi \times e$$
$$\text{Área da Chapa: } A = C \times H$$
$$\text{Peso Teórico: } P = A(\text{m}^2) \times e(\text{mm}) \times 7,85\text{ kg/m}^2/\text{mm}$$

---

## 📋 Exemplo de Relatório Técnico de Corte Gerado

```text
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
   • Diâmetro Externo (Dext):     3.500,00 mm
   • Espessura da Chapa (e):         12,50 mm
   • Folga de Solda / Raiz (f):        0,00 mm
   • Altura da Virola / Cota H:   2.000,00 mm
   • Material Base Padrão:        Aço Carbono ABNT 1020 / ASTM A-36
   • Densidade Teórica:           7,85 kg/(m²·mm)
   • Modo Selecionado:            Diâmetro Médio (Dm = Dext - e) [RECOMENDADO]
──────────────────────────────────────────────────────────────────
2. ANÁLISE COMPARATIVA DE CRITÉRIOS DE DESENVOLVIMENTO:
   [A] DIÂMETRO MÉDIO / LINHA NEUTRA (Dm = Dext - e):
       • Diâmetro Médio (Dm):     3.487,50 mm
       • Comprimento da Chapa (Cm):10.956,30 mm  👉 [RECOMENDADO]
       (Garante o diâmetro nominal exato após calandragem mecânica)

   [B] DIÂMETRO EXTERNO DIRETO (Dext):
       • Comprimento da Chapa (Cext): 10.995,57 mm
       (Fórmula básica π × Dext - gera dilatação na montagem)

   [C] DIVERGÊNCIA / SOBRA DE PERÍMETRO (ΔC = π × e):
       • Sobra se cortar por Dext:    +39,27 mm de chapa
       ⚠️ ALERTA CRÍTICO DE MONTAGEM:
       Cortar a chapa por Dext geraria uma SOBRA de cerca de 39,27 mm no perímetro,
       inviabilizando o acoplamento perfeito com tampos torisféricos/elípticos
       e flanges. Para vasos e tanques, adote SEMPRE o Diâmetro Médio (Dm = 3.487,50 mm).
──────────────────────────────────────────────────────────────────
3. PLANO DE CORTE DEFINITIVO (COTAS PARA GUILHOTINA / PLASMA / LASER):
   ⭐ COMPRIMENTO DE CORTE (L):   10.956,30 mm
   ⭐ LARGURA DE CORTE (H):        2.000,00 mm
   ⭐ ESPESSURA NOMINAL (e):          12,50 mm
   • Dimensão da Chapa Plana:     10.956,30 × 2.000,00 × 12,50 mm
   • Área de Chapa Utilizada:     21,9126 m² (21.912.597 mm²)
   • Peso Teórico da Virola:      2.149,63 kg (2,15 toneladas)
──────────────────────────────────────────────────────────────────
4. RECOMENDAÇÕES DE CALANDRAGEM & OFICINA:
   [x] Sentido de conformação: Rolamento paralelo à Altura (2.000 mm).
   [x] Preparação de chanfro em V/X antes da calandragem conforme EPS/WPS.
   [x] Procedimento calandra: 1. Diâmetro Médio; 2. Externo; 3. Springback.
   [x] Conferência de esquadro: Diagonais cruzadas (D1 = D2) antes de calandrar.
   [x] Quebra prévia das pontas da chapa para evitar trecho plano na união.
══════════════════════════════════════════════════════════════════
RESPONSÁVEL TÉCNICO: CALDEPRO BR • ENGENHARIA DE FABRICAÇÃO
══════════════════════════════════════════════════════════════════
```

---

## 📂 Arquitetura do Repositório

```text
APP-CALDE_PRO-BR/
├── app/
│   ├── build.gradle.kts                        # Configurações Gradle, Compose BOM, Material 3
│   ├── proguard-rules.pro                      # Regras de ofuscação e otimização
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml             # Configuração Android offline e orientação
│       │   ├── java/com/caldepro/br/
│       │   │   ├── MainActivity.kt             # Navigation Host do aplicativo
│       │   │   ├── domain/
│       │   │   │   ├── calculator/
│       │   │   │   │   └── CaldeirariaEngine.kt # Motor analítico de cálculo puro
│       │   │   │   └── model/
│       │   │   │       └── CylinderModels.kt    # Modelos de dados e enum de critérios
│       │   │   └── ui/
│       │   │       ├── components/
│       │   │       │   └── IndustrialComponents.kt # Inputs, Cards e Canvas 2D
│       │   │       ├── navigation/
│       │   │       │   └── Screen.kt
│       │   │       ├── screens/
│       │   │       │   ├── HomeScreen.kt        # Dashboard inicial (11 botões)
│       │   │       │   ├── CylinderScreen.kt    # Módulo de calandragem e virolas
│       │   │       │   ├── ModulePlaceholderScreen.kt
│       │   │       │   └── SettingsScreen.kt
│       │   │       └── theme/
│       │   │           ├── Color.kt             # Paleta industrial de alto contraste
│       │   │           ├── Theme.kt
│       │   │           └── Type.kt
│       │   └── res/values/
│       │       ├── colors.xml
│       │       ├── strings.xml
│       │       └── themes.xml
│       └── test/java/com/caldepro/br/
│           └── CaldeirariaEngineTest.kt        # Testes unitários JUnit 4
├── gradle/
│   └── libs.versions.toml                      # Version catalog Gradle
├── test/
│   └── validar_funcoes.js                      # Suíte de testes automatizados (36 testes)
├── ABRIR_APP_CALDEPRO.bat                      # Atalho de 1 clique para abrir no PC
├── TESTAR_NO_CELULAR.bat                       # Inicializador do servidor Wi-Fi para celular
├── EXECUTAR_TESTES.bat                         # Executador da bateria de testes
├── server_mobile.js                            # Servidor local Node.js para PWA no celular
├── CaldePro_BR_Simulador.html                  # Interface gráfica offline interativa
├── build.gradle.kts                            # Build root
├── settings.gradle.kts                         # Settings root
├── gradle.properties                           # Configurações JVM
└── README.md                                   # Documentação técnica completa
```

---

## 🚀 Como Executar

### 1. No Computador (Execução Imediata)
Dê um duplo clique no arquivo:
```cmd
ABRIR_APP_CALDEPRO.bat
```
O simulador industrial abrirá instantaneamente no seu navegador padrão, 100% funcional sem requisições externas.

### 2. No Celular via Wi-Fi Local (PWA)
1. Dê duplo clique em `TESTAR_NO_CELULAR.bat`.
2. No navegador do seu celular (Chrome, Safari ou Edge), acesse o endereço IP exibido no terminal (ex: `http://192.168.18.xxx:8080`).
3. Toque no menu do navegador e selecione **"Adicionar à Tela Inicial"** ou **"Instalar Aplicativo"**. O CaldePro BR funcionará como app nativo no celular!

### 3. No Android Studio
1. Abra o **Android Studio**.
2. Selecione **File > Open** e selecione a pasta `APP CALDE_PRO BR`.
3. Aguarde o sincronismo das dependências Gradle.
4. Execute em um emulador ou conecte seu smartphone Android via USB para compilar o APK.

### 4. Executando os Testes Automatizados
Dê duplo clique em `EXECUTAR_TESTES.bat` ou rode no terminal:
```bash
node test/validar_funcoes.js
```
*36 verificações de engenharia (fibra neutra, desbaste, folga de solda, cálculo de massa e integridade estrutural).*

---

## 👨‍💻 Autor
**Claudemir** • Engenharia de Caldeiraria, Conformação e Automação Industrial.
Projeto mantido em [claudemirpc68-del/APP-CALDE_PRO-BR](https://github.com/claudemirpc68-del/APP-CALDE_PRO-BR).
