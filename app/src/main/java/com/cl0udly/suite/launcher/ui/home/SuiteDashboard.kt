@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.cl0udly.suite.launcher.ui.home

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import com.cl0udly.suite.launcher.ui.theme.FontShadowText as Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cl0udly.suite.launcher.data.IconDesign
import com.cl0udly.suite.launcher.data.MediaPlayerStyle
import com.cl0udly.suite.launcher.data.media.MediaCommand
import com.cl0udly.suite.launcher.data.media.NowPlaying
import com.cl0udly.suite.launcher.ui.components.LauncherLayout
import com.cl0udly.suite.launcher.ui.theme.LocalLauncherAppearance
import com.cl0udly.suite.launcher.ui.theme.SuiteAccent
import com.cl0udly.suite.launcher.ui.theme.SuiteAccentColors

private const val PackageBitchord = "com.cl0udly.suite.bitchord"
private const val PackageYoutube = "com.cl0udly.suite.youtube"

private val DefaultMediaPlayerStyle = MediaPlayerStyle()
private val DefaultIconDesign = IconDesign()

/** Suite-дашборд на главном экране: заголовок, блок «Сейчас играть» и быстрый запуск клиентов. */
@Composable
fun SuiteDashboard(
    media: NowPlaying?,
    onMediaCommand: (String, MediaCommand) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier,
    accent: SuiteAccent = SuiteAccent.Default,
) {
    val context = LocalContext.current
    val appearance = LocalLauncherAppearance.current

    Column(modifier = modifier) {
        // Заголовок раздела Suite
        Text(
            text = "Suite",
            modifier = Modifier
                .padding(horizontal = LauncherLayout.ContentInset, vertical = 4.dp),
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = appearance.text,
        )

        // Блок «Сейчас играть» — через существующий media-слой (HomeMediaPlayer).
        if (media != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = LauncherLayout.ContentInset, vertical = 4.dp),
                shape = LauncherLayout.RowShape,
                colors = remember(accent) {
                    CardDefaults.cardColors(containerColor = SuiteAccentColors.containerColor(accent))
                },
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        text = "Сейчас играет",
                        modifier = Modifier.padding(bottom = 12.dp),
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = appearance.text,
                    )
                    HomeMediaPlayer(
                        media = media,
                        onCommand = onMediaCommand,
                        style = DefaultMediaPlayerStyle,
                        iconDesign = DefaultIconDesign,
                    )
                }
            }
        }

        // Быстрый запуск клиентов Suite (кнопка безопасна даже если приложение не установлено).
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = LauncherLayout.ContentInset, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SuiteLaunchButton(
                packageName = PackageBitchord,
                label = "Bitchord",
                modifier = Modifier.weight(1f),
                onLaunch = { launchSuiteApp(context, it) },
                accent = accent,
            )
            SuiteLaunchButton(
                packageName = PackageYoutube,
                label = "YouTube",
                modifier = Modifier.weight(1f),
                onLaunch = { launchSuiteApp(context, it) },
                accent = accent,
            )
        }
    }
}

/** Кнопка запуска приложения по имени пакета с отображением статуса установки. */
@Composable
private fun SuiteLaunchButton(
    packageName: String,
    label: String,
    modifier: Modifier = Modifier,
    onLaunch: (String) -> Unit,
    accent: SuiteAccent,
) {
    val context = LocalContext.current
    val packageManager = context.packageManager
    val installed = remember { packageManager.getLaunchIntentForPackage(packageName) != null }

    val appLabel = remember(packageName) {
        runCatching {
            packageManager.getApplicationInfo(packageName, 0).loadLabel(packageManager)?.toString()
        }.getOrDefault(label)
    }

    val containerColor = SuiteAccentColors.containerColor(accent)
    val iconColor = SuiteAccentColors.iconBackground(accent)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(containerColor, RoundedCornerShape(20.dp))
            .clickable(enabled = true, onClick = { onLaunch(packageName) }),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier.size(32.dp).background(iconColor, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = if (installed) "▶" else "↗",
                    color = if (installed) Color.White else Color(0xFF1D1B20),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = appLabel ?: label,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = if (installed) "Установлен" else "Не установлен",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

/** Запускает приложение по пакету через Intent; не падает, если пакет не установлен. */
private fun launchSuiteApp(context: Context, packageName: String) {
    runCatching {
        val intent = context.packageManager.getLaunchIntentForPackage(packageName) ?: return@runCatching
        context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }.onFailure {
        // Приложение не установлено или не может быть запущено — кнопка остаётся безопасной.
    }
}
