package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Asset
import com.example.data.AssetCategory
import com.example.data.PriceRate
import com.example.ui.components.*
import com.example.viewmodel.AppScreen
import com.example.viewmodel.SoodsanjViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(viewModel: SoodsanjViewModel) {
    val isFa by viewModel.isPersian.collectAsState()
    val summary by viewModel.portfolioSummary.collectAsState()
    val analytics by viewModel.analytics.collectAsState()
    val assetList by viewModel.assets.collectAsState()
    val rateList by viewModel.rates.collectAsState()
    val isSyncing by viewModel.isRefreshing.collectAsState()

    var showAddForm by remember { mutableStateOf(false) }
    var showAssetDetails by remember { mutableStateOf<Asset?>(null) }
    
    // Choose Toman as primary currency by default, but toggleable in settings or directly
    var useToman by remember { mutableStateOf(true) }

    RtlLayoutWrapper(isPersian = isFa) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = if (isFa) "سودسنج" else "SOODSANJ",
                            color = Color.White,
                            fontWeight = FontWeight.Black,
                            fontSize = 20.sp
                        )
                    },
                    navigationIcon = {
                        // Language Toggle
                        IconButton(onClick = { viewModel.toggleLanguage() }) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = "Language",
                                tint = SoodsanjTheme.AccentGold
                            )
                        }
                    },
                    actions = {
                        // Sync Button
                        IconButton(onClick = { viewModel.syncMarketRates() }) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Sync",
                                tint = if (isSyncing) SoodsanjTheme.AccentGold else Color.White,
                                modifier = Modifier.rotate(if (isSyncing) 360f else 0f)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = SoodsanjTheme.DeepObsidian
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { showAddForm = true },
                    containerColor = SoodsanjTheme.AccentGold,
                    contentColor = SoodsanjTheme.DeepObsidian,
                    shape = CircleShape,
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add Asset", modifier = Modifier.size(28.dp))
                }
            },
            bottomBar = {
                // Bottom layout bar for main navigation
                NavigationBar(
                    containerColor = SoodsanjTheme.CardNavy,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        selected = true,
                        onClick = { },
                        icon = { Icon(Icons.Default.Dashboard, contentDescription = null) },
                        label = { Text(if (isFa) "داشبورد" else "Dashboard") },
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
                        onClick = { viewModel.navigateTo(AppScreen.VIRAL_TOOLS) },
                        icon = { Icon(Icons.Default.Calculate, contentDescription = null) },
                        label = { Text(if (isFa) "ویروسی" else "Viral") },
                        colors = NavigationBarItemDefaults.colors(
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
                // Header Valuation Card in high-contrast AccentGold periwinkle theme
                MainCard(backgroundColor = SoodsanjTheme.AccentGold) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isFa) "کل ارزش دارایی‌ها" else "Total Portfolio Value",
                            color = Color(0xFF003354).copy(alpha = 0.7f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        // Toman vs Rial selector in Geometric high-contrast style
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFF003354).copy(alpha = 0.1F))
                                .clickable { useToman = !useToman }
                                .padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (useToman) (if (isFa) "تومان" else "Toman") else (if (isFa) "ریال" else "Rial"),
                                color = Color(0xFF003354),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Primary Valuation Number
                    Text(
                        text = SoodsanjFormatter.formatCurrency(summary.totalValueRials, useToman, isFa),
                        color = Color(0xFF003354),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Black
                    )

                    // Secondary USD Number
                    Text(
                        text = SoodsanjFormatter.formatUSD(summary.totalValueUSD, isFa),
                        color = Color(0xFF003354).copy(alpha = 0.82f),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = Color(0xFF003354).copy(alpha = 0.15f), thickness = 1.dp)
                    Spacer(modifier = Modifier.height(16.dp))

                    // Absolute vs Adjusted breakdown
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Absolute Profit Block
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isFa) "سود اسمی (ظاهری)" else "Nominal Absolute Return",
                                color = Color(0xFF003354).copy(alpha = 0.7f),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            ProfitPill(
                                value = summary.absoluteProfitRials,
                                percent = summary.absoluteProfitPercent,
                                useToman = useToman,
                                inFarsi = isFa,
                                onDarkAccentCard = true
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        // Real Profit block (Inflation Adjusted IRR!)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isFa) "سود واقعی (منهای تورم)" else "Real Inflation-Adjusted",
                                color = Color(0xFF003354).copy(alpha = 0.7f),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            ProfitPill(
                                value = summary.inflationAdjustedProfitRials,
                                percent = summary.inflationAdjustedReturnPercent,
                                useToman = useToman,
                                inFarsi = isFa,
                                isInflationAdjusted = true,
                                onDarkAccentCard = true
                            )
                        }
                    }
                }

                // Chart Card
                MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isFa) "عملکرد رشد کل دارایی‌ها" else "Overall Valuation Progress",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(SoodsanjTheme.PositiveGreen)
                            )
                            Text(
                                text = if (isFa) "۴ماهه" else "4M",
                                color = SoodsanjTheme.TextMuted,
                                fontSize = 11.sp
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    // Simple progress points reflecting overall performance
                    PerformanceChart(
                        points = listOf(1.1f, 1.3f, 1.8f, 2.5f, 2.4f, summary.totalValueRials.toFloat() / 1_000_000.0f),
                        labels = if (isFa) listOf("بهمن", "اسفند", "فروردین", "اردیبهشت", "خرداد", "اکنون")
                                 else listOf("Feb", "Mar", "Apr", "May", "Jun", "Now"),
                        accentColor = SoodsanjTheme.AccentGold,
                    )
                }

                // Allocation Ring Card
                if (analytics.assetAllocation.isNotEmpty()) {
                    MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                        Text(
                            text = if (isFa) "توزیع و تنوع دارایی‌ها" else "Asset Category Allocation",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        AllocationRing(allocation = analytics.assetAllocation, inFarsi = isFa)
                    }
                }

                // Individual Asset listing Card
                MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                    Text(
                        text = if (isFa) "دارایی‌های ثبت‌شده شما" else "Individual Portfolios",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    if (assetList.isEmpty()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 30.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Inventory2,
                                contentDescription = null,
                                tint = SoodsanjTheme.TextMuted,
                                modifier = Modifier.size(42.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = if (isFa) "هیچ دارایی هنوز اضافه نشده است!" else "Your asset book is empty!",
                                color = SoodsanjTheme.TextMuted,
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { viewModel.seedDemoAssets() },
                                colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.LightNavy)
                            ) {
                                Text(if (isFa) "تولید دیتای آزمایشی" else "Seed Demo Data", color = Color.White, fontSize = 11.sp)
                            }
                        }
                    } else {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            assetList.forEach { asset ->
                                val rate = rateList.find { it.symbol == asset.symbol }
                                val currentRate = rate?.priceInRials ?: asset.purchasePriceRials
                                val currentVal = asset.quantity * currentRate
                                val absProfit = currentVal - (asset.quantity * asset.purchasePriceRials)
                                val profitPercent = if (asset.purchasePriceRials > 0) {
                                    (absProfit / (asset.quantity * asset.purchasePriceRials)) * 100.0
                                } else 0.0

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(SoodsanjTheme.LightNavy)
                                        .clickable { showAssetDetails = asset }
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    // Left/Right based on RTL, but standard row
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        // Category color indicator
                                        Box(
                                            modifier = Modifier
                                                .size(8.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    when (asset.category) {
                                                        AssetCategory.GOLD -> SoodsanjTheme.AccentGold
                                                        AssetCategory.COIN -> SoodsanjTheme.SkyBlue
                                                        AssetCategory.CURRENCY -> SoodsanjTheme.PositiveGreen
                                                        AssetCategory.CRYPTO -> SoodsanjTheme.PremiumPurple
                                                        AssetCategory.METAL -> SoodsanjTheme.TextMuted
                                                    }
                                                )
                                        )

                                        Column {
                                            Text(
                                                text = if (isFa) asset.nameFa else asset.nameEn,
                                                color = Color.White,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "${SoodsanjFormatter.toFarsiDigits(asset.quantity.toString())} ${if (isFa) "واحد" else "units"}",
                                                color = SoodsanjTheme.TextMuted,
                                                fontSize = 11.sp
                                            )
                                        }
                                    }

                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(
                                            text = SoodsanjFormatter.formatCurrency(currentVal, useToman, isFa),
                                            color = Color.White,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = SoodsanjFormatter.formatPercent(profitPercent, isFa),
                                            color = if (absProfit >= 0) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // --- DIALOG: FORMS FOR ADDING ASSET ---
    if (showAddForm) {
        AddAssetFormDialog(
            viewModel = viewModel,
            isFa = isFa,
            rateList = rateList,
            onDismiss = { showAddForm = false }
        )
    }

    // --- DIALOG: INDIVIDUAL ASSET DETAILS ---
    if (showAssetDetails != null) {
        AssetDetailDialog(
            asset = showAssetDetails!!,
            rateList = rateList,
            useToman = useToman,
            isFa = isFa,
            onDismiss = { showAssetDetails = null },
            onDelete = {
                viewModel.deleteAsset(it)
                showAssetDetails = null
            }
        )
    }
}

@Composable
fun AddAssetFormDialog(
    viewModel: SoodsanjViewModel,
    isFa: Boolean,
    rateList: List<PriceRate>,
    onDismiss: () -> Unit
) {
    var selectedCat by remember { mutableStateOf(AssetCategory.GOLD) }
    var selectedRateSymbol by remember { mutableStateOf("") }
    
    var quantityInput by remember { mutableStateOf("") }
    var purchasePriceInput by remember { mutableStateOf("") }
    var notesInput by remember { mutableStateOf("") }

    // Validation error states
    var quantityError by remember { mutableStateOf<String?>(null) }
    var priceError by remember { mutableStateOf<String?>(null) }
    var assetError by remember { mutableStateOf<String?>(null) }

    // Filter rates based on category
    val filteredRates = rateList.filter { it.category == selectedCat }
    
    // Auto-select first symbol on category switch
    LaunchedEffect(selectedCat) {
        val initial = rateList.find { it.category == selectedCat }
        selectedRateSymbol = initial?.symbol ?: ""
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (isFa) "ثبت دارایی جدید" else "Add New Asset",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.White
            )
        },
        containerColor = SoodsanjTheme.CardNavy,
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Category Selector (Row with segment buttons)
                Text(
                    text = if (isFa) "دسته‌بندی دارایی:" else "Asset Category:",
                    color = SoodsanjTheme.TextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AssetCategory.values().forEach { cat ->
                        FilterChip(
                            selected = selectedCat == cat,
                            onClick = { selectedCat = cat },
                            label = {
                                Text(
                                    text = when (cat) {
                                        AssetCategory.GOLD -> if (isFa) "طلا" else "Gold"
                                        AssetCategory.COIN -> if (isFa) "سکه" else "Coin"
                                        AssetCategory.CURRENCY -> if (isFa) "ارز" else "Currency"
                                        AssetCategory.CRYPTO -> if (isFa) "رمزارز" else "Crypto"
                                        AssetCategory.METAL -> if (isFa) "فلزات" else "Metal"
                                    },
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = SoodsanjTheme.AccentGold,
                                selectedLabelColor = SoodsanjTheme.DeepObsidian,
                                containerColor = SoodsanjTheme.LightNavy,
                                labelColor = Color.White
                            )
                        )
                    }
                }

                // Sub-Asset picker
                Text(
                    text = if (isFa) "نوع دقیق دارایی:" else "Specific Asset:",
                    color = SoodsanjTheme.TextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    filteredRates.forEach { rate ->
                        val label = if (isFa) rate.nameFa else rate.nameEn
                        ElevatedFilterChip(
                            selected = selectedRateSymbol == rate.symbol,
                            onClick = { selectedRateSymbol = rate.symbol },
                            label = { Text(label, fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = SoodsanjTheme.LightNavy,
                                selectedLabelColor = SoodsanjTheme.AccentGold,
                                containerColor = Color(0xFF0F1420),
                                labelColor = SoodsanjTheme.TextMuted
                            )
                        )
                    }
                }

                // Quantity input
                val unitLabel = when (selectedCat) {
                    AssetCategory.GOLD -> if (isFa) "گرم / مثقال" else "grams / mesghal"
                    AssetCategory.COIN -> if (isFa) "عدد" else "coins"
                    AssetCategory.CURRENCY -> if (isFa) "دلار" else "USD"
                    AssetCategory.CRYPTO -> if (isFa) "واحد" else "tokens"
                    AssetCategory.METAL -> if (isFa) "گرم / کیلو" else "grams / kg"
                }

                OutlinedTextField(
                    value = quantityInput,
                    onValueChange = {
                        quantityInput = it
                        quantityError = null
                    },
                    label = { Text("${if (isFa) "مقدار / تعداد" else "Quantity / Units"} ($unitLabel)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = quantityError != null,
                    supportingText = { quantityError?.let { Text(it, color = SoodsanjTheme.NegativeRed) } },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SoodsanjTheme.AccentGold,
                        unfocusedBorderColor = SoodsanjTheme.LightNavy,
                        focusedLabelColor = SoodsanjTheme.AccentGold,
                        unfocusedLabelColor = SoodsanjTheme.TextMuted,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                // Purchase Price Input
                // Note: Iranians input price in Tomans or Rials. Let's make it Rial officially!
                OutlinedTextField(
                    value = purchasePriceInput,
                    onValueChange = {
                        purchasePriceInput = it
                        priceError = null
                    },
                    label = { Text(if (isFa) "قیمت کل خرید به ریال (یا هر واحد)" else "Total Purchase Price (in Rials)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = priceError != null,
                    supportingText = { priceError?.let { Text(it, color = SoodsanjTheme.NegativeRed) } },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SoodsanjTheme.AccentGold,
                        unfocusedBorderColor = SoodsanjTheme.LightNavy,
                        focusedLabelColor = SoodsanjTheme.AccentGold,
                        unfocusedLabelColor = SoodsanjTheme.TextMuted,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                // Notes optional
                OutlinedTextField(
                    value = notesInput,
                    onValueChange = { notesInput = it },
                    label = { Text(if (isFa) "یادداشت خریدار (اختیاری)" else "Purchase Notes (Optional)") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SoodsanjTheme.AccentGold,
                        unfocusedBorderColor = SoodsanjTheme.LightNavy,
                        focusedLabelColor = SoodsanjTheme.AccentGold,
                        unfocusedLabelColor = SoodsanjTheme.TextMuted,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val qty = quantityInput.toDoubleOrNull()
                    val pPrice = purchasePriceInput.toDoubleOrNull()
                    val rateInfo = rateList.firstOrNull { it.symbol == selectedRateSymbol }

                    if (qty == null || qty <= 0) {
                        quantityError = if (isFa) "یک مقدار معتبر بیشتر از صفر وارد کنید" else "Enter a valid positive number"
                        return@Button
                    }
                    if (pPrice == null || pPrice < 0) {
                        priceError = if (isFa) "یک قیمت معتبر بزرگتر یا مساوی صفر وارد کنید" else "Enter a valid positive price"
                        return@Button
                    }
                    if (rateInfo == null) {
                        assetError = if (isFa) "یافت نشد" else "Asset type invalid"
                        return@Button
                    }

                    // Save asset
                    viewModel.addAsset(
                        category = selectedCat,
                        symbol = selectedRateSymbol,
                        nameEn = rateInfo.nameEn,
                        nameFa = rateInfo.nameFa,
                        quantity = qty,
                        purchasePriceRials = pPrice, // stored as official Rials
                        notes = notesInput
                    )
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.AccentGold)
            ) {
                Text(
                    text = if (isFa) "افزودن به پورتفو" else "Add Asset",
                    color = SoodsanjTheme.DeepObsidian,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = if (isFa) "انصراف" else "Cancel", color = SoodsanjTheme.TextMuted)
            }
        }
    )
}

@Composable
fun AssetDetailDialog(
    asset: Asset,
    rateList: List<PriceRate>,
    useToman: Boolean,
    isFa: Boolean,
    onDismiss: () -> Unit,
    onDelete: (Asset) -> Unit
) {
    val currentRate = rateList.firstOrNull { it.symbol == asset.symbol }?.priceInRials ?: asset.purchasePriceRials
    val currentVal = asset.quantity * currentRate
    val purchaseCost = asset.quantity * asset.purchasePriceRials
    val absProfit = currentVal - purchaseCost
    val profitPercent = if (purchaseCost > 0) (absProfit / purchaseCost) * 100.0 else 0.0

    // Months held
    val daysHeld = (System.currentTimeMillis() - asset.purchaseDate) / (1000L * 60 * 60 * 24)
    val monthsHeld = Math.max(1.0, daysHeld / 30.0)
    val cumulativeInflation = monthsHeld * 0.0375 // 3.75% per month IR inflation
    val inflationValueRequired = purchaseCost * (1.0 + cumulativeInflation)
    val infAdjustedReturn = currentVal - inflationValueRequired
    val infAdjustedPercent = if (inflationValueRequired > 0) (currentVal / inflationValueRequired - 1.0) * 100.0 else 0.0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (isFa) asset.nameFa else asset.nameEn,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        },
        containerColor = SoodsanjTheme.CardNavy,
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Quantity details
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = if (isFa) "مقدار کل:" else "Total Quantity:", color = SoodsanjTheme.TextMuted, fontSize = 13.sp)
                    Text(
                        text = "${SoodsanjFormatter.toFarsiDigits(asset.quantity.toString())} unit",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }

                // Initial buy quote
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = if (isFa) "هزینه خرید اولیه:" else "Original Cost:", color = SoodsanjTheme.TextMuted, fontSize = 13.sp)
                    Text(
                        text = SoodsanjFormatter.formatCurrency(purchaseCost, useToman, isFa),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }

                // Real updated price
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = if (isFa) "ارزش کل فعلی:" else "Current Value:", color = SoodsanjTheme.TextMuted, fontSize = 13.sp)
                    Text(
                        text = SoodsanjFormatter.formatCurrency(currentVal, useToman, isFa),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))
                HorizontalDivider(color = SoodsanjTheme.LightNavy, thickness = 1.dp)
                Spacer(modifier = Modifier.height(4.dp))

                // profit/loss abs
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = if (isFa) "سود ظاهری کل:" else "Nominal Absolute Return:", color = SoodsanjTheme.TextMuted, fontSize = 13.sp)
                    Text(
                        text = "${SoodsanjFormatter.formatPercent(profitPercent, isFa)} (${SoodsanjFormatter.formatCurrency(absProfit, useToman, isFa)})",
                        color = if (absProfit >= 0) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }

                // inflation return rate
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = if (isFa) "سود حقیقی منهای تورم:" else "Inflation-Adjusted Profit:", color = SoodsanjTheme.TextMuted, fontSize = 13.sp)
                    Text(
                        text = "${SoodsanjFormatter.formatPercent(infAdjustedPercent, isFa)} (${SoodsanjFormatter.formatCurrency(infAdjustedReturn, useToman, isFa)})",
                        color = if (infAdjustedReturn >= 0) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }

                if (asset.notes.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = if (isFa) "یادداشت شما:" else "Your Notes:", color = SoodsanjTheme.TextMuted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(
                        text = asset.notes,
                        color = Color.White,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(SoodsanjTheme.LightNavy)
                            .padding(8.dp)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.LightNavy)
            ) {
                Text(text = if (isFa) "بستن" else "Close", color = Color.White)
            }
        },
        dismissButton = {
            Button(
                onClick = { onDelete(asset) },
                colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.NegativeRed)
            ) {
                Text(text = if (isFa) "حذف دارایی" else "Delete Asset", color = Color.White)
            }
        }
    )
}
