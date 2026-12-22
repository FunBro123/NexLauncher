package ru.nex.launcher.storage

import java.util.prefs.Preferences

actual object LocalProfileStorage {
    private const val KEY_NICKNAME = "player_nickname"
    private const val KEY_PROFILE = "selected_game_profile"
    private val preferences: Preferences =
        Preferences.userRoot().node("ru/nex/launcher")

    actual fun loadNickname(): String? =
        preferences.get(KEY_NICKNAME, null)

    actual fun saveNickname(nickname: String) {
        preferences.put(KEY_NICKNAME, nickname)
        preferences.flush()
    }

    actual fun loadSelectedProfile(): String? =
        preferences.get(KEY_PROFILE, null)

    actual fun saveSelectedProfile(profile: String) {
        preferences.put(KEY_PROFILE, profile)
        preferences.flush()
    }
}
