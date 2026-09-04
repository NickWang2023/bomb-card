package com.bombcard.app.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.bombcard.app.data.CardRepository
import com.bombcard.app.data.SoulCard
import com.bombcard.app.ui.components.BombCard
import com.bombcard.app.ui.components.DateHeader
import com.bombcard.app.ui.components.WeatherWidget
import com.bombcard.app.ui.theme.*
import kotlinx.coroutines.delay
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val context = LocalContext.current
    // 默认展示“今日卡”（同日确定性、次日自动更换），用户仍可点“换一张”随机浏览
    var currentCard by remember { mutableStateOf(CardRepository.getDailyCard()) }
    var menuExpanded by remember { mutableStateOf(false) }

    // App 常驻跨天时（如后台挂过夜），每分钟检查一次日期，跨日自动切换到新一天的今日卡
    var displayedDayOfYear by remember { mutableIntStateOf(Calendar.getInstance().get(Calendar.DAY_OF_YEAR)) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000)
            val now = Calendar.getInstance()
            if (now.get(Calendar.DAY_OF_YEAR) != displayedDayOfYear) {
                displayedDayOfYear = now.get(Calendar.DAY_OF_YEAR)
                currentCard = CardRepository.getDailyCard()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "💣 心灵炸弹",
                        style = MaterialTheme.typography.headlineMedium,
                        color = WarmWhite,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    Box {
                        IconButton(onClick = { menuExpanded = true }) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "更多",
                                tint = WarmWhite
                            )
                        }
                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = { menuExpanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("隐私政策") },
                                onClick = {
                                    menuExpanded = false
                                    context.startActivity(Intent(context, PrivacyPolicyActivity::class.java))
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("关于") },
                                onClick = {
                                    menuExpanded = false
                                    context.startActivity(Intent(context, AboutActivity::class.java))
                                }
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepOrange,
                    titleContentColor = WarmWhite
                )
            )
        },
        bottomBar = {
            WeatherWidget()
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(WarmWhite)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Date Header
            DateHeader()
            
            // Title
            Text(
                text = "今日心灵炸弹",
                style = MaterialTheme.typography.headlineSmall,
                color = DeepOrange,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            
            // Bomb Card
            BombCard(
                card = currentCard,
                onRefresh = {
                    var newCard = CardRepository.getRandomCard()
                    while (newCard.id == currentCard.id) {
                        newCard = CardRepository.getRandomCard()
                    }
                    currentCard = newCard
                }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Motivational quote at bottom
            Text(
                text = "💡 每天一颗心灵炸弹，引爆你的正能量！",
                style = MaterialTheme.typography.labelMedium,
                color = LightText,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
            )
            
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}