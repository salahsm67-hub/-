package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.RtlLayoutWrapper
import com.example.ui.components.SoodsanjTheme
import com.example.viewmodel.AppScreen
import com.example.viewmodel.SoodsanjViewModel

@Composable
fun SplashScreen(viewModel: SoodsanjViewModel) {
    val isFa by viewModel.isPersian.collectAsState()
    
    // Animate letters or logo
    var startAnim by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (startAnim) 1f else 0.7f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "scale"
    )
    val opacity by animateFloatAsState(
        targetValue = if (startAnim) 1f else 0f,
        animationSpec = tween(durationMillis = 1000),
        label = "opacity"
    )

    LaunchedEffect(Unit) {
        startAnim = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SoodsanjTheme.RadialBackground),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            // Shiny Brand Symbol
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(90.dp)
                    .drawBehind {
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(SoodsanjTheme.AccentGold, Color.Transparent),
                                center = Offset(size.width / 2, size.height / 2),
                                radius = size.width / 1.5f
                            ),
                            alpha = 0.35f
                        )
                    }
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(SoodsanjTheme.AccentGold),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "٪",
                        color = SoodsanjTheme.DeepObsidian,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Brand Title
            Text(
                text = if (isFa) "سودسنج" else "SOODSANJ",
                color = Color.White,
                fontSize = 42.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Subtitle Tagline
            Text(
                text = if (isFa) "همه دارایی‌های شما در یکجا؛ سود واقعی شما در یک عدد." 
                       else "All your assets in one place, your real profit in one number.",
                color = SoodsanjTheme.TextMuted,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.widthIn(max = 280.dp)
            )

            Spacer(modifier = Modifier.height(60.dp))

            // Farsi/English toggle
            Button(
                onClick = { viewModel.toggleLanguage() },
                colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.LightNavy),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (isFa) "English" else "فارسی",
                    color = SoodsanjTheme.AccentGold,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Continue Button
            Button(
                onClick = { viewModel.navigateTo(AppScreen.ONBOARDING) },
                colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.AccentGold),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .width(180.dp)
                    .height(48.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (isFa) "شروع کار با برنامه" else "Enter Dashboard",
                        color = SoodsanjTheme.DeepObsidian,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = SoodsanjTheme.DeepObsidian
                    )
                }
            }
        }
    }
}

@Composable
fun OnboardingScreen(viewModel: SoodsanjViewModel) {
    val isFa by viewModel.isPersian.collectAsState()
    var currentPage by remember { mutableStateOf(0) }

    val totalPages = 3

    val sliderIcon: ImageVector = when (currentPage) {
        0 -> Icons.Default.Info
        1 -> Icons.Default.TrendingUp
        else -> Icons.Default.Lock
    }

    val pageTitle = when (currentPage) {
        0 -> if (isFa) "توهم سود در ایران" else "The Profit Illusion"
        1 -> if (isFa) "محاسبه مهار تورم" else "Inflation Shield Calculation"
        else -> if (isFa) "۱۰۰٪ آفلاین و خصوصی" else "100% Offline & Private"
    }

    val pageDescription = when (currentPage) {
        0 -> if (isFa) "تورم سنگین سالانه (مثلاً ۴۵٪) باعث فریب ما می‌شود. یک رشد ۳۵ درصدی دلار در ظاهر سود است اما در اصل قدرت خرید شما را کاهش داده است! سودسنج این مابه التفاوت را مشخص می‌کند."
             else "High annual inflation makes absolute profits deceptive. A 35% gain on USD might look great, but if annual inflation is 45%, you actually lost purchasing power. SoodSanj filters out the noise."
        1 -> if (isFa) "برنامه با توجه به تاریخ خرید، طلا، سکه، دلار، نقره و رمزارزهای شما را نسبت به نرخ تورم ماهانه بازسنجی می‌کند تا سود یا ضرر خالص و حقیقی شما در یک عدد مشخص شود."
             else "SoodSanj automatically indexes every asset based on its purchase date, market prices, and Iranian monthly CPI values to give you your exact real inflation-adjusted return rate."
        else -> if (isFa) "کل داده‌های سبد سرمایه‌گذاری شما فقط و فقط به صورت محلی در حافظه گوشی شما ذخیره می‌شود. هیچ حساب کاربری، ایمیل یا آدرسی لازم نیست. هیچ فایلی به سرورها منتقل نخواهد شد."
             else "Your entire portfolio data remains purely localized inside your device's SQL storage. No account, no email registration, and absolute privacy. Only market exchange rates are fetched from external sources."
    }

    RtlLayoutWrapper(isPersian = isFa) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SoodsanjTheme.RadialBackground),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top skip header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = { viewModel.navigateTo(AppScreen.DASHBOARD) }) {
                        Text(
                            text = if (isFa) "رد کردن" else "Skip",
                            color = SoodsanjTheme.TextMuted,
                            fontSize = 14.sp
                        )
                    }
                }

                // Middle Card Content
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Feature Icon
                    Box(
                        modifier = Modifier
                            .size(110.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF162032)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = sliderIcon,
                            contentDescription = null,
                            tint = SoodsanjTheme.AccentGold,
                            modifier = Modifier.size(54.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(40.dp))

                    // Title
                    Text(
                        text = pageTitle,
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Description
                    Text(
                        text = pageDescription,
                        color = SoodsanjTheme.TextMuted,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        lineHeight = 22.sp,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                }

                // Bottom Indicator and Button Panel
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Dot indicators
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (i in 0 until totalPages) {
                            Box(
                                modifier = Modifier
                                    .size(if (i == currentPage) 24.dp else 8.dp, 8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(if (i == currentPage) SoodsanjTheme.AccentGold else SoodsanjTheme.LightNavy)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    // Button actions
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (currentPage > 0) {
                            TextButton(onClick = { currentPage-- }) {
                                Text(
                                    text = if (isFa) "قبلی" else "Back",
                                    color = SoodsanjTheme.TextMuted,
                                    fontSize = 14.sp
                                )
                            }
                        } else {
                            Box(modifier = Modifier.size(48.dp)) // Equalizer placeholder
                        }

                        Button(
                            onClick = {
                                if (currentPage < totalPages - 1) {
                                    currentPage++
                                } else {
                                    viewModel.navigateTo(AppScreen.DASHBOARD)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SoodsanjTheme.AccentGold),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Text(
                                text = if (currentPage == totalPages - 1) {
                                    if (isFa) "ورود به سبد سرمایه" else "Get Started"
                                } else {
                                    if (isFa) "بعدی" else "Next"
                                },
                                color = SoodsanjTheme.DeepObsidian,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
