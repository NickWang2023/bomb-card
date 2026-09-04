package com.bombcard.app.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bombcard.app.ui.theme.BombCardTheme
import com.bombcard.app.ui.theme.DeepOrange
import com.bombcard.app.ui.theme.WarmWhite

/**
 * 隐私政策页面
 * 建议部署到线上（如 GitHub Pages）后，将此页面作为备份/离线版本
 *
 * TODO(上架前，5分钟)：工信部备案通过后，把真实联系方式填到下方常量中。
 * 届时正文会自动展示邮箱/公众号；不填则只展示 GitHub Issues 渠道。
 */
private const val CONTACT_EMAIL = ""  // 例：你的真实邮箱（请勿使用 example.com 占位）
private const val CONTACT_WECHAT = "" // 例：你的真实公众号名称

class PrivacyPolicyActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BombCardTheme {
                PrivacyPolicyScreen(onBack = { finish() })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicyScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("隐私政策", color = WarmWhite) },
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
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "炸弹卡片APP 隐私政策",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = DeepOrange
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "更新日期：2026年9月",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline
            )
            Spacer(modifier = Modifier.height(16.dp))

            SectionTitle("一、导言")
            BodyText("炸弹卡片（以下简称“我们”）高度重视用户的隐私与个人信息保护。为了给您提供更好的产品体验，我们会根据《中华人民共和国个人信息保护法》等法律法规的规定，充分保障您的信息安全。本隐私政策将帮助您了解我们如何收集、使用、保存和共享您的个人信息。")

            SectionTitle("二、信息收集范围及目的")
            BodyText("本应用为工具类应用，主要功能为本地展示正能量卡片内容。在使用过程中，我们不会主动收集您的个人身份信息、通话记录、短信、联系人等敏感信息。")
            BodyText("我们可能会获取的信息包括：")
            BulletItem("设备基本信息：如设备品牌、型号、系统版本等，仅用于系统兼容性适配与故障排查；")
            BulletItem("应用使用日志：如崩溃日志，用于应用稳定性优化，仅存储于本地设备；")
            BulletItem("网络状态信息：用于判断是否可以加载在线配置文件。")

            SectionTitle("三、信息使用方式")
            BodyText("我们仅在以下场景中使用您的信息：")
            BulletItem("保障应用的正常运行与核心功能实现；")
            BulletItem("改进应用的用户体验与性能；")
            BulletItem("识别并处理应用运行中的技术问题。")

            SectionTitle("四、信息存储与保护")
            BodyText("我们会通过安全的方式存储您的信息，包括采用加密、去标识化等技术措施。所有数据均存储于您的本地设备上，我们不会在未经您同意的情况下将数据上传至任何服务器。")

            SectionTitle("五、您的权利")
            BodyText("根据相关法律法规，您对于您的个人信息拥有以下权利：")
            BulletItem("查询权：您有权访问我们保持的关于您的个人信息；")
            BulletItem("修正权：如果您发现我们处理的信息有误，您有权要求我们修正；")
            BulletItem("删除权：您有权要求我们删除您的个人信息；")
            BulletItem("撤回同意权：您可以随时撤回对本隐私政策的同意，撤回后可能影响部分功能的使用。")

            SectionTitle("六、联系我们")
            BodyText("如果您对本隐私政策有任何疑问、意见或建议，欢迎您通过以下方式与我们联系：")
            BulletItem("GitHub Issues：https://github.com/NickWang2023/bomb-card/issues（推荐，我们会尽快回复）")
            if (CONTACT_EMAIL.isNotBlank()) {
                BulletItem("邮箱：$CONTACT_EMAIL")
            }
            if (CONTACT_WECHAT.isNotBlank()) {
                BulletItem("公众号：$CONTACT_WECHAT")
            }

            SectionTitle("七、政策更新")
            BodyText("我们可能会不时对本隐私政策进行修订。修订后的政策将在应用内提示或通过其他合适方式通知您。如果您在政策更新后继续使用本应用，即视为您已接受修订后的政策。")

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "感谢您的信任与支持！",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline
            )
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = DeepOrange,
        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
    )
}

@Composable
private fun BodyText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun BulletItem(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(start = 8.dp, bottom = 6.dp)
    )
}
