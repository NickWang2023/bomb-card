package com.bombcard.app.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

/**
 * 偏好设置管理器
 * 用于管理用户隐私政策同意状态等本地数据
 */
object PreferenceManager {
    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "bomb_card_prefs")

    private val KEY_PRIVACY_ACCEPTED = booleanPreferencesKey("privacy_accepted")
    private val KEY_FIRST_LAUNCH = booleanPreferencesKey("first_launch_completed")

    /**
     * 检查用户是否已同意隐私政策
     */
    suspend fun isPrivacyAccepted(context: Context): Boolean {
        return context.dataStore.data.map { prefs ->
            prefs[KEY_PRIVACY_ACCEPTED] ?: false
        }.first()
    }

    /**
     * 设置用户隐私政策同意状态
     */
    suspend fun setPrivacyAccepted(context: Context, accepted: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[KEY_PRIVACY_ACCEPTED] = accepted
        }
    }

    /**
     * 获取隐私同意状态的 Flow（用于 Compose 观察）
     */
    fun getPrivacyAcceptedFlow(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { prefs ->
            prefs[KEY_PRIVACY_ACCEPTED] ?: false
        }
    }

    /**
     * 检查是否是第一次启动（用于可能的新手引导逻辑）
     */
    suspend fun isFirstLaunch(context: Context): Boolean {
        return context.dataStore.data.map { prefs ->
            prefs[KEY_FIRST_LAUNCH] ?: true
        }.first()
    }

    /**
     * 标记第一次启动已完成
     */
    suspend fun markFirstLaunchCompleted(context: Context) {
        context.dataStore.edit { prefs ->
            prefs[KEY_FIRST_LAUNCH] = false
        }
    }
}
