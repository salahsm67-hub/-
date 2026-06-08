package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.*
import com.example.viewmodel.AppScreen
import com.example.viewmodel.SoodsanjViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(viewModel: SoodsanjViewModel) {
    val isFa by viewModel.isPersian.collectAsState()
    val summary by viewModel.portfolioSummary.collectAsState()
    val analytics by viewModel.analytics.collectAsState()

    RtlLayoutWrapper(isPersian = isFa) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = if (isFa) "گزارشات و تحلیل رفتار سبد" else "Portfolio Performance & Analytics",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { viewModel.navigateTo(AppScreen.DASHBOARD) }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = SoodsanjTheme.DeepObsidian
                    )
                )
            },
            bottomBar = {
                NavigationBar(
                    containerColor = SoodsanjTheme.CardNavy,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        selected = false,
                        onClick = { viewModel.navigateTo(AppScreen.DASHBOARD) },
                        icon = { Icon(Icons.Default.Dashboard, contentDescription = null) },
                        label = { Text(if (isFa) "داشبورد" else "Dashboard") },
                        colors = NavigationBarItemDefaults.colors(
                            unselectedIconColor = SoodsanjTheme.TextMuted,
                            unselectedTextColor = SoodsanjTheme.TextMuted
                        )
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { viewModel.navigateTo(AppScreen.VIRAL_TOOLS) },
                        icon = { Icon(Icons.Default.Calculate, contentDescription = null) },
                        label = { Text(if (isFa) "ویروسی" else "Viral") },
                        colors = NavigationBarItemDefaults.colors(
                            unselectedIconColor = SoodsanjTheme.TextMuted,
                            unselectedTextColor = SoodsanjTheme.TextMuted
                        )
                    )
                    NavigationBarItem(
                        selected = true,
                        onClick = { },
                        icon = { Icon(Icons.Default.Analytics, contentDescription = null) },
                        label = { Text(if (isFa) "گزارش‌ها" else "Reports") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = SoodsanjTheme.AccentGold,
                            selectedTextColor = SoodsanjTheme.AccentGold,
                            indicatorColor = SoodsanjTheme.LightNavy,
                            unselectedIconColor = SoodsanjTheme.TextMuted,
                            unselectedTextColor = SoodsanjTheme.TextMuted
                        )
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { viewModel.navigateTo(AppScreen.PM_VISION_ADVISOR) },
                        icon = { Icon(Icons.Default.ModelTraining, contentDescription = null) },
                        label = { Text(if (isFa) "راهنما" else "Roadmap") },
                        colors = NavigationBarItemDefaults.colors(
                            unselectedIconColor = SoodsanjTheme.TextMuted,
                            unselectedTextColor = SoodsanjTheme.TextMuted
                        )
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { viewModel.navigateTo(AppScreen.SETTINGS) },
                        icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                        label = { Text(if (isFa) "تنظیمات" else "Settings") },
                        colors = NavigationBarItemDefaults.colors(
                            unselectedIconColor = SoodsanjTheme.TextMuted,
                            unselectedTextColor = SoodsanjTheme.TextMuted
                        )
                    )
                }
            },
            containerColor = SoodsanjTheme.DeepObsidian
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Best / Worst Performance highlight
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Best performer Card
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(130.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = SoodsanjTheme.CardNavy)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isFa) "برترین عملکرد" else "Best Gain",
                                    color = SoodsanjTheme.TextMuted,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Icon(
                                    imageVector = Icons.Default.TrendingUp,
                                    contentDescription = null,
                                    tint = SoodsanjTheme.PositiveGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            
                            Column {
                                Text(
                                    text = analytics.bestAsset,
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = SoodsanjFormatter.formatPercent(analytics.bestReturnPercent, isFa),
                                    color = SoodsanjTheme.PositiveGreen,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Worst Performer Card
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(130.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = SoodsanjTheme.CardNavy)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isFa) "ضعیف‌ترین عملکرد" else "Weakest Gain",
                                    color = SoodsanjTheme.TextMuted,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Icon(
                                    imageVector = Icons.Default.TrendingDown,
                                    contentDescription = null,
                                    tint = SoodsanjTheme.NegativeRed,
                                    modifier = Modifier.size(16.dp)
                                )
                            }

                            Column {
                                Text(
                                    text = analytics.worstAsset,
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = SoodsanjFormatter.formatPercent(analytics.worstReturnPercent, isFa),
                                    color = SoodsanjTheme.NegativeRed,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Diversification & Risk Score Cards
                MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                    Text(
                        text = if (isFa) "کیفیت توزیع سبد دارایی" else "Diversification & Strategic Risk Scoring",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Diversification Progress
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = if (isFa) "امتیاز تنوع‌بخشی دارایی" else "Diversification Rating", color = SoodsanjTheme.TextMuted, fontSize = 12.sp)
                            Text(
                                text = "${SoodsanjFormatter.toFarsiDigits(analytics.diversificationScore.toString())} / ۱۰۰",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(SoodsanjTheme.LightNavy),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (analytics.diversificationScore > 60) (if (isFa) "عالی" else "Good")
                                       else if (analytics.diversificationScore > 30) (if (isFa) "متوسط" else "Mid")
                                       else (if (isFa) "ضعیف" else "Low"),
                                color = if (analytics.diversificationScore > 60) SoodsanjTheme.PositiveGreen else SoodsanjTheme.AccentGold,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    LinearProgressIndicator(
                        progress = { analytics.diversificationScore / 100f },
                        color = SoodsanjTheme.AccentGold,
                        trackColor = SoodsanjTheme.LightNavy,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Speculation Risk index
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = if (isFa) "شاخص ریسک و نوسان‌پذیری سبد" else "Portfolio Volatility Index", color = SoodsanjTheme.TextMuted, fontSize = 12.sp)
                            Text(
                                text = "${SoodsanjFormatter.toFarsiDigits(analytics.riskScore.toString())} / ۱۰۰",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = if (analytics.riskScore > 70) (if (isFa) "بسیار بالا (رمزارزی)" else "High (Crypto-heavy)")
                                   else if (analytics.riskScore > 40) (if (isFa) "متعادل (ارزی-فلز)" else "Balanced")
                                   else (if (isFa) "سیاست محافظه‌کارانه" else "Conservative (Gold)"),
                            color = if (analytics.riskScore > 70) SoodsanjTheme.NegativeRed else SoodsanjTheme.PositiveGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    LinearProgressIndicator(
                        progress = { analytics.riskScore / 100f },
                        color = if (analytics.riskScore > 70) SoodsanjTheme.NegativeRed else SoodsanjTheme.PositiveGreen,
                        trackColor = SoodsanjTheme.LightNavy,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                }

                // Inflation Gap & Cash Depresiaton Card
                MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                    Text(
                        text = if (isFa) "شکاف با نرخ واقعی دلار و تورم" else "The Inflation Gap Index",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isFa) "بررسی اینکه سود سرمایه شما چقدر توانسته با نرخ تضعیف نقدینگی و تورم کشور هماهنگ باشد."
                               else "Measures how far your assets outpace capital devaluation in the Iranian currency ecosystem.",
                        color = SoodsanjTheme.TextMuted,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    val gapValue = summary.inflationGapRials
                    val isBeatingInflation = gapValue >= 0

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(SoodsanjTheme.LightNavy)
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = if (isBeatingInflation) (if (isFa) "منفعت حقیقی شما" else "Real Buying Power Gained")
                                       else (if (isFa) "کسری قدرت خرید سبد" else "Lost Buying Power Gap"),
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = SoodsanjFormatter.formatCurrency(Math.abs(gapValue), true, isFa),
                                color = if (isBeatingInflation) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black
                            )
                        }

                        Icon(
                            imageVector = if (isBeatingInflation) Icons.Default.Shield else Icons.Default.GppBad,
                            contentDescription = null,
                            tint = if (isBeatingInflation) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                // Benchmarking compared to Iranian Bank Deposit (Index comparisons)
                MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                    Text(
                        text = if (isFa) "مقایسه با بازارهای امن رقیب (شاخص رشد پایه‌ای)" else "Competitors Benchmarking (Growth Index)",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Benchmarking variables
                    val portfoliosReturn = summary.absoluteProfitPercent
                    val bankDepositReturn = 20.0 * 3.0 / 12.0 // Iran Banks pay ~20% annual (~1.67% per month. 3 M ≈ 5%)
                    val goldMarketAvg = 45.0 * 3.0 / 12.0

                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        // Portfolio
                        BenchmarkBar(
                            label = if (isFa) "کل سبد سرمایه شما" else "Your Overall Portfolio",
                            percent = portfoliosReturn,
                            color = SoodsanjTheme.AccentGold,
                            isFa = isFa
                        )
                        // Gold marker
                        BenchmarkBar(
                            label = if (isFa) "شاخص میانگین طلا ۱۸" else "Gold 18k Benchmark",
                            percent = goldMarketAvg,
                            color = SoodsanjTheme.SkyBlue,
                            isFa = isFa
                        )
                        // bank
                        BenchmarkBar(
                            label = if (isFa) "سود سپرده بانکی ایران" else "Iran Bank Deposit (Average)",
                            percent = bankDepositReturn,
                            color = SoodsanjTheme.TextMuted,
                            isFa = isFa
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BenchmarkBar(label: String, percent: Double, color: Color, isFa: Boolean) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, color = SoodsanjTheme.TextMuted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(text = SoodsanjFormatter.formatPercent(percent, isFa), color = color, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(4.dp))
        // Bar representation
        val progressVal = Math.min(1.0, Math.max(0.1, percent / 100.0)).toFloat()
        LinearProgressIndicator(
            progress = { progressVal },
            color = color,
            trackColor = SoodsanjTheme.LightNavy,
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
        )
    }
}
