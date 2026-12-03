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
                    text = "FUNCIONALIDADES",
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
                    badge = "ATIVO",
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

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
