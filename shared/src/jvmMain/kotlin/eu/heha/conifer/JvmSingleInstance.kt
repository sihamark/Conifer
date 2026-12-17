package eu.heha.conifer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindow
import androidx.compose.ui.window.rememberDialogState
import conifer.shared.generated.resources.Res
import conifer.shared.generated.resources.already_running_close
import conifer.shared.generated.resources.already_running_message
import conifer.shared.generated.resources.app_name
import eu.heha.conifer.ui.theme.ConiferTheme
import org.jetbrains.compose.resources.stringResource
import java.io.File
import java.io.RandomAccessFile
import java.nio.channels.FileLock
import java.nio.channels.OverlappingFileLockException

private const val LOCK_FILE_NAME = "conifer.lock"

/** Held for the whole run; the OS releases it when the process ends, however it ends. */
private var heldLock: FileLock? = null

/**
 * Takes the data folder for this run, so that only one copy of the app uses it at a time. Two would
 * share one database, both sync, and each would report the other's open log as a run that vanished.
 *
 * Returns false when another copy already holds it. Call before [ConiferApp.initialize].
 */
fun acquireSingleInstanceLock(): Boolean {
    if (heldLock != null) return true
    heldLock = tryLockDataFolder(jvmDataFolder)
    return heldLock != null
}

/** An exclusive lock on [folder]'s lock file, or null when someone else holds it. */
internal fun tryLockDataFolder(folder: File): FileLock? {
    folder.mkdirs()
    val channel = runCatching { RandomAccessFile(File(folder, LOCK_FILE_NAME), "rw").channel }
        .getOrElse { return null }
    val lock = try {
        channel.tryLock()
    } catch (_: OverlappingFileLockException) {
        null // held by this very process
    } catch (_: Exception) {
        null
    }
    if (lock == null) channel.close()
    return lock
}

/** Says that Conifer is already running; closing it ends this copy. */
@Composable
fun AlreadyRunningDialog(onClose: () -> Unit) {
    DialogWindow(
        onCloseRequest = onClose,
        state = rememberDialogState(size = DpSize(360.dp, 160.dp)),
        title = stringResource(Res.string.app_name),
        resizable = false
    ) {
        ConiferTheme {
            Surface {
                Column(
                    verticalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxSize().padding(24.dp)
                ) {
                    Text(
                        stringResource(Res.string.already_running_message),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    TextButton(onClick = onClose, modifier = Modifier.align(Alignment.End)) {
                        Text(stringResource(Res.string.already_running_close))
                    }
                }
            }
        }
    }
}
