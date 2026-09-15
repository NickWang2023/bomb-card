package com.bombcard.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.bombcard.app.data.CardRepository
import com.bombcard.app.ui.components.PrivacyConsentDialog
import com.bombcard.app.ui.screens.HomeScreen
import com.bombcard.app.ui.theme.BombCardTheme
import com.bombcard.app.ui.theme.DeepOrange
import com.bombcard.app.utils.PreferenceManager
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 初始化卡片仓库（加载本地文件）
        CardRepository.init(this)

        setContent {
            BombCardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var privacyAccepted by remember { mutableStateOf<Boolean?>(null) }

                    // 检查隐私政策同意状态
                    LaunchedEffect(Unit) {
                        privacyAccepted = PreferenceManager.isPrivacyAccepted(this@MainActivity)
                    }

                    when (privacyAccepted) {
                        null -> {
                            // 加载中，显示空白或加载指示
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                CircularProgressIndicator(color = DeepOrange)
                            }
                        }
                        false -> {
                            PrivacyConsentDialog(
                                onAccept = {
                                    lifecycleScope.launch {
                                        PreferenceManager.setPrivacyAccepted(this@MainActivity, true)
                                        privacyAccepted = true
                                    }
                                },
                                onDecline = {
                                    finish()
                                }
                            )
                        }
                        true -> {
                            HomeScreen()
                        }
                    }
                }
            }
        }
    }
}
