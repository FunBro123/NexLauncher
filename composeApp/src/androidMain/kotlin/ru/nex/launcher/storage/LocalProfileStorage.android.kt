package ru.nex.launcher.storage

import android.content.Context
import android.content.SharedPreferences

actual object LocalProfileStorage {
    private const val PREFS_NAME = "nex_launcher_local_profile"
    private const val KEY_NICKNAME = "player_nickname"

    private var preferences: SharedPreferences? = null

    fun initialize(context: Context) {
        preferences = context.applicationContext.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )
    }

    actual fun loadNickname(): String? =
        preferences?.getString(KEY_NICKNAME, null)

    actual fun saveNickname(nickname: String) {
        preferences?.edit()?.putString(KEY_NICKNAME, nickname)?.apply()
    }
}
