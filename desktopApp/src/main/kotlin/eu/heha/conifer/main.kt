package eu.heha.conifer

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import conifer.desktopapp.generated.resources.app_icon_linux
import conifer.desktopapp.generated.resources.app_icon_macos
import conifer.desktopapp.generated.resources.app_icon_windows
import conifer.shared.generated.resources.Res
import conifer.shared.generated.resources.app_name
import eu.heha.conifer.net.coniferUserAgent
import eu.heha.conifer.update.GitHubReleases
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.skiko.OS
import org.jetbrains.skiko.hostOs
import java.awt.Dimension
import kotlin.math.roundToInt
import conifer.desktopapp.generated.resources.Res as DesktopRes

// Smallest window the UI still works in: narrower than the mockup's 390 dp phone, but the
// single-pane layout takes it, and the height still holds the top bar, a day header with a bit or
// two, and the composer. Deliberately below the 600 dp two-pane breakpoint, so the single-pane
// layout stays reachable by resizing.
private val MIN_WINDOW_SIZE = DpSize(300.dp, 480.dp)

/**
 * A window's AWT units line up 1:1 with dp — the display's scale factor is the toolkit's business,
 * not ours (checked on a 2x display: the default `WindowState` of 800 x 600.dp yields an 800 x 600
 * AWT window), so the size passes through unconverted.
 */
private fun DpSize.toAwtDimension() =
    Dimension(width.value.roundToInt(), height.value.roundToInt())

fun main() {
    // Before initialize: that writes this run's record and log, which a second copy must not touch.
    if (!acquireSingleInstanceLock()) {
        application { AlreadyRunningDialog(onClose = ::exitApplication) }
        return
    }
    coniferApplication()
}

private fun coniferApplication() = application {
    ConiferApp.initialize(
        isDebug = isJvmDebugLaunch,
        platform = JvmPlatform,
        dateTimeFormats = JvmDateTimeFormats(),
        databaseInitializer = JvmDatabaseInitializer,
        preferencesInitializer = JvmPreferencesInitializer,
        credentialsInitializer = JvmCredentialsInitializer,
        browserOpener = JvmBrowserOpener,
        clipboardController = JvmClipboardController,
        reportShareController = JvmReportShareController,
        logFileInitializer = JvmLogFileInitializer,
        uncaughtErrorInitializer = JvmUncaughtErrorInitializer,
        appPresenceInitializer = JvmAppPresenceInitializer,
        updateSource = GitHubReleases(coniferUserAgent(JvmPlatform))
    )
    Window(
        onCloseRequest = ::exitApplication,
        icon = painterResource(windowIcon()),
        title = stringResource(Res.string.app_name)
    ) {
        // Compose has no window-state property for this; the limit goes straight to the AWT window.
        LaunchedEffect(Unit) {
            window.minimumSize = MIN_WINDOW_SIZE.toAwtDimension()
        }
        ConiferApp.AppContent()
    }
}

/** App icon on the host's icon grid, matching the icon of its native distribution. */
private fun windowIcon(): DrawableResource = when (hostOs) {
    OS.MacOS -> DesktopRes.drawable.app_icon_macos
    OS.Windows -> DesktopRes.drawable.app_icon_windows
    else -> DesktopRes.drawable.app_icon_linux
}
