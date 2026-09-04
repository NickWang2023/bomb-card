package com.bombcard.app.utils

import android.content.Context
import org.json.JSONObject
import java.io.File

/**
 * 配置管理器 - 从本地文件读取配置
 * 配置文件路径：/sdcard/Download/bombcard_config.json
 */
object ConfigManager {
    
    data class BottomLinkConfig(
        val title: String = "💣 想学做这款APP？",
        val subtitle: String = "1元解锁完整开发教程",
        val url: String = "https://mp.weixin.qq.com/s/XXXXX",
        val buttonText: String = "立即查看",
        val enabled: Boolean = true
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
                    url = linkJson.optString("url", "https://mp.weixin.qq.com/s/XXXXX"),
                    buttonText = linkJson.optString("button_text", "立即查看"),
                    enabled = linkJson.optBoolean("enabled", true)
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
     * 获取默认配置文件内容（用于用户参考）
     */
    fun getDefaultConfig(): String {
        return """{
  "bottom_link": {
    "title": "💣 想学做这款APP？",
    "subtitle": "1元解锁完整开发教程",
    "url": "https://mp.weixin.qq.com/s/XXXXX",
    "button_text": "立即查看",
    "enabled": true
  }
}""".trimIndent()
    }
}
