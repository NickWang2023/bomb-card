package com.bombcard.app.ui.components

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.bombcard.app.ui.screens.PrivacyPolicyActivity
import com.bombcard.app.ui.theme.DeepOrange
import com.bombcard.app.ui.theme.WarmWhite

/**
 * 隐私政策同意弹窗
 * 首次启动时显示，用户必须同意才能进入主界面
 */
@Composable
fun PrivacyConsentDialog(
    onAccept: () -> Unit,
    onDecline: () -> Unit
) {
    val context = LocalContext.current

    AlertDialog(
        onDismissRequest = { /* 不允许点击外部关闭 */ },
        icon = {
            Text(text = "🔐", style = MaterialTheme.typography.headlineMedium)
        },
        title = {
            Text(
                text = "隐私政策与用户协议",
                style = MaterialTheme.typography.titleLarge,
                color = DeepOrange
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 400.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = "尊敬的用户，欢迎使用炸弹卡片！",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Text(
                    text = "为保障您的权益，在使用本应用前，请您先仔细阅读并充分理解《隐私政策》与《用户协议》的全部内容。",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Text(
                    text = "我们将会收集、使用和保护您的个人信息，您可以了解以下内容：",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                val items = listOf(
                    "• 信息收集范围及目的：仅用于应用核心功能体验与优化",
                    "• 信息存储与保护：数据仅存储于本地设备，不上传敏感信息",
                    "• 您的权利：您有权访问、修正和删除您的个人信息",
                    "• 第三方SDK：本应用暂未接入第三方数据收集SDK"
                )
                items.forEach { item ->
                    Text(
                        text = item,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // 查看完整隐私政策链接
                TextButton(
                    onClick = {
                        context.startActivity(Intent(context, PrivacyPolicyActivity::class.java))
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(
                        text = "查看完整《隐私政策》",
                        color = DeepOrange,
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "点击「同意」即表示您已阅读并同意以上条款，可正式开始使用本应用。",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onAccept,
                colors = ButtonDefaults.buttonColors(containerColor = DeepOrange)
            ) {
                Text(text = "同意并继续", color = WarmWhite)
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDecline) {
                Text(text = "不同意退出")
            }
        }
    )
}
