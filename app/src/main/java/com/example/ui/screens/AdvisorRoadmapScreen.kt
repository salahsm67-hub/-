package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.*
import com.example.viewmodel.AppScreen
import com.example.viewmodel.SoodsanjViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvisorRoadmapScreen(viewModel: SoodsanjViewModel) {
    val isFa by viewModel.isPersian.collectAsState()

    var activeSubTab by remember { mutableStateOf(0) } // 0: Product & Validation, 1: Technical & Schema, 2: Monetization & Roadmaps

    RtlLayoutWrapper(isPersian = isFa) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = if (isFa) "اهداف و نقشه راه استارتاپ" else "Startup Blueprint & Docs",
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
                        selected = true,
                        onClick = { },
                        icon = { Icon(Icons.Default.ModelTraining, contentDescription = null) },
                        label = { Text(if (isFa) "راهنما" else "Roadmap") },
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
                // Top Tab Selector
                TabRow(
                    selectedTabIndex = activeSubTab,
                    containerColor = SoodsanjTheme.CardNavy,
                    contentColor = SoodsanjTheme.AccentGold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                ) {
                    Tab(
                        selected = activeSubTab == 0,
                        onClick = { activeSubTab = 0 },
                        text = { Text(if (isFa) "چشم‌انداز" else "Vision", fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = activeSubTab == 1,
                        onClick = { activeSubTab = 1 },
                        text = { Text(if (isFa) "فنی و دیتابیس" else "Tech & DB", fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = activeSubTab == 2,
                        onClick = { activeSubTab = 2 },
                        text = { Text(if (isFa) "کسب درآمد و مسیر" else "Roadmap", fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                    )
                }

                // Render Active Section documentation beautifully
                when (activeSubTab) {
                    0 -> VisionSection(isFa)
                    1 -> TechSection(isFa)
                    2 -> MonetizationSection(isFa)
                }
            }
        }
    }
}

@Composable
fun VisionSection(isFa: Boolean) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Document: Vision Card
        DocumentationBlock(
            title = if (isFa) "۱. چشم‌انداز محصول (Soodsanj Vision)" else "1. Product Vision",
            icon = Icons.Default.Campaign,
            isFa = isFa,
            content = if (isFa) """
                • هدف اصلی: کمک به کاربران ایرانی برای فرار از توهم سود اسمی با محاسبه سود حقیقی و منهای نرخ متوسط تورم کشور.
                • مشتریان هدف: پس‌اندازکنندگان ریالی و سرمایه‌گذاران متوسط بازار طلا، سکه، دلار، تتر، نقره و رمزارز با درآمدهای متناوب.
                • ارزش کلیدی: «تمام دارایی‌های شما در یکجا؛ سود واقعی شما در یک عدد.» تمام اطلاعات شما کاملاً خصوصی در دستگاه محلی خواهد ماند.
            """.trimIndent() else """
                • Mission: Help Iranian investors escape "nominal gain illusions" by tracking actual purchasing power changes adjusted for domestic CPI.
                • Target Savers: Iranian citizens holding gold, coins, currencies, or Bitcoin as protective reserves, seeking unified tracking.
                • Privacy Lock: No databases sent serverside. Local device storage protects portfolios from tracking.
            """.trimIndent()
        )

        // Document: Startup Validation Card
        DocumentationBlock(
            title = if (isFa) "۲. اعتبارسنجی استارتاپ (Startup Validation)" else "2. Startup Validation & Risks",
            icon = Icons.Default.Star,
            isFa = isFa,
            content = if (isFa) """
                • ریسک عدم‌حفظ کاربر: نیاز به ورود مستمر وجود دارد. راهکار: ارسال اعلان نوسانات بازار طلا و دلار و ابزارهای ویروسی.
                • ریسک‌های درآمدی: تمایل کم به پرداخت کاربران داخلی. راهکار: نگه‌داشتن پورتفوهای ابتدایی به همراه تبلیغات حمایتی غیرمزاحم یا فروش اشتراک پریمیوم سالانه با هزینه معقول.
                • برتری رقابتی: سهولت رابط کاربری صرافی‌گونه بدون تحمیل مفاهیم پیچیده حسابداری مالی.
            """.trimIndent() else """
                • Retention Risks: Financial trackers suffer from low recurrent usage. Mitigation: Price alert hooks, daily panic sale index updates, scenario calculators.
                • Monetization Risks: Users refuse premium subscriptions. Mitigation: Deliver premium automated metrics (Tax calculator, detailed gold coefficient equations) as an impulse buy.
                • Competitive Advantage: High localization, dual Farsi representation, and tailored calculators like "If I Sold Yesterday" which address regional trading sentiments.
            """.trimIndent()
        )
    }
}

@Composable
fun TechSection(isFa: Boolean) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Technical Architecture Block
        DocumentationBlock(
            title = if (isFa) "۳. معماری فنی سیستم (Technical Architecture)" else "3. Technical Architecture Map",
            icon = Icons.Default.Memory,
            isFa = isFa,
            content = if (isFa) """
                • پلتفرم اصلی: طراحی‌شده با معماری چندلایه‌ای نوین (MVP / MVVM-Clean).
                • لایه‌ ذخیره‌سازی: دیتابیس محلی رابطه ای اس کیوال (Room Database) به صورت کاملاً رمزگذاری شده محلی.
                • لایه شبکه: یکپارچه‌‌سازی با وب‌سرویس‌های اخذ نرخ لحظه ای طلا و ارز با لایه موازی کش شبیه‌ساز (Simulated Rates API Engine) جهت استفاده در زمان‌های فیلترینگ اینترنت.
                • حریم خصوصی: عدم ضبط هرگونه آی‌پی یا اطلاعات تراکنش‌ها بر روی بستر کلود.
            """.trimIndent() else """
                • State Architecture: Mapped on MVVM + Clean repository interfaces, feeding Jetpack Compose unidirectional stateflows.
                • Local Storage Engine: Powered by room databases using reactive flow queries with background coroutine synchronization dispatcher locks.
                • Fallaway API Layer: Public crypto APIs linked with simulated local fallback rates, ensuring the app remains 100% usable during network outages or censorship blockages.
            """.trimIndent()
        )

        // Database Schema Block
        DocumentationBlock(
            title = if (isFa) "۴. ساختار جداول دیتابیس (SQL Local Schema)" else "4. Local Database Schema Details",
            icon = Icons.Default.TableChart,
            isFa = isFa,
            content = if (isFa) """
                • Table 'assets':
                  - id: PRIMARY KEY INTEGER
                  - category: TEXT (GOLD, COIN, CURRENCY, CRYPTO, METAL)
                  - symbol: TEXT UNIQUE identifier (e.g., 'GOLD_18K')
                  - quantity: REAL (The units amount)
                  - purchasePriceRials: REAL
                  - purchaseDate: INTEGER (Epoch timestamp)
                  
                • Table 'price_rates':
                  - symbol: PRIMARY KEY TEXT
                  - priceInRials: REAL (Latest rate)
                  - last24hChangePercent: REAL
            """.trimIndent() else """
                • Table 'assets':
                  - id: PRIMARY KEY INTEGER
                  - category: TEXT (GOLD/COIN/CURRENCY/CRYPTO/METAL)
                  - symbol: TEXT UNIQUE identifier (e.g., 'CRY_BTC')
                  - quantity: REAL
                  - purchasePriceRials: REAL
                  - purchaseDate: INTEGER timestamp
                  
                • Table 'price_rates':
                  - symbol: PRIMARY KEY TEXT
                  - priceInRials: REAL
                  - last24hChangePercent: REAL
            """.trimIndent()
        )
    }
}

@Composable
fun MonetizationSection(isFa: Boolean) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Monetization Strategies
        DocumentationBlock(
            title = if (isFa) "۵. مدل درآمدی استارتاپ (Monetization Plans)" else "5. Monetization Strategy Comparison",
            icon = Icons.Default.MonetizationOn,
            isFa = isFa,
            content = if (isFa) """
                • طرح رایگان (Free Plan): ثبت حداکثر ۳ دارایی مجزا، فرم ساده ثبت دارایی، محاسبات اصطکاک سود ظاهری.
                • طرح پریمیوم ماهیانه و سالیانه (Premium): ثبت بی‌نهایت دارایی، دسترسی به ابزارهای ویروسی و سناریوسازی حرفه‌ای، نمودارهای عملکرد دقیق تاریخی، تحلیل مقایسه‌ای پیشرفته.
                • استراتژی تبدیل: استفاده از ابزار حسرت (FOMO) به عنوان قلاب ارجاع؛ کاربران کدهای محاسباتی فرضی خود را در شبکه اجتماعی به اشتراک می‌گذارند تا بقیه را ترغیب کنند.
            """.trimIndent() else """
                • Free Tier: Track up to 3 individual assets with base charts, simple calculations.
                • Premium Monthy / Annual: Limitless assets, analytics diversification dashboards, full interactive "What If" sliders, panic index logs, export options.
                • Conversion Funnel: The "FOMO Calculator" is exposed for free twice daily. Accessing deeper simulations prompts the premium subscribe slider.
            """.trimIndent()
        )

        // MVP ROADMAP
        DocumentationBlock(
            title = if (isFa) "۶. نقشه راه توسعه MVP (Development Milestones)" else "6. Week-by-Week MVP Roadmap",
            icon = Icons.Default.Map,
            isFa = isFa,
            content = if (isFa) """
                • هفته اول (هسته فنی): پیاده‌سازی پایگاه داده Room، مدل‌های داده‌ای، کلاس‌های محاسباتی و تست همخوانی رابط کاربری.
                • هفته دوم (داشبورد): تکمیل داشبورد اصلی، نمودارهای دایره‌ای توزیع در Compose، فرم اعتبارسنجی ثبت دارایی‌ها.
                • هفته سوم (ابزارهای پیشرفته): اتصال به وب‌سرویس‌ها، طراحی ابزارهای پیش‌بینی «What-If» و ماشین‌حساب‌های ویروسی حسرت.
                • هفته چهارم (تست و بهینه‌سازی): تست کاربری، پیاده‌سازی طرح اشتراک پریمیوم دمو، انتشار نهایی و تست‌های رکوردر اسکرین‌شات.
            """.trimIndent() else """
                • Week 1: Scaffold local Room DB schemas and coordinate core calculation equations (absolute returns, inflation adjusters).
                • Week 2: Build the core UI dashboard layouts, allocations wheels, performance lines, and responsive form validation gates.
                • Week 3: Integrate API refreshers alongside local rate random-walk simulation consoles. Scaffold FOMO tables.
                • Week 4: Deliver premium modules, settings panel, backup mock import/export representations, and compile for distributions.
            """.trimIndent()
        )
    }
}

@Composable
fun DocumentationBlock(
    title: String,
    icon: ImageVector,
    isFa: Boolean,
    content: String
) {
    var expanded by remember { mutableStateOf(false) }

    MainCard(
        backgroundColor = SoodsanjTheme.CardNavy,
        onClick = { expanded = !expanded }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = SoodsanjTheme.AccentGold, modifier = Modifier.size(20.dp))
                Text(text = title, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Black)
            }
            Icon(
                imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                contentDescription = null,
                tint = SoodsanjTheme.TextMuted
            )
        }

        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Column(modifier = Modifier.padding(top = 12.dp)) {
                HorizontalDivider(color = SoodsanjTheme.LightNavy, thickness = 1.dp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = content,
                    color = Color.White,
                    fontSize = 12.sp,
                    lineHeight = 20.sp,
                    textAlign = if (isFa) TextAlign.Justify else TextAlign.Left,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
