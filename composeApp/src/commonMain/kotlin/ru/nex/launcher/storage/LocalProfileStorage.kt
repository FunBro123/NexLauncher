package ru.nex.launcher.storage

/**
 * Stores a non-secret local player nickname on this device.
 * Local profiles are not authenticated Minecraft accounts.
 */
expect object LocalProfileStorage {
    fun loadNickname(): String?
    fun saveNickname(nickname: String)
    fun loadSelectedProfile(): String?
    fun saveSelectedProfile(profile: String)
}
