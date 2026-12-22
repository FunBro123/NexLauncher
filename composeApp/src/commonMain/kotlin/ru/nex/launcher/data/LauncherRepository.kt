package ru.nex.launcher.data
import ru.nex.launcher.model.GameProfile
import ru.nex.launcher.model.GameVersion
import ru.nex.launcher.model.LauncherResult
/**
 * Platform-neutral contract. Implementations must use secure OS storage,
 * verify downloaded artifacts and preserve official authentication/ownership checks.
 */
interface LauncherRepository {
    suspend fun listVersions(): Result<List<GameVersion>>
    suspend fun installVersion(versionId: String): LauncherResult
    suspend fun launch(profile: GameProfile): LauncherResult
}
/** Safe placeholder until each platform has a tested implementation. */
class NotConfiguredLauncherRepository : LauncherRepository {
    override suspend fun listVersions(): Result<List<GameVersion>> =
        Result.failure(UnsupportedOperationException("Version catalog is not connected yet."))
    override suspend fun installVersion(versionId: String): LauncherResult =
        LauncherResult.Failure("Version installation is not available in this preview.")
    override suspend fun launch(profile: GameProfile): LauncherResult =
        LauncherResult.Failure("Game launch is not available in this preview.")
}
