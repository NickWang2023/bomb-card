package com.bombcard.app.ui.screens

import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Update
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.bombcard.app.ui.theme.BombCardTheme
import com.bombcard.app.ui.theme.DeepOrange
import com.bombcard.app.ui.theme.WarmWhite

/**
 * 关于页面
 * 展示版本信息、备案号、隐私政策入口、分享功能
 */
class AboutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BombCardTheme {
                AboutScreen(onBack = { finish() })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val packageInfo = try {
        context.packageManager.getPackageInfo(context.packageName, 0)
    } catch (e: PackageManager.NameNotFoundException) {
        null
    }
    val versionName = packageInfo?.versionName ?: "1.0.1"
    val versionCode = packageInfo?.longVersionCode ?: 2L

    // 从 Manifest 读取备案号（如已配置）
    val beianNumber = try {
        val appInfo = context.packageManager.getApplicationInfo(context.packageName, PackageManager.GET_META_DATA)
        appInfo.metaData?.getString("app_beian_number") ?: "暂未填写"
    } catch (e: Exception) {
        "暂未填写"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("关于", color = WarmWhite) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "返回",
                            tint = WarmWhite
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepOrange)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 应用图标占位
            Surface(
                shape = MaterialTheme.shapes.large,
                color = DeepOrange.copy(alpha = 0.1f),
                modifier = Modifier.size(80.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "💣",
                        style = MaterialTheme.typography.headlineLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "炸弹卡片",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = DeepOrange
            )

            Text(
                text = "每日心灵鸡汤，引爆你的正能量",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 版本号
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.height(28.dp)
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "版本 $versionName (Build $versionCode)",
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 备案号显示
            if (beianNumber.isNotBlank() && beianNumber != "请填写备案号" && beianNumber != "暂未填写") {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = DeepOrange.copy(alpha = 0.08f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = DeepOrange,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "APP备案号",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.outline
                            )
                            Text(
                                text = beianNumber,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // 功能列表
            val items = listOf(
                Triple("隐私政策", Icons.Default.Policy) {
                    context.startActivity(Intent(context, PrivacyPolicyActivity::class.java))
                },
                Triple("分享给朋友", Icons.Default.Share) {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, "推荐一款很棒的APP：炸弹卡片，每天一张心灵鸡汤卡片，快来下载吧！")
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "分享到"))
                },
                Triple("检查更新", Icons.Default.Update) {
                    // 可接入远程版本检查
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/NickWang2023/bomb-card/releases"))
                    context.startActivity(intent)
                }
            )

            items.forEach { (title, icon, onClick) ->
                ListItem(
                    headlineContent = { Text(title) },
                    leadingContent = {
                        Icon(imageVector = icon, contentDescription = null, tint = DeepOrange)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onClick() }
                )
                HorizontalDivider()
            }

            Spacer(modifier = Modifier.weight(1f))

            // TODO(上架前)：与工信部 APP 备案主体保持一致（个人备案通常写开发者本人真实姓名/备案主体名）
            Text(
                text = "© 2026 Nick Wang 版权所有",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline,
                textAlign = TextAlign.Center
            )
        }
    }
}
