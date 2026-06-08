package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AssetCategory
import java.text.NumberFormat
import java.util.Locale

// Custom design theme tokens
object SoodsanjTheme {
    val DeepObsidian = Color(0xFF1A1C1E)      // Charcoal screen background
    val CardNavy = Color(0xFF232629)          // Slate card containers
    val LightNavy = Color(0xFF2D2F33)         // Input/Chip dark accent background
    val AccentGold = Color(0xFFD2E3FF)         // Light Periwinkle blue highlight
    val PositiveGreen = Color(0xFFB4EBB7)      // Pastel soft green for gains
    val NegativeRed = Color(0xFFBA1A1A)        // Balanced dark red for losses
    val SkyBlue = Color(0xFFA8C7FA)            // Soft blue details
    val TextMuted = Color(0xFFC4C6D0)          // Secondary gray text
    val PremiumPurple = Color(0xFFC2E7FF)      // Secondary periwinkle/blue for Crypto
    
    val RadialBackground = Brush.linearGradient(
        colors = listOf(Color(0xFF1A1C1E), Color(0xFF141517)),
        start = Offset(0f, 0f),
        end = Offset(1000f, 1800f)
    )
}

// Format utilities supporting Tomans / Rials & Farsi conversion
object SoodsanjFormatter {
    private val englishLocale = Locale.US

    fun toFarsiDigits(input: String): String {
        val farsiChars = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')
        return input.map { char ->
            if (char.isDigit()) {
                farsiChars[char.toString().toInt()]
            } else {
                char
            }
        }.joinToString("")
    }

    fun formatCurrency(
        valueInRials: Double,
        useToman: Boolean = true,
        inFarsi: Boolean = true
    ): String {
        val adjustedValue = if (useToman) valueInRials / 10.0 else valueInRials
        val formatter = NumberFormat.getNumberInstance(englishLocale)
        // Format as integer
        val formattedNumber = formatter.format(Math.round(adjustedValue))
        
        val suffix = if (useToman) {
            if (inFarsi) " تومان" else " Toman"
        } else {
            if (inFarsi) " ریال" else " Rial"
        }

        val result = formattedNumber + suffix
        return if (inFarsi) toFarsiDigits(result) else result
    }

    fun formatUSD(value: Double, inFarsi: Boolean = true): String {
        val formatter = NumberFormat.getNumberInstance(englishLocale)
        formatter.maximumFractionDigits = 2
        formatter.minimumFractionDigits = 0
        val formatted = "$" + formatter.format(value)
        return if (inFarsi) toFarsiDigits(formatted) else formatted
    }

    fun formatPercent(value: Double, inFarsi: Boolean = true): String {
        val formatted = String.format(englishLocale, "%s%.2f%%", if (value >= 0) "+" else "", value)
        return if (inFarsi) toFarsiDigits(formatted) else formatted
    }
}

@Composable
fun RtlLayoutWrapper(isPersian: Boolean, content: @Composable () -> Unit) {
    val direction = if (isPersian) LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        content()
    }
}

// A beautiful, highly-polished customized interactive card supporting Geometric Balance rules
@Composable
fun MainCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color = SoodsanjTheme.CardNavy,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val isAccent = backgroundColor == SoodsanjTheme.AccentGold
    val shape = if (isAccent) RoundedCornerShape(32.dp) else RoundedCornerShape(16.dp)
    val border = if (isAccent) null else androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF44474E))

    Card(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        border = border,
        elevation = CardDefaults.cardElevation(defaultElevation = if (isAccent) 8.dp else 2.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth().clip(shape)) {
            if (isAccent) {
                // Architectural background circle decoration matching the design HTML
                Canvas(
                    modifier = Modifier
                        .size(128.dp)
                        .align(Alignment.TopStart)
                ) {
                    drawCircle(
                        color = Color(0xFF44474E).copy(alpha = 0.1f),
                        radius = 64.dp.toPx(),
                        center = Offset(-16.dp.toPx(), -16.dp.toPx())
                    )
                }
            }
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                content()
            }
        }
    }
}

// Financial change pills (e.g. green for profits, red for losses)
@Composable
fun ProfitPill(
    value: Double,
    percent: Double,
    useToman: Boolean = true,
    inFarsi: Boolean = true,
    isInflationAdjusted: Boolean = false,
    onDarkAccentCard: Boolean = false
) {
    val isPositive = value >= 0
    val backColor = if (onDarkAccentCard) {
        Color(0xFF003354)
    } else {
        if (isPositive) Color(0x15B4EBB7) else Color(0x15BA1A1A)
    }
    val contentColor = if (onDarkAccentCard) {
        Color.White
    } else {
        if (isPositive) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed
    }
    val icon = if (isPositive) Icons.Default.ArrowUpward else Icons.Default.ArrowDownward
    
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(backColor)
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(14.dp)
            )
            val displayValue = if (Math.abs(value) > 1000) {
                SoodsanjFormatter.formatCurrency(Math.abs(value), useToman, inFarsi)
            } else ""

            val typeText = if (isInflationAdjusted) {
                if (inFarsi) " (واقعی)" else " (Real)"
            } else ""

            Text(
                text = "${SoodsanjFormatter.formatPercent(percent, inFarsi)}${if (displayValue.isNotEmpty()) " / $displayValue" else ""}$typeText",
                color = contentColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// Custom allocation ring element with beautiful concentric paths or arcs
@Composable
fun AllocationRing(
    allocation: Map<AssetCategory, Double>,
    inFarsi: Boolean,
    modifier: Modifier = Modifier
) {
    val categoriesOrder = AssetCategory.values()
    val colors = listOf(
        SoodsanjTheme.AccentGold, // GOLD
        SoodsanjTheme.SkyBlue,    // COIN
        SoodsanjTheme.PositiveGreen, // CURRENCY
        SoodsanjTheme.PremiumPurple, // CRYPTO
        SoodsanjTheme.TextMuted    // METAL
    )

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        // Render Canvas arc
        Canvas(modifier = Modifier.size(110.dp)) {
            var startAngle = -90f
            allocation.forEach { (cat, weight) ->
                val sweepAngle = (weight * 360f).toFloat()
                if (sweepAngle > 0) {
                    val colorIndex = cat.ordinal % colors.size
                    drawArc(
                        color = colors[colorIndex],
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = false,
                        style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round),
                        size = Size(size.width, size.height)
                    )
                    startAngle += sweepAngle
                }
            }
            if (allocation.isEmpty() || allocation.values.sum() == 0.0) {
                drawCircle(
                    color = Color.DarkGray,
                    radius = size.width / 2,
                    style = Stroke(width = 8.dp.toPx())
                )
            }
        }

        // Render legends
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(start = 12.dp)
        ) {
            categoriesOrder.forEachIndexed { index, cat ->
                val weight = allocation[cat] ?: 0.0
                if (weight > 0) {
                    val colorIndex = cat.ordinal % colors.size
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(colors[colorIndex])
                        )
                        val catLabel = when (cat) {
                            AssetCategory.GOLD -> if (inFarsi) "طلا" else "Gold"
                            AssetCategory.COIN -> if (inFarsi) "سکه" else "Coins"
                            AssetCategory.CURRENCY -> if (inFarsi) "ارز" else "Currencies"
                            AssetCategory.CRYPTO -> if (inFarsi) "رمزارز" else "Crypto"
                            AssetCategory.METAL -> if (inFarsi) "فلزات گرانبها" else "Metals"
                        }
                        Text(
                            text = "$catLabel: ${SoodsanjFormatter.toFarsiDigits(String.format("%.1f%%", weight * 100))}",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

// Gorgeous native line chart for financial performance comparison
@Composable
fun PerformanceChart(
    points: List<Float> = listOf(2.5f, 3f, 2.2f, 4.5f, 5.1f, 4.0f, 6.2f, 7.5f),
    labels: List<String> = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug"),
    accentColor: Color = SoodsanjTheme.PositiveGreen,
    modifier: Modifier = Modifier
) {
    if (points.isEmpty()) return

    val animatedProgress = remember { Animatable(0f) }
    LaunchedEffect(points) {
        animatedProgress.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
        ) {
            val width = size.width
            val height = size.height
            val spacing = width / (points.size - 1)

            val minVal = points.minOrNull() ?: 0f
            val maxVal = points.maxOrNull() ?: 10f
            val valueRange = if (maxVal == minVal) 1f else (maxVal - minVal)

            val path = Path()
            val fillPath = Path()

            val coordinates = points.mapIndexed { idx, p ->
                val x = idx * spacing
                // Normalize and invert Y axis
                val y = height - ((p - minVal) / valueRange * (height - 30f) + 15f)
                Offset(x, y)
            }

            // Draw line
            coordinates.forEachIndexed { idx, point ->
                val animatedY = height - (height - point.y) * animatedProgress.value
                if (idx == 0) {
                    path.moveTo(point.x, animatedY)
                    fillPath.moveTo(point.x, height)
                    fillPath.lineTo(point.x, animatedY)
                } else {
                    val prev = coordinates[idx - 1]
                    val prevAnimatedY = height - (height - prev.y) * animatedProgress.value
                    
                    // Bezier transition curves
                    path.cubicTo(
                        (prev.x + point.x) / 2f, prevAnimatedY,
                        (prev.x + point.x) / 2f, animatedY,
                        point.x, animatedY
                    )
                    fillPath.cubicTo(
                        (prev.x + point.x) / 2f, prevAnimatedY,
                        (prev.x + point.x) / 2f, animatedY,
                        point.x, animatedY
                    )
                }
                if (idx == points.size - 1) {
                    fillPath.lineTo(point.x, height)
                    fillPath.close()
                }
            }

            // Draw shadow fill
            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    colors = listOf(accentColor.copy(alpha = 0.22f), Color.Transparent),
                    startY = 0f,
                    endY = height
                )
            )

            // Draw line path
            drawPath(
                path = path,
                color = accentColor,
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )

            // Draw pulse point at the last element
            if (coordinates.isNotEmpty()) {
                val lastPoint = coordinates.last()
                val lastAnimatedY = height - (height - lastPoint.y) * animatedProgress.value
                drawCircle(
                    color = Color.White,
                    radius = 5.dp.toPx(),
                    center = Offset(lastPoint.x, lastAnimatedY)
                )
                drawCircle(
                    color = accentColor,
                    radius = 8.dp.toPx(),
                    center = Offset(lastPoint.x, lastAnimatedY),
                    style = Stroke(width = 2.dp.toPx())
                )
            }
        }

        // Labels
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            labels.forEach { label ->
                Text(
                    text = label,
                    color = SoodsanjTheme.TextMuted,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
