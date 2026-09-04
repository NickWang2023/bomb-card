package com.bombcard.app.utils

import android.content.Context
import org.json.JSONObject
import java.io.File

/**
 * 配置管理器 - 读取“底部推广栏”配置
 *
 * 注意：配置文件不会随 APK 打包，普通用户侧永远读不到外部文件，
 * 因此这里返回的默认值就是发布版的实际行为。
 * 默认 enabled=false：未配置真实落地页前，推广栏不显示（避免死链/诱导外链被审核拒绝）。
 * 上线后可改为从 assets 或远程接口读取，实现“不重打包远程开关”。
 */
object ConfigManager {
    
    data class BottomLinkConfig(
        val title: String = "💣 想学做这款APP？",
        val subtitle: String = "1元解锁完整开发教程",
        val url: String = "",
        val buttonText: String = "立即查看",
        val enabled: Boolean = false
    )
    
    private var cachedConfig: BottomLinkConfig? = null
    private var lastLoadTime: Long = 0
    private const val CACHE_VALID_MS = 30000 // 30秒缓存
    
    fun getBottomLinkConfig(context: Context): BottomLinkConfig {
        val now = System.currentTimeMillis()
        if (cachedConfig != null && (now - lastLoadTime) < CACHE_VALID_MS) {
            return cachedConfig!!
        }
        
        cachedConfig = loadConfigFromFile(context)
        lastLoadTime = now
        return cachedConfig!!
    }
    
    private fun loadConfigFromFile(context: Context): BottomLinkConfig {
        // 仅从应用内部存储读取配置（无需申请外部存储权限）
        val possiblePaths = listOf(
            File(context.filesDir, "bombcard_config.json"),
            File(context.getExternalFilesDir(null), "bombcard_config.json")
        )

        val configFile = possiblePaths.find { it.exists() && it.canRead() }
        
        return try {
            if (configFile != null) {
                val json = JSONObject(configFile.readText(Charsets.UTF_8))
                val linkJson = json.optJSONObject("bottom_link") ?: return BottomLinkConfig()
                
                BottomLinkConfig(
                    title = linkJson.optString("title", "💣 想学做这款APP？"),
                    subtitle = linkJson.optString("subtitle", "1元解锁完整开发教程"),
                    url = linkJson.optString("url", ""),
                    buttonText = linkJson.optString("button_text", "立即查看"),
                    enabled = linkJson.optBoolean("enabled", false)
                )
            } else {
                BottomLinkConfig()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            BottomLinkConfig()
        }
    }
    
    /**
     * 获取默认配置文件内容（供接入方参考；发布版不读取外部文件，仅用上面的内置默认值）
     */
    fun getDefaultConfig(): String {
        return """{
  "bottom_link": {
    "title": "💣 想学做这款APP？",
    "subtitle": "1元解锁完整开发教程",
    "url": "https://mp.weixin.qq.com/s/你的真实文章ID",
    "button_text": "立即查看",
    "enabled": false
  }
}""".trimIndent()
    }
}
