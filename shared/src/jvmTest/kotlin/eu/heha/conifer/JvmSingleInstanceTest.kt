package eu.heha.conifer

import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class JvmSingleInstanceTest {

    @Test
    fun aSecondCopyCannotTakeTheFolderUntilTheFirstLetsGo() {
        val folder = Files.createTempDirectory("conifer-lock").toFile()
        try {
            val first = assertNotNull(tryLockDataFolder(folder), "a free folder can be taken")
            assertNull(tryLockDataFolder(folder), "a held folder must not be taken twice")

            first.channel().close()
            assertNotNull(tryLockDataFolder(folder), "a released folder can be taken again")
                .channel().close()
        } finally {
            folder.deleteRecursively()
        }
    }
}
