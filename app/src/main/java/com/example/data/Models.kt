package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class AssetCategory {
    GOLD, COIN, CURRENCY, CRYPTO, METAL
}

@Entity(tableName = "assets")
data class Asset(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: AssetCategory,
    val nameEn: String,
    val nameFa: String,
    val symbol: String, // e.g., "GOLD_18K", "EMAMI", "USD_CASH", "BTC", "SILVER"
    val quantity: Double,
    val purchasePriceRials: Double, // Purchasing price in Rials
    val purchasePriceUSD: Double, // Purchasing price in USD (for crypto/globals)
    val purchaseDate: Long = System.currentTimeMillis(),
    val notes: String = ""
)

@Entity(tableName = "price_rates")
data class PriceRate(
    @PrimaryKey val symbol: String,
    val category: AssetCategory,
    val nameEn: String,
    val nameFa: String,
    val priceInRials: Double,
    val priceInUSD: Double,
    val last24hChangePercent: Double,
    val lastUpdated: Long = System.currentTimeMillis()
)

@Entity(tableName = "transactions")
data class AssetTransaction(
    @PrimaryKey(autoGenerate = true) val transactionId: Int = 0,
    val assetId: Int,
    val type: String, // "BUY", "SELL"
    val quantity: Double,
    val priceRials: Double,
    val timestamp: Long = System.currentTimeMillis()
)
