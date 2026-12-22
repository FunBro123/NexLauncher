package ru.nex.launcher.storage

import java.util.prefs.Preferences

actual object LocalProfileStorage {
    private const val KEY_NICKNAME = "player_nickname"
    private val preferences: Preferences =
        Preferences.userRoot().node("ru/nex/launcher")

    actual fun loadNickname(): String? =
        preferences.get(KEY_NICKNAME, null)

    actual fun saveNickname(nickname: String) {
        preferences.put(KEY_NICKNAME, nickname)
        preferences.flush()
    }
}
