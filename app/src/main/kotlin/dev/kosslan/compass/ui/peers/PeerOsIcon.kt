package dev.kosslan.compass.ui.peers

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.kosslan.compass.R
import dev.kosslan.compass.ffi.Os
import java.util.Locale

private const val OFFLINE_ALPHA = 0.38f

@Composable
internal fun PeerOsIcon(
    os: Os?,
    online: Boolean,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
) {
    val onSurface = MaterialTheme.colorScheme.onSurface
    val tint = if (online) onSurface else onSurface.copy(alpha = OFFLINE_ALPHA)
    val description =
        when {
            os != null && online -> stringResource(R.string.peer_os_online, os.name)
            os != null -> stringResource(R.string.peer_os_offline, os.name)
            online -> stringResource(R.string.peer_status_online)
            else -> stringResource(R.string.peer_status_offline)
        }

    Icon(
        painter = painterResource(osIcon(os)),
        contentDescription = description,
        tint = tint,
        modifier = modifier.size(size),
    )
}

@DrawableRes
private fun osIcon(os: Os?): Int =
    when (os?.name?.lowercase(Locale.ROOT)) {
        "linux" -> R.drawable.ic_os_linux
        "android" -> R.drawable.ic_os_android
        "macos", "ios" -> R.drawable.ic_os_apple
        "windows" -> R.drawable.ic_os_windows
        "freebsd" -> R.drawable.ic_os_freebsd
        else -> R.drawable.ic_os_unknown
    }
