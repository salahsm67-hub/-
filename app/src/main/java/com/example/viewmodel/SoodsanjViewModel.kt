package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.math.sqrt

// Screen state management
enum class AppScreen {
    SPLASH,
    ONBOARDING,
    DASHBOARD,
    ADD_ASSET,
    REPORTS,
    VIRAL_TOOLS,
    PM_VISION_ADVISOR, // Contains requested PM vision, validate startup, roadmap info
    SETTINGS
}

data class PortfolioSummary(
    val totalValueRials: Double = 0.0,
    val totalValueUSD: Double = 0.0,
    val totalCostRials: Double = 0.0,
    val absoluteProfitRials: Double = 0.0,
    val absoluteProfitPercent: Double = 0.0,
    val inflationAdjustedProfitRials: Double = 0.0,
    val inflationAdjustedReturnPercent: Double = 0.0,
    val dailyChangeRials: Double = 0.0,
    val dailyChangePercent: Double = 0.0,
    val inflationGapRials: Double = 0.0
)

data class AnalyticsData(
    val bestAsset: String = "N/A",
    val bestReturnPercent: Double = 0.0,
    val worstAsset: String = "N/A",
    val worstReturnPercent: Double = 0.0,
    val diversificationScore: Int = 0, // 0 - 100
    val riskScore: Int = 0, // 0 - 100
    val assetAllocation: Map<AssetCategory, Double> = emptyMap()
)

class SoodsanjViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val repository = AssetRepository(database.assetDao(), database.priceRateDao())

    // UI Screen navigation state
    private val _currentScreen = MutableStateFlow(AppScreen.SPLASH)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    // Language state: true = Persian (Farsi), false = English (Default is Persian since it is target market)
    private val _isPersian = MutableStateFlow(true)
    val isPersian: StateFlow<Boolean> = _isPersian.asStateFlow()

    // Premium state: "Free" vs "Premium Monthly" vs "Premium Yearly"
    private val _premiumPlan = MutableStateFlow("Free")
    val premiumPlan: StateFlow<String> = _premiumPlan.asStateFlow()

    // Selected Asset for details sheet
    private val _selectedAsset = MutableStateFlow<Asset?>(null)
    val selectedAsset: StateFlow<Asset?> = _selectedAsset.asStateFlow()

    // Active filters
    val assets: StateFlow<List<Asset>> = repository.allAssets
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val rates: StateFlow<List<PriceRate>> = repository.allRates
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Derived states
    val portfolioSummary: StateFlow<PortfolioSummary> = combine(assets, rates) { assetList, rateList ->
        calculateSummary(assetList, rateList)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), PortfolioSummary())

    val analytics: StateFlow<AnalyticsData> = combine(assets, rates) { assetList, rateList ->
        calculateAnalytics(assetList, rateList)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AnalyticsData())

    // Seed checking and API simulator state
    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        // Initialize with default price rates if empty and seed a default portfolio
        viewModelScope.launch {
            repository.allRates.first().let { currentRates ->
                if (currentRates.isEmpty()) {
                    repository.saveRates(repository.getInitialRates())
                }
            }
            // Seed sample assets if database is empty so user can see calculations right away
            repository.allAssets.first().let { currentAssets ->
                if (currentAssets.isEmpty()) {
                    seedDemoAssets()
                }
            }
        }
    }

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun selectAsset(asset: Asset?) {
        _selectedAsset.value = asset
    }

    fun toggleLanguage() {
        _isPersian.value = !_isPersian.value
    }

    fun setPremiumPlan(plan: String) {
        _premiumPlan.value = plan
    }

    fun syncMarketRates() {
        viewModelScope.launch {
            _isRefreshing.value = true
            // Simulate API calls with slightly fluctuating rates
            val current = repository.allRates.first()
            val updated = current.map { rate ->
                val fluctuation = (Math.random() - 0.48) * 0.04 // random fluctuation of -2% to +2%
                val factor = 1.0 + fluctuation
                rate.copy(
                    priceInRials = Math.round(rate.priceInRials * factor).toDouble(),
                    priceInUSD = rate.priceInUSD * factor,
                    last24hChangePercent = rate.last24hChangePercent + fluctuation * 15,
                    lastUpdated = System.currentTimeMillis()
                )
            }
            repository.saveRates(updated)
            _isRefreshing.value = false
        }
    }

    fun addAsset(
        category: AssetCategory,
        symbol: String,
        nameEn: String,
        nameFa: String,
        quantity: Double,
        purchasePriceRials: Double,
        notes: String
    ) {
        viewModelScope.launch {
            // Find current USD price for relative calculation
            val usdRate = repository.getRateBySymbol("CUR_USD_CASH")?.priceInRials ?: 600_000.0
            val purchasePriceUSD = purchasePriceRials / usdRate

            val asset = Asset(
                category = category,
                nameEn = nameEn,
                nameFa = nameFa,
                symbol = symbol,
                quantity = quantity,
                purchasePriceRials = purchasePriceRials,
                purchasePriceUSD = purchasePriceUSD,
                notes = notes
            )
            repository.insertAsset(asset)
        }
    }

    fun deleteAsset(asset: Asset) {
        viewModelScope.launch {
            repository.deleteAsset(asset)
            if (_selectedAsset.value?.id == asset.id) {
                _selectedAsset.value = null
            }
        }
    }

    fun clearAllData() {
        viewModelScope.launch {
            val currentAssets = repository.allAssets.first()
            currentAssets.forEach { repository.deleteAsset(it) }
            _selectedAsset.value = null
        }
    }

    fun seedDemoAssets() {
        viewModelScope.launch {
            // Seed a realistic demo portfolio:
            // 1. Gram of 18K Gold: 15 Grams bought at 2,800,000 Tomans/Gram = 28,000,000 Rials/Gram
            repository.insertAsset(
                Asset(
                    category = AssetCategory.GOLD,
                    nameEn = "Gold 18K (Gram)",
                    nameFa = "طلای ۱۸ عیار",
                    symbol = "GOLD_18K",
                    quantity = 15.0,
                    purchasePriceRials = 26_000_000.0,
                    purchasePriceUSD = 44.0,
                    purchaseDate = System.currentTimeMillis() - (60L * 24 * 60 * 60 * 1000) // 60 days ago
                )
            )

            // 2. Emami Full Coin: 2 Coins bought at 36,000,000 Tomans/Coin = 360,000,000 Rials/Coin
            repository.insertAsset(
                Asset(
                    category = AssetCategory.COIN,
                    nameEn = "Emami Gold Coin",
                    nameFa = "سکه امامی تمام",
                    symbol = "COIN_EMAMI",
                    quantity = 2.0,
                    purchasePriceRials = 330_000_000.0,
                    purchasePriceUSD = 550.0,
                    purchaseDate = System.currentTimeMillis() - (120L * 24 * 60 * 60 * 1000) // 120 days ago
                )
            )

            // 3. Bitcoin: 0.08 BTC bought at $55,000 USD
            repository.insertAsset(
                Asset(
                    category = AssetCategory.CRYPTO,
                    nameEn = "Bitcoin",
                    nameFa = "بیت‌کوین",
                    symbol = "CRY_BTC",
                    quantity = 0.08,
                    purchasePriceRials = 2_750_000_000.0, // 34,375,000,000 per BTC equivalent back then
                    purchasePriceUSD = 55_000.0,
                    purchaseDate = System.currentTimeMillis() - (180L * 24 * 60 * 60 * 1000) // 180 days ago
                )
            )

            // 4. US Dollar cash: $1,500 bought at 51,500 Tomans/USD = 515,000 Rials/USD
            repository.insertAsset(
                Asset(
                    category = AssetCategory.CURRENCY,
                    nameEn = "US Dollar (Cash)",
                    nameFa = "دلار نقدی بازار",
                    symbol = "CUR_USD_CASH",
                    quantity = 1500.0,
                    purchasePriceRials = 520_000.0,
                    purchasePriceUSD = 1.0,
                    purchaseDate = System.currentTimeMillis() - (90L * 24 * 60 * 60 * 1000) // 90 days ago
                )
            )
        }
    }

    // --- FINANCIAL FORMULA CALCULATIONS ---

    private fun calculateSummary(assetList: List<Asset>, rateList: List<PriceRate>): PortfolioSummary {
        if (assetList.isEmpty()) return PortfolioSummary()

        var totalValueRials = 0.0
        var totalCostRials = 0.0
        var totalDailyChangeRials = 0.0
        var usdExchangeRate = 600_000.0

        // Find current USD cash exchange rate in portfolio
        rateList.find { it.symbol == "CUR_USD_CASH" }?.let {
            usdExchangeRate = it.priceInRials
        }

        // Cumulative Inflation over portfolio lifetime (Iran's average inflation: ~45% annual, which is roughly 3.75% basic monthly)
        // Let's assume average asset holding duration of ~90 days. For calculation, we calculate inflation asset-by-asset!
        var inflationCapitalNeededRials = 0.0

        assetList.forEach { asset ->
            val rate = rateList.find { it.symbol == asset.symbol }
            val currentUnitPriceRials = rate?.priceInRials ?: asset.purchasePriceRials
            val currentVal = asset.quantity * currentUnitPriceRials
            val originalVal = asset.quantity * asset.purchasePriceRials

            totalValueRials += currentVal
            totalCostRials += originalVal

            // Daily Change contribution
            val changePercent = rate?.last24hChangePercent ?: 0.0
            val dailyChangeContribution = currentVal * (changePercent / 100.0)
            totalDailyChangeRials += dailyChangeContribution

            // Dynamic Inflation Adjusted Return calculations
            // Months held calculation
            val daysHeld = (System.currentTimeMillis() - asset.purchaseDate) / (1000L * 60 * 60 * 24)
            val monthsHeld = Math.max(1.0, daysHeld / 30.0)
            val inflationRatePerMonth = 0.0375 // 3.75% per month (~45% annual)
            val cumulativeAssetInflation = monthsHeld * inflationRatePerMonth

            val assetInflationShieldRials = originalVal * (1.0 + cumulativeAssetInflation)
            inflationCapitalNeededRials += assetInflationShieldRials
        }

        val totalValueUSD = totalValueRials / usdExchangeRate
        val absoluteProfitRials = totalValueRials - totalCostRials
        val absoluteProfitPercent = if (totalCostRials > 0) (absoluteProfitRials / totalCostRials) * 100.0 else 0.0

        // Real profit adjustment
        val inflationAdjustedProfitRials = totalValueRials - inflationCapitalNeededRials
        val inflationAdjustedReturnPercent = if (inflationCapitalNeededRials > 0) {
            (totalValueRials / inflationCapitalNeededRials - 1.0) * 100.0
        } else {
            0.0
        }

        val dailyChangePercent = if (totalValueRials > 0) (totalDailyChangeRials / totalValueRials) * 100.0 else 0.0
        val inflationGapRials = totalValueRials - inflationCapitalNeededRials

        return PortfolioSummary(
            totalValueRials = totalValueRials,
            totalValueUSD = totalValueUSD,
            totalCostRials = totalCostRials,
            absoluteProfitRials = absoluteProfitRials,
            absoluteProfitPercent = absoluteProfitPercent,
            inflationAdjustedProfitRials = inflationAdjustedProfitRials,
            inflationAdjustedReturnPercent = inflationAdjustedReturnPercent,
            dailyChangeRials = totalDailyChangeRials,
            dailyChangePercent = dailyChangePercent,
            inflationGapRials = inflationGapRials
        )
    }

    private fun calculateAnalytics(assetList: List<Asset>, rateList: List<PriceRate>): AnalyticsData {
        if (assetList.isEmpty()) return AnalyticsData()

        var bestAssetName = "N/A"
        var bestPercent = -Double.MAX_VALUE
        var worstAssetName = "N/A"
        var worstPercent = Double.MAX_VALUE

        val categoryGroups = mutableMapOf<AssetCategory, Double>()
        var totalPortfolioValue = 0.0

        assetList.forEach { asset ->
            val rate = rateList.find { it.symbol == asset.symbol }
            val currentPrice = rate?.priceInRials ?: asset.purchasePriceRials
            val currentVal = asset.quantity * currentPrice
            val costVal = asset.quantity * asset.purchasePriceRials

            val profitPercent = if (costVal > 0) ((currentVal - costVal) / costVal) * 100.0 else 0.0
            
            val nameToShow = if (_isPersian.value) asset.nameFa else asset.nameEn

            if (profitPercent > bestPercent) {
                bestPercent = profitPercent
                bestAssetName = nameToShow
            }
            if (profitPercent < worstPercent) {
                worstPercent = profitPercent
                worstAssetName = nameToShow
            }

            // Allocation accumulation
            categoryGroups[asset.category] = (categoryGroups[asset.category] ?: 0.0) + currentVal
            totalPortfolioValue += currentVal
        }

        // Normalized allocation mapping
        val allocationMap = mutableMapOf<AssetCategory, Double>()
        categoryGroups.forEach { (cat, value) ->
            allocationMap[cat] = if (totalPortfolioValue > 0) value / totalPortfolioValue else 0.0
        }

        // DIVERSIFICATION SCORE (Formula based on Entropy of categories)
        // High score (close to 100) if value is distributed evenly across multiple categories.
        // Low score if 100% concentrated in gold/crypto only.
        var entropy = 0.0
        allocationMap.values.forEach { p ->
            if (p > 0) {
                entropy -= p * Math.log(p)
            }
        }
        val maxEntropy = Math.log(AssetCategory.values().size.toDouble())
        val diversificationScore = if (maxEntropy > 0) {
            Math.min(100, Math.round((entropy / maxEntropy) * 100).toInt())
        } else {
            0
        }

        // RISK SCORE (Formula based on category risk weight)
        // Weights: Crypto (95), Metals (50), USD (40), Coin (35), Gold (25)
        var weightedRiskSum = 0.0
        allocationMap.forEach { (cat, weight) ->
            val baseRisk = when (cat) {
                AssetCategory.CRYPTO -> 95.0
                AssetCategory.METAL -> 50.0
                AssetCategory.CURRENCY -> 40.0
                AssetCategory.COIN -> 35.0
                AssetCategory.GOLD -> 25.0
            }
            weightedRiskSum += baseRisk * weight
        }
        val riskScore = Math.min(100, Math.round(weightedRiskSum).toInt())

        return AnalyticsData(
            bestAsset = bestAssetName,
            bestReturnPercent = bestPercent,
            worstAsset = worstAssetName,
            worstReturnPercent = worstPercent,
            diversificationScore = diversificationScore,
            riskScore = riskScore,
            assetAllocation = allocationMap
        )
    }
}
