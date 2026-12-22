package ru.nex.launcher.model
enum class GameEdition { JAVA, BEDROCK }
data class GameProfile(
    val id: String,
    val name: String,
    val edition: GameEdition,
    val gameVersion: String? = null,
    val loader: String? = null,
    val gameDirectory: String? = null
)
data class GameVersion(
    val id: String,
    val type: String,
    val releaseTime: String,
    val url: String,
    val sha1: String? = null
)
sealed interface LauncherResult {
    data class Success(val message: String) : LauncherResult
    data class Failure(val message: String, val cause: Throwable? = null) : LauncherResult
}
