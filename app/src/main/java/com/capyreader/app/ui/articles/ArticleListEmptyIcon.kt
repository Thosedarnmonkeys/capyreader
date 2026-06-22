package com.capyreader.app.ui.articles

import android.view.HapticFeedbackConstants
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.capyreader.app.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

enum class SleepStage { Z0, Z1, Z2 }

@Composable
fun ArticleListEmptyIcon() {
    val scope = rememberCoroutineScope()
    val view = LocalView.current
    val (sleepStage, setSleepStage) = remember { mutableStateOf(SleepStage.Z2) }

    val icon = when (sleepStage) {
        SleepStage.Z0 -> R.drawable.capy_sleep_z0
        SleepStage.Z1 -> R.drawable.capy_sleep_z1
        SleepStage.Z2 -> R.drawable.capy_sleep_z2
    }

    Icon(
        painterResource(icon),
        contentDescription = null,
        tint = colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
        modifier = Modifier
            .size(100.dp)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
            ) {
                scope.launch {
                    delay(200)
                    view.performHapticFeedback(HapticFeedbackConstants.CONTEXT_CLICK)
                    setSleepStage(SleepStage.Z0)
                    delay(300)
                    setSleepStage(SleepStage.Z1)
                    delay(300)
                    setSleepStage(SleepStage.Z2)
                }
            }
    )
}

@Preview
@Composable
private fun ArticleListEmptyIconPreview() {
    ArticleListEmptyIcon()
}
