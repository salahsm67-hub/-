package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import com.example.data.PriceRate
import com.example.viewmodel.PortfolioSummary
import com.example.ui.components.*
import com.example.viewmodel.AppScreen
import com.example.viewmodel.SoodsanjViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViralToolsScreen(viewModel: SoodsanjViewModel) {
    val isFa by viewModel.isPersian.collectAsState()
    val rateList by viewModel.rates.collectAsState()
    val summary by viewModel.portfolioSummary.collectAsState()

    var activeCalculatorTab by remember { mutableStateOf(0) } // 0: Scenario Analysis, 1: FOMO, 2: Sold Yesterday

    RtlLayoutWrapper(isPersian = isFa) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = if (isFa) "ابزارهای ویروسی و محاسبات فرضی" else "Viral Financial Calculators",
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
                        selected = true,
                        onClick = { },
                        icon = { Icon(Icons.Default.Calculate, contentDescription = null) },
                        label = { Text(if (isFa) "ویروسی" else "Viral") },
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
                        onClick = { viewModel.navigateTo(AppScreen.REPORTS) },
                        icon = { Icon(Icons.Default.Analytics, contentDescription = null) },
                        label = { Text(if (isFa) "گزارش‌ها" else "Reports") },
                        colors = NavigationBarItemDefaults.colors(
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
                // Top Segment Bar Selector
                ScrollableTabRow(
                    selectedTabIndex = activeCalculatorTab,
                    containerColor = SoodsanjTheme.CardNavy,
                    contentColor = SoodsanjTheme.AccentGold,
                    edgePadding = 8.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                ) {
                    Tab(
                        selected = activeCalculatorTab == 0,
                        onClick = { activeCalculatorTab = 0 },
                        text = { Text(if (isFa) "سناریوی دلار فرضی" else "What-If Slider", fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = activeCalculatorTab == 1,
                        onClick = { activeCalculatorTab = 1 },
                        text = { Text(if (isFa) "ماشین حساب حسرت" else "FOMO Return", fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = activeCalculatorTab == 2,
                        onClick = { activeCalculatorTab = 2 },
                        text = { Text(if (isFa) "دیروز می‌فروختم؟" else "Sold Yesterday", fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                    )
                }

                // Page Displays
                when (activeCalculatorTab) {
                    0 -> WhatIfCalculator(rateList, summary, isFa)
                    1 -> FomoCalculator(rateList, isFa)
                    2 -> SoldYesterdayCalculator(rateList, isFa)
                }
            }
        }
    }
}

// 1. WHAT-IF SCENARIO ANALYSIS WORKBENCH
@Composable
fun WhatIfCalculator(rateList: List<PriceRate>, summary: PortfolioSummary, isFa: Boolean) {
    // Interactive state representing USD price forecast slider (500,000 to 1,000,000 Rials viz 50,000 Toman to 100,000 Toman)
    var hypotheticalUsdRateRials by remember { mutableStateOf(650_000.0) }
    
    // Original Rate average
    val originalUsdExchangeRate = rateList.firstOrNull { it.symbol == "CUR_USD_CASH" }?.priceInRials ?: 600_000.0
    val shiftRatio = hypotheticalUsdRateRials / originalUsdExchangeRate

    val projectedPortfolioValue = summary.totalValueRials * shiftRatio
    val projectedValueUSD = projectedPortfolioValue / originalUsdExchangeRate // Global equivalent in USD
    val projectedAbsoluteProfit = projectedPortfolioValue - summary.totalCostRials

    MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
        Text(
            text = if (isFa) "پیش‌بینی ارزش کل سبد دارایی با تغییر فرضی دلار" 
                   else "Portfolio Projections based on Hypothetical USD rate",
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = if (isFa) "به دلیل همبستگی شدید طلا، سکه و تتر با دلار آزاد در ایران، سناریوسازی قیمت دلار ارزش سبد شما را فوراً بازنگری می‌کند."
                   else "Since Gold, Sovereign Coins, and Cryptocurrencies highly correlate with US Dollar quotes in Iran, shifting the dollar rate changes your entire capital projection instantly.",
            color = SoodsanjTheme.TextMuted,
            fontSize = 12.sp,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Dynamic Slider Quote
        Text(
            text = "${if (isFa) "نرخ فرضی دلار:" else "Hypothetical USD Rate:"} ${SoodsanjFormatter.formatCurrency(hypotheticalUsdRateRials, true, isFa)}",
            color = SoodsanjTheme.AccentGold,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Slider(
            value = hypotheticalUsdRateRials.toFloat(),
            onValueChange = { hypotheticalUsdRateRials = it.toDouble() },
            valueRange = 500_000f..1_000_000f,
            colors = SliderDefaults.colors(
                thumbColor = SoodsanjTheme.AccentGold,
                activeTrackColor = SoodsanjTheme.AccentGold,
                inactiveTrackColor = SoodsanjTheme.LightNavy
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Range guides
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = SoodsanjFormatter.formatCurrency(500_000.0, true, isFa), color = SoodsanjTheme.TextMuted, fontSize = 10.sp)
            Text(text = SoodsanjFormatter.formatCurrency(1_000_000.0, true, isFa), color = SoodsanjTheme.TextMuted, fontSize = 10.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider(color = SoodsanjTheme.LightNavy, thickness = 1.dp)
        Spacer(modifier = Modifier.height(16.dp))

        // Calculations Display
        Text(
            text = if (isFa) "ارزش جدید پورتفو شما در این سناریو:" else "Projected Portfolio Valuation:",
            color = SoodsanjTheme.TextMuted,
            fontSize = 12.sp
        )
        Text(
            text = SoodsanjFormatter.formatCurrency(projectedPortfolioValue, true, isFa),
            color = SoodsanjTheme.PositiveGreen,
            fontSize = 24.sp,
            fontWeight = FontWeight.Black
        )
        Text(
            text = SoodsanjFormatter.formatUSD(projectedValueUSD, isFa),
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Projected Profit Increase
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SoodsanjTheme.LightNavy)
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = if (isFa) "سود ظاهری فرضی:" else "Hypothetical Return:", color = Color.White, fontSize = 13.sp)
            Text(
                text = SoodsanjFormatter.formatCurrency(projectedAbsoluteProfit, true, isFa),
                color = SoodsanjTheme.AccentGold,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

// 2. MISSED PROFIT / FOMO CALCULATOR
@Composable
fun FomoCalculator(rateList: List<PriceRate>, isFa: Boolean) {
    var capitalInputTomans by remember { mutableStateOf("100") } // in Toman hundred thousands or direct
    var selectedFomoAssetSymbol by remember { mutableStateOf("COIN_EMAMI") }
    var durationYears by remember { mutableStateOf(1) } // 1, 2, 3 years

    val targetRate = rateList.firstOrNull { it.symbol == selectedFomoAssetSymbol }
    val label = if (isFa) (targetRate?.nameFa ?: "N/A") else (targetRate?.nameEn ?: "N/A")

    // Realistic growth factor simulation per asset type
    val growthRatePerYear = when {
        selectedFomoAssetSymbol.contains("BTC") -> 0.95 // 95% annual
        selectedFomoAssetSymbol.contains("COIN_EMAMI") -> 0.58 // 58% annual
        selectedFomoAssetSymbol.contains("GOLD") -> 0.45 // 45% annual
        selectedFomoAssetSymbol.contains("CUR_USD") -> 0.38 // 38% annual
        else -> 0.25
    }

    val capitalRials = (capitalInputTomans.toDoubleOrNull() ?: 0.0) * 10_000_000.0 // Toman input conversion
    val multiYearGrowthFactor = Math.pow(1.0 + growthRatePerYear, durationYears.toDouble())
    val finalValRials = capitalRials * multiYearGrowthFactor
    val profitEarned = finalValRials - capitalRials

    MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
        Text(
            text = if (isFa) "ماشین حساب حسرت (حسرت سودهای نکرده)" else "FOMO / Missed Opportunity Optimizer",
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = if (isFa) "اگر فلان سرمایه را چند سال قبل در بازار دیگری قرار می‌دادید، چقدر سرمایه داشتید؟"
                   else "Calculate how much your capital would have grown if you had put it in coins or crypto instead of keeping in banknotes.",
            color = SoodsanjTheme.TextMuted,
            fontSize = 12.sp,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Input Capital field (in Millions)
        OutlinedTextField(
            value = capitalInputTomans,
            onValueChange = { capitalInputTomans = it },
            label = { Text(if (isFa) "مبلغ اولیه فرضی سرمایه‌گذاری (میلیون تومان)" else "Hypothetical Capital invested (Million Tomans)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = SoodsanjTheme.AccentGold,
                unfocusedBorderColor = SoodsanjTheme.LightNavy,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Asset picker Row
        Text(text = if (isFa) "انتخاب دارایی حسرت برخیز:" else "Select Asset Category:", color = SoodsanjTheme.TextMuted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val eligibleFomo = listOf("GOLD_18K", "COIN_EMAMI", "CUR_USD_CASH", "CRY_BTC", "CRY_ETH")
            eligibleFomo.forEach { sym ->
                val rate = rateList.firstOrNull { it.symbol == sym }
                if (rate != null) {
                    FilterChip(
                        selected = selectedFomoAssetSymbol == sym,
                        onClick = { selectedFomoAssetSymbol = sym },
                        label = { Text(if (isFa) rate.nameFa else rate.nameEn, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SoodsanjTheme.AccentGold,
                            selectedLabelColor = SoodsanjTheme.DeepObsidian,
                            containerColor = SoodsanjTheme.LightNavy,
                            labelColor = Color.White
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Duration selector
        Text(text = if (isFa) "دوره زمانی فرضی بازگشت:" else "Time Horizon:", color = SoodsanjTheme.TextMuted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(1, 2, 3).forEach { yr ->
                ElevatedButton(
                    onClick = { durationYears = yr },
                    colors = ButtonDefaults.elevatedButtonColors(
                        containerColor = if (durationYears == yr) SoodsanjTheme.AccentGold else SoodsanjTheme.LightNavy
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "$yr ${if (isFa) "ساله" else "yr"}",
                        color = if (durationYears == yr) SoodsanjTheme.DeepObsidian else Color.White,
                        fontSize = 11.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        HorizontalDivider(color = SoodsanjTheme.LightNavy, thickness = 1.dp)
        Spacer(modifier = Modifier.height(16.dp))

        // Calculation Output Display
        Text(text = if (isFa) "دارایی رشد کرده فرضی شما:" else "Final Projected Capital:", color = SoodsanjTheme.TextMuted, fontSize = 11.sp)
        Text(
            text = SoodsanjFormatter.formatCurrency(finalValRials, true, isFa),
            color = Color.White,
            fontWeight = FontWeight.Black,
            fontSize = 22.sp
        )
        Text(
            text = "${if (isFa) "حجم سود سوخته نقدی:" else "Unrealized Blocked Profit:"} ${SoodsanjFormatter.formatCurrency(profitEarned, true, isFa)}",
            color = SoodsanjTheme.NegativeRed,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

// 3. "IF I SOLD YESTERDAY" CALCULATOR
@Composable
fun SoldYesterdayCalculator(rateList: List<PriceRate>, isFa: Boolean) {
    var selectedPanicAssetSymbol by remember { mutableStateOf("CRY_BTC") }
    var unitsAmount by remember { mutableStateOf("1") }

    val rate = rateList.firstOrNull { it.symbol == selectedPanicAssetSymbol }
    val currentRate = rate?.priceInRials ?: 0.0
    val dayChangePercent = rate?.last24hChangePercent ?: 0.0

    // Yesterday's price reconstruction formula
    val yesterdayRate = currentRate / (1.0 + (dayChangePercent / 100.0))
    val units = unitsAmount.toDoubleOrNull() ?: 0.0
    val valuationToday = units * currentRate
    val valuationYesterday = units * yesterdayRate
    val diff = valuationToday - valuationYesterday

    MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
        Text(
            text = if (isFa) "اگر دیروز می‌فروختم کجای بازی بودم؟" else "Panic Sale Comparison Engine",
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = if (isFa) "آیا ترس و هراس سودآور بود؟ با اتصال نرخ نوسان ۲۴ ساعته بازار، سودسنج مشخص می‌کند که خودداری امروز شما باعث حفظ ثروت بوده یا فروختن بهتر بود."
                   else "Compare what would have happened if you panic-sold 24 hours ago. SoodSanj maps recent market performance to your actual holding size.",
            color = SoodsanjTheme.TextMuted,
            fontSize = 12.sp,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Asset picker
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val eligiblePanic = listOf("GOLD_18K", "COIN_EMAMI", "CUR_USD_CASH", "CRY_BTC")
            eligiblePanic.forEach { sym ->
                val rate = rateList.firstOrNull { it.symbol == sym }
                if (rate != null) {
                    FilterChip(
                        selected = selectedPanicAssetSymbol == sym,
                        onClick = { selectedPanicAssetSymbol = sym },
                        label = { Text(if (isFa) rate.nameFa else rate.nameEn, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SoodsanjTheme.AccentGold,
                            selectedLabelColor = SoodsanjTheme.DeepObsidian,
                            containerColor = SoodsanjTheme.LightNavy,
                            labelColor = Color.White
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Units Input
        OutlinedTextField(
            value = unitsAmount,
            onValueChange = { unitsAmount = it },
            label = { Text(if (isFa) "تعداد واحد تملک‌شده شما" else "Holdings quantity") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = SoodsanjTheme.AccentGold,
                unfocusedBorderColor = SoodsanjTheme.LightNavy,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))
        HorizontalDivider(color = SoodsanjTheme.LightNavy, thickness = 1.dp)
        Spacer(modifier = Modifier.height(16.dp))

        // Outcome Displays
        Text(
            text = if (isFa) "بررسی نتیجه عدم معامله مصلحتی:" else "Sovereign Trading Decision Analysis:",
            color = SoodsanjTheme.TextMuted,
            fontSize = 11.sp
        )
        
        val holdingSavedValue = diff >= 0
        val textStatus = if (holdingSavedValue) {
            if (isFa) "تصمیم عالی برای هولد!" else "Hold proved profitable!"
        } else {
            if (isFa) "دیروز فروختن ارجح بود!" else "Selling yesterday was preferred!"
        }
        val textDesc = if (holdingSavedValue) {
            if (isFa) "به دلیل رشد مثبت بازار، با عدم معامله در روز قبل شما دارایی خود را به میزان زیل ارزش‌یابی بیشتری داده‌اید:"
                   else "By holding off, you have saved your capital from premium depreciation:"
        } else {
            if (isFa) "به دلیل افت ارزش، فروش در روز گذشته مانع وقوع این تفاوت می‌شد:"
                   else "Due to depreciation, sold yesterday would have locked higher values:"
        }

        Text(
            text = textStatus,
            color = if (holdingSavedValue) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        Text(
            text = textDesc,
            color = SoodsanjTheme.TextMuted,
            fontSize = 11.sp,
            lineHeight = 16.sp,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = SoodsanjFormatter.formatCurrency(Math.abs(diff), true, isFa),
            color = if (holdingSavedValue) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed,
            fontSize = 20.sp,
            fontWeight = FontWeight.Black
        )
    }
}
