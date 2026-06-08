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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.*
import com.example.viewmodel.AppScreen
import com.example.viewmodel.SoodsanjViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: SoodsanjViewModel) {
    val isFa by viewModel.isPersian.collectAsState()
    val currentPremiumState by viewModel.premiumPlan.collectAsState()

    var showPremiumConfirmation by remember { mutableStateOf<String?>(null) }
    var showBackupMessage by remember { mutableStateOf(false) }
    var showRestoreMessage by remember { mutableStateOf(false) }

    RtlLayoutWrapper(isPersian = isFa) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = if (isFa) "تنظیمات اختصاصی سودسنج" else "SoodSanj Custom Settings",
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
                        selected = true,
                        onClick = { },
                        icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                        label = { Text(if (isFa) "تنظیمات" else "Settings") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = SoodsanjTheme.AccentGold,
                            selectedTextColor = SoodsanjTheme.AccentGold,
                            indicatorColor = SoodsanjTheme.LightNavy,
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
                // Section 1: Globalization Card
                MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                    Text(
                        text = if (isFa) "گزینه‌های دو زبانه و پیکربندی" else "App Interface & Locales",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = if (isFa) "زبان برنامه (فارسی / انگلیسی)" else "App Language (Persian/English)", color = Color.White, fontSize = 13.sp)
                        Switch(
                            checked = isFa,
                            onCheckedChange = { viewModel.toggleLanguage() },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = SoodsanjTheme.AccentGold,
                                checkedTrackColor = SoodsanjTheme.LightNavy
                            )
                        )
                    }
                }

                // Section 2: Mock Local Backup & Export
                MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                    Text(
                        text = if (isFa) "پشتیبان‌گیری محلی و بازیابی" else "Local JSON Backup & Restore",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isFa) "در راستای احترام به حریم خصوصی، هیچ بک‌آپی به سرور صادر نخواهد شد. تمامی فایل‌ها محلی رمزگذاری می‌شوند."
                               else "To protect individual privacy, no portfolios can be synched to public clouds. You can export secure encrypted YAML/JSON locally.",
                        color = SoodsanjTheme.TextMuted,
                        fontSize = 11.sp,
                        lineHeight = 16.sp
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Backup Action
                        ElevatedButton(
                            onClick = {
                                showBackupMessage = true
                                showRestoreMessage = false
                            },
                            colors = ButtonDefaults.elevatedButtonColors(containerColor = SoodsanjTheme.LightNavy),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.Upload, contentDescription = null, tint = SoodsanjTheme.AccentGold, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (isFa) "خروجی بک‌آپ" else "Export File", color = Color.White, fontSize = 11.sp)
                        }

                        // Restore action
                        ElevatedButton(
                            onClick = {
                                showRestoreMessage = true
                                showBackupMessage = false
                            },
                            colors = ButtonDefaults.elevatedButtonColors(containerColor = SoodsanjTheme.LightNavy),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.Download, contentDescription = null, tint = SoodsanjTheme.PositiveGreen, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (isFa) "فایل بک‌آپ نویسی" else "Import File", color = Color.White, fontSize = 11.sp)
                        }
                    }

                    // Success Feedback Panels
                    if (showBackupMessage) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = if (isFa) "✓ فایل پشتیبان سودسنج با فرمت JSON در پوشه دانلودها متراکم شد."
                                   else "✓ Encrypted JSON backups formatted to Download/Soodsanj-Backup.json successfully.",
                            color = SoodsanjTheme.PositiveGreen,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (showRestoreMessage) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = if (isFa) "✓ بازیابی کامل سبد انجام شد. ۴ دارایی دمو بارگیری شد."
                                   else "✓ Decryption verified. Successfully parsed 4 demo categories into storage schemas.",
                            color = SoodsanjTheme.PositiveGreen,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Section 3: Data simulation tools
                MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                    Text(
                        text = if (isFa) "شبیه‌ساز و مودیفایر داده" else "Demonstration Sandbox & States",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { viewModel.seedDemoAssets() },
                            colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.LightNavy),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(if (isFa) "احضار پورتفو دمو" else "Load Demo", fontSize = 11.sp)
                        }

                        Button(
                            onClick = { viewModel.clearAllData() },
                            colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.NegativeRed),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(if (isFa) "پاکسازی دیتابیس" else "Purge DB", fontSize = 11.sp)
                        }
                    }
                }

                // Section 4: Monetization upgrade
                MainCard(backgroundColor = SoodsanjTheme.CardNavy) {
                    Text(
                        text = if (isFa) "طرح‌های اشتراکی سودسنج" else "Monetization Tiers & Premium Plans",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${if (isFa) "وضعیت فعلی اشتراک شما:" else "Your Active Plan Status:"} $currentPremiumState",
                        color = SoodsanjTheme.AccentGold,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Comparison Grid
                    Text(text = if (isFa) "مقایسه طرح‌های مالی:" else "Comparison Grid Matrix:", color = SoodsanjTheme.TextMuted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        ComparisonRow(label = if (isFa) "ثبت بی‌نهایت دارایی" else "Infinite Portolfis", free = false, premium = true, isFa = isFa)
                        ComparisonRow(label = if (isFa) "ابزارهای شبیه‌ساز What-If" else "What-If Simulator", free = false, premium = true, isFa = isFa)
                        ComparisonRow(label = if (isFa) "محاسبه‌ منهای مهار تورم واقعی" else "Inflation return indexers", free = true, premium = true, isFa = isFa)
                        ComparisonRow(label = if (isFa) "خروجی بک‌آپ JSON محلی" else "JSON local offline backing", free = true, premium = true, isFa = isFa)
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Upsell actions
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                viewModel.setPremiumPlan("Premium Monthly")
                                showPremiumConfirmation = "Monthly"
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.AccentGold),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = if (isFa) "ماهیانه (۳۰ ت)" else "Monthly (~$1.0)",
                                color = SoodsanjTheme.DeepObsidian,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }

                        Button(
                            onClick = {
                                viewModel.setPremiumPlan("Premium Yearly")
                                showPremiumConfirmation = "Yearly"
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.PremiumPurple),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = if (isFa) "سالیانه (۲۴۰ ت)" else "Yearly (~$8.0)",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }
    }

    // Modal Upgrade acknowledgement
    if (showPremiumConfirmation != null) {
        val durationLabel = if (showPremiumConfirmation == "Yearly") {
            if (isFa) "سالیانه" else "Yearly"
        } else {
            if (isFa) "ماهیانه" else "Monthly"
        }

        AlertDialog(
            onDismissRequest = { showPremiumConfirmation = null },
            title = {
                Text(
                    text = if (isFa) "عضویت طلایی سودسنج مبارک!" else "Premium Activated successfully!",
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            },
            containerColor = SoodsanjTheme.CardNavy,
            text = {
                Text(
                    text = if (isFa) "هم‌اکنون تمامی ابزارهای سناریوسازی، پیش‌بینی نوسانات تتر بر پورتفو و ثبت نامحدود ارز و فلزات گرانبها برای اشتراک $durationLabel شما فعال شد."
                           else "You can now record unlimited portfolios, run predictive scenario sliders, and check premium reports on your active $durationLabel subscription.",
                    color = Color.White,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = { showPremiumConfirmation = null },
                    colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.AccentGold)
                ) {
                    Text(text = if (isFa) "تایید و بازگشت" else "Acknowledge", color = SoodsanjTheme.DeepObsidian, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
fun ComparisonRow(label: String, free: Boolean, premium: Boolean, isFa: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(SoodsanjTheme.LightNavy)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = Color.White, fontSize = 12.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            // Free status icon
            Text(
                text = if (free) "✓" else "✕",
                color = if (free) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            // Premium status icon
            Text(
                text = if (premium) "✓" else "✕",
                color = if (premium) SoodsanjTheme.PositiveGreen else SoodsanjTheme.NegativeRed,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
        }
    }
}
