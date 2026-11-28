package com.caldepro.br.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.caldepro.br.ui.theme.*

@Composable
fun IndustrialMenuButton(
    title: String,
    subtitle: String? = null,
    badge: String? = null,
    isPrimary: Boolean = false,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = if (isPrimary) IndustrialCard else IndustrialSurface,
        border = androidx.compose.foundation.BorderStroke(
            width = if (isPrimary) 2.dp else 1.dp,
            color = if (isPrimary) IndustrialOrange else IndustrialCardBorder
        ),
        shadowElevation = if (isPrimary) 4.dp else 1.dp
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 18.dp, vertical = 14.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isPrimary) IndustrialOrangeLight else TextPrimary
                    )
                    if (badge != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = WeldCyan.copy(alpha = 0.2f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, WeldCyan)
                        ) {
                            Text(
                                text = badge,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = WeldCyan
                            )
                        }
                    }
                }
                if (subtitle != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
            Text(
                text = "➔",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = if (isPrimary) IndustrialOrange else TextMuted
            )
        }
    }
}

@Composable
fun IndustrialInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    unit: String = "mm",
    hint: String = "",
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = TextSecondary,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(text = hint, color = TextMuted) },
            trailingIcon = {
                Text(
                    text = unit,
                    color = IndustrialAmber,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(end = 12.dp)
                )
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = ImeAction.Next
            ),
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = IndustrialCard,
                unfocusedContainerColor = IndustrialSurface,
                focusedBorderColor = IndustrialOrange,
                unfocusedBorderColor = IndustrialCardBorder,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            )
        )
    }
}

@Composable
fun ResultHighlightCard(
    label: String,
    value: String,
    unit: String,
    highlight: Boolean = false,
    formulaNote: String? = null
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = if (highlight) Color(0xFF1E2836) else IndustrialCard,
        border = androidx.compose.foundation.BorderStroke(
            width = if (highlight) 2.dp else 1.dp,
            color = if (highlight) WeldCyan else IndustrialCardBorder
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelLarge,
                color = if (highlight) WeldCyan else TextSecondary,
                fontSize = 12.sp,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineLarge,
                    color = if (highlight) Color.White else TextPrimary,
                    fontWeight = FontWeight.Black
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = unit,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (highlight) IndustrialOrange else IndustrialAmber,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }
            if (formulaNote != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = formulaNote,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun PlateCanvasPreview(
    comprimentoMm: Double,
    alturaMm: Double,
    espessuraMm: Double,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(170.dp),
        shape = RoundedCornerShape(12.dp),
        color = IndustrialCard,
        border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialCardBorder)
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            val width = size.width
            val height = size.height

            val padX = 24.dp.toPx()
            val padY = 28.dp.toPx()

            val plateW = width - (padX * 2)
            val plateH = height - (padY * 2)

            // Fundo da chapa de aço
            drawRoundRect(
                color = Color(0xFF2C323D),
                topLeft = Offset(padX, padY),
                size = Size(plateW, plateH),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )

            // Borda da chapa
            drawRoundRect(
                color = IndustrialOrange,
                topLeft = Offset(padX, padY),
                size = Size(plateW, plateH),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
                style = Stroke(width = 2.dp.toPx())
            )

            // Linha tracejada indicando sentido da calandragem / curvatura
            val dashEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
            drawLine(
                color = WeldCyan.copy(alpha = 0.6f),
                start = Offset(padX, padY + plateH / 2),
                end = Offset(padX + plateW, padY + plateH / 2),
                strokeWidth = 1.5.dp.toPx(),
                pathEffect = dashEffect
            )

            // Textos e cotas (utilizando o paint nativo para desenho de caldeiraria)
            val textPaint = android.graphics.Paint().apply {
                color = android.graphics.Color.WHITE
                textSize = 32f
                isAntiAlias = true
                textAlign = android.graphics.Paint.Align.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
            }

            val subPaint = android.graphics.Paint().apply {
                color = android.graphics.Color.parseColor("#9AA5B4")
                textSize = 24f
                isAntiAlias = true
                textAlign = android.graphics.Paint.Align.CENTER
            }

            val cotaComprimento = "Comprimento: ${String.format(java.util.Locale("pt", "BR"), "%.2f", comprimentoMm)} mm"
            val cotaAltura = "Altura: ${String.format(java.util.Locale("pt", "BR"), "%.0f", alturaMm)} mm | e: ${String.format(java.util.Locale("pt", "BR"), "%.1f", espessuraMm)} mm"

            drawContext.canvas.nativeCanvas.drawText(
                cotaComprimento,
                width / 2,
                padY - 8.dp.toPx(),
                textPaint
            )

            drawContext.canvas.nativeCanvas.drawText(
                "⟲ Sentido de Calandragem ⟲",
                width / 2,
                padY + (plateH / 2) - 6f,
                subPaint
            )

            drawContext.canvas.nativeCanvas.drawText(
                cotaAltura,
                width / 2,
                padY + plateH + 20.dp.toPx(),
                subPaint
            )
        }
    }
}
