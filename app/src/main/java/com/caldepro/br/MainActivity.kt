package com.caldepro.br

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.caldepro.br.ui.navigation.Screen
import com.caldepro.br.ui.screens.*
import com.caldepro.br.ui.theme.CaldeProBRTheme
import com.caldepro.br.ui.theme.IndustrialBackground

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CaldeProBRTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = IndustrialBackground
                ) {
                    CaldeProAppNavigation()
                }
            }
        }
    }
}

@Composable
fun CaldeProAppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Tela Inicial com os 11 botões
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }

        // Módulo 1 - Desenvolvimento de Cilindro
        composable(Screen.Cylinder.route) {
            CylinderScreen(navController = navController)
        }

        // Módulos adicionais mapeados
        composable(Screen.Cone.route) {
            ModulePlaceholderScreen(
                navController = navController,
                moduleTitle = "Desenvolvimento de Cone",
                description = "Cálculo analítico para traçado e corte de cones retos e truncados.",
                upcomingFeatures = listOf(
                    "Raio Maior (R) e Raio Menor (r)",
                    "Abertura Angular (θ em graus)",
                    "Geratriz e Altura do Cone",
                    "Planificação de chapa em arco"
                )
            )
        }

        composable(Screen.ConcentricReducer.route) {
            ModulePlaceholderScreen(
                navController = navController,
                moduleTitle = "Redução Concêntrica",
                description = "Transições circulares axiais para tubulações e dutos.",
                upcomingFeatures = listOf(
                    "Diâmetro Maior (D1) e Menor (D2)",
                    "Altura da Redução (H)",
                    "Desenvolvimento angular dos setores",
                    "Gabarito de corte para montagem"
                )
            )
        }

        composable(Screen.SegmentElbow.route) {
            ModulePlaceholderScreen(
                navController = navController,
                moduleTitle = "Curva de Gomos",
                description = "Traçado de curvas em gomos (setores cilíndricos angulares).",
                upcomingFeatures = listOf(
                    "Ângulo total (ex: 90°, 45°)",
                    "Quantidade de gomos e meias-virolas",
                    "Raio de linha de centro (R)",
                    "Geratrizes de corte ordenadas"
                )
            )
        }

        composable(Screen.PlateWeight.route) {
            ModulePlaceholderScreen(
                navController = navController,
                moduleTitle = "Peso da Chapa",
                description = "Cálculo preciso de massa para corte, manuseio e guindastes.",
                upcomingFeatures = listOf(
                    "Comprimento × Largura × Espessura",
                    "Aço Carbono (7,85 kg/dm³)",
                    "Aço Inoxidável (8,00 kg/dm³)",
                    "Alumínio (2,70 kg/dm³)"
                )
            )
        }

        composable(Screen.PipeWeight.route) {
            ModulePlaceholderScreen(
                navController = navController,
                moduleTitle = "Peso do Tubo",
                description = "Massa linear e total de tubos industriais schedule e calandrados.",
                upcomingFeatures = listOf(
                    "Diâmetro Externo e Espessura da parede",
                    "Comprimento total da linha",
                    "Peso em vazio e cheio d'água (teste hidrostático)"
                )
            )
        }

        composable(Screen.PlateArea.route) {
            ModulePlaceholderScreen(
                navController = navController,
                moduleTitle = "Área da Chapa",
                description = "Metragem quadrada (m²) para compra de material e pintura.",
                upcomingFeatures = listOf(
                    "Retangular, circular e trapezoidal",
                    "Cálculo de rendimento e sucata",
                    "Área superficial interna e externa"
                )
            )
        }

        composable(Screen.TankVolume.route) {
            ModulePlaceholderScreen(
                navController = navController,
                moduleTitle = "Volume de Tanques",
                description = "Capacidade volumétrica em litros e m³ para caldeiraria pesada.",
                upcomingFeatures = listOf(
                    "Tanques cilíndricos verticais e horizontais",
                    "Tampos Torisféricos (ASME, 2:1)",
                    "Nível régua e arqueação gradual"
                )
            )
        }

        composable(Screen.Pythagoras.route) {
            ModulePlaceholderScreen(
                navController = navController,
                moduleTitle = "Pitágoras & Esquadro",
                description = "Alinhamento e esquadrejamento de estruturas e chapas.",
                upcomingFeatures = listOf(
                    "Cálculo da Hipotenusa (a² + b² = c²)",
                    "Regra clássica do esquadro 3-4-5",
                    "Verificação de diagonais de montagem"
                )
            )
        }

        composable(Screen.Converter.route) {
            ModulePlaceholderScreen(
                navController = navController,
                moduleTitle = "Conversor mm / Polegadas",
                description = "Conversão instantânea entre milímetros e frações de polegada.",
                upcomingFeatures = listOf(
                    "Polegadas fracionárias (1/16, 1/8, 1/4, 3/8, etc.)",
                    "Polegadas decimais para mm",
                    "Tabela rápida de chapas e bitolas (MSG/USG)"
                )
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
    }
}
