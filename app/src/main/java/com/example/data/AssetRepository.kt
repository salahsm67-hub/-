package com.example.data

import kotlinx.coroutines.flow.Flow

class AssetRepository(
    private val assetDao: AssetDao,
    private val priceRateDao: PriceRateDao
) {
    val allAssets: Flow<List<Asset>> = assetDao.getAllAssets()
    val allRates: Flow<List<PriceRate>> = priceRateDao.getAllRates()

    suspend fun insertAsset(asset: Asset) {
        assetDao.insertAsset(asset)
    }

    suspend fun updateAsset(asset: Asset) {
        assetDao.updateAsset(asset)
    }

    suspend fun deleteAsset(asset: Asset) {
        assetDao.deleteAsset(asset)
    }

    suspend fun saveRates(rates: List<PriceRate>) {
        priceRateDao.insertRates(rates)
    }

    suspend fun getRateBySymbol(symbol: String): PriceRate? {
        return priceRateDao.getRateBySymbol(symbol)
    }

    fun getInitialRates(): List<PriceRate> {
        return listOf(
            // Gold (Official 18K is priced per Gram, Mesghal is 4.3318 grams)
            PriceRate("GOLD_18K", AssetCategory.GOLD, "Gold 18K (Gram)", "طلا ۱۸ عیار (گرم)", 35_000_000.0, 58.0, 1.25),
            PriceRate("GOLD_MESGHAL", AssetCategory.GOLD, "Gold Mesghal", "مثقال طلا", 151_500_000.0, 252.0, -0.45),
            
            // Coins
            PriceRate("COIN_EMAMI", AssetCategory.COIN, "Emami Full Coin", "سکه امامی تمام", 412_000_000.0, 686.0, 2.10),
            PriceRate("COIN_HALF", AssetCategory.COIN, "Half Coin", "نیم سکه", 231_000_000.0, 385.0, 0.85),
            PriceRate("COIN_QUARTER", AssetCategory.COIN, "Quarter Coin", "ربع سکه", 152_000_000.0, 253.0, -1.15),
            
            // Currencies
            PriceRate("CUR_USD_CASH", AssetCategory.CURRENCY, "US Dollar (Cash)", "دلار نقدی بازار", 600_000.0, 1.0, 0.15),
            PriceRate("CUR_USD_TRANSFER", AssetCategory.CURRENCY, "US Dollar (Remittance)", "دلار حواله دولتی", 450_000.0, 0.75, 0.0),
            
            // Cryptocurrencies
            PriceRate("CRY_BTC", AssetCategory.CRYPTO, "Bitcoin", "بیت‌کوین", 42_000_000_000.0, 70_000.0, 4.35),
            PriceRate("CRY_ETH", AssetCategory.CRYPTO, "Ethereum", "اتریوم", 2_100_000_000.0, 3_500.0, 3.12),
            PriceRate("CRY_USDT", AssetCategory.CRYPTO, "Tether (USDT)", "تتر", 605_000.0, 1.01, 0.08),
            PriceRate("CRY_SOL", AssetCategory.CRYPTO, "Solana", "سولانا", 96_000_000.0, 160.0, 8.75),
            PriceRate("CRY_TON", AssetCategory.CRYPTO, "Toncoin", "تون کوین", 4_350_000.0, 7.25, -1.82),
            
            // Metals
            PriceRate("MET_SILVER", AssetCategory.METAL, "Silver (Gram)", "نقره (گرم)", 61_000.0, 1.02, 0.75),
            PriceRate("MET_COPPER", AssetCategory.METAL, "Copper (Kg)", "مس (کیلوگرم)", 540_000.0, 9.0, -0.22)
        )
    }
}
