package ru.nex.launcher.model
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
class LauncherModelsTest {
    @Test
    fun profileKeepsEditionAndOptionalSettings() {
        val profile = GameProfile("default", "Survival", GameEdition.JAVA)
        assertEquals(GameEdition.JAVA, profile.edition)
        assertEquals("Survival", profile.name)
        assertNull(profile.gameVersion)
    }
}
