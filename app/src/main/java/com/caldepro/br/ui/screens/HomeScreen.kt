package com.caldepro.br.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.caldepro.br.ui.components.IndustrialMenuButton
import com.caldepro.br.ui.navigation.Screen
import com.caldepro.br.ui.theme.*

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        containerColor = IndustrialBackground
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                // Cabeçalho Principal do App
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(IndustrialSurface, RoundedCornerShape(16.dp))
                        .border(1.dp, IndustrialCardBorder, RoundedCornerShape(16.dp))
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = IndustrialOrange,
                            modifier = Modifier.size(14.dp)
                        ) {}
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "CALDEPRO BR",
                            style = MaterialTheme.typography.headlineLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 2.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "BY: CLAUDEMIR",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = IndustrialOrangeLight,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Cálculos Rápidos de Caldeiraria, Solda e Tubulação",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    // Badge 100% Offline
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = WeldGreen.copy(alpha = 0.15f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, WeldGreen)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = WeldGreen,
                                modifier = Modifier.size(8.dp)
                            ) {}
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "100% OFFLINE • OFICINA & CAMPO",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = WeldGreen
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "MÓDULOS DE CÁLCULO",
                    style = MaterialTheme.typography.labelLarge,
                    color = IndustrialAmber,
                    fontSize = 13.sp,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
            }

            // 1. Desenvolvimento de Cilindro (Módulo Ativo)
            item {
                IndustrialMenuButton(
                    title = "Desenvolvimento de Cilindro",
                    subtitle = "Diâmetro, espessura, folga de solda e corte",
                    badge = "ATIVO v1.0",
                    isPrimary = true,
                    onClick = { navController.navigate(Screen.Cylinder.route) }
                )
            }

            // 2. Desenvolvimento de Cone
            item {
                IndustrialMenuButton(
                    title = "Desenvolvimento de Cone",
                    subtitle = "Cones retos, truncados, raio e abertura angular",
                    onClick = { navController.navigate(Screen.Cone.route) }
                )
            }

            // 3. Redução Concêntrica
            item {
                IndustrialMenuButton(
                    title = "Redução Concêntrica",
                    subtitle = "Transições circulares de diâmetros diferentes",
                    onClick = { navController.navigate(Screen.ConcentricReducer.route) }
                )
            }

            // 4. Curva de Gomos
            item {
                IndustrialMenuButton(
                    title = "Curva de Gomos",
                    subtitle = "Curvas de 90°, 45° ou qualquer grau com N setores",
                    onClick = { navController.navigate(Screen.SegmentElbow.route) }
                )
            }

            // 5. Peso da Chapa
            item {
                IndustrialMenuButton(
                    title = "Peso da Chapa",
                    subtitle = "Aço Carbono, Inox e Alumínio por dimensão e espessura",
                    onClick = { navController.navigate(Screen.PlateWeight.route) }
                )
            }

            // 6. Peso do Tubo
            item {
                IndustrialMenuButton(
                    title = "Peso do Tubo",
                    subtitle = "Tubulações industriais schedule e milimétricas",
                    onClick = { navController.navigate(Screen.PipeWeight.route) }
                )
            }

            // 7. Área da Chapa
            item {
                IndustrialMenuButton(
                    title = "Área da Chapa",
                    subtitle = "Metragem quadrada (m²) para corte e orçamento",
                    onClick = { navController.navigate(Screen.PlateArea.route) }
                )
            }

            // 8. Volume de Tanques
            item {
                IndustrialMenuButton(
                    title = "Volume de Tanques",
                    subtitle = "Cilíndricos verticais, horizontais e tampos torisféricos",
                    onClick = { navController.navigate(Screen.TankVolume.route) }
                )
            }

            // 9. Pitágoras
            item {
                IndustrialMenuButton(
                    title = "Pitágoras",
                    subtitle = "Triângulos, hipotenusas, esquadro 3-4-5 e diagonais",
                    onClick = { navController.navigate(Screen.Pythagoras.route) }
                )
            }

            // 10. Conversor mm/pol
            item {
                IndustrialMenuButton(
                    title = "Conversor mm/pol",
                    subtitle = "Milímetros, polegadas fracionárias (1/16, 1/8) e decimais",
                    onClick = { navController.navigate(Screen.Converter.route) }
                )
            }

            // 11. Configurações
            item {
                IndustrialMenuButton(
                    title = "Configurações",
                    subtitle = "Casas decimais, tolerâncias e preferências de cálculo",
                    onClick = { navController.navigate(Screen.Settings.route) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
