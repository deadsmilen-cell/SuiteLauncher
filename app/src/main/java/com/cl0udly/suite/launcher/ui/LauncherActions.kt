package com.cl0udly.suite.launcher.ui

import com.cl0udly.suite.launcher.data.FontShadow
import androidx.compose.ui.geometry.Rect
import android.net.Uri
import com.cl0udly.suite.launcher.data.notifications.NotificationActionResult
import com.cl0udly.suite.launcher.data.ItemIcon
import com.cl0udly.suite.launcher.data.AppCategory
import com.cl0udly.suite.launcher.data.PopupItem
import com.cl0udly.suite.launcher.data.LauncherApp
import com.cl0udly.suite.launcher.data.IndexedSearchShortcut
import com.cl0udly.suite.launcher.data.LauncherFolder
import com.cl0udly.suite.launcher.data.WidgetStackStyle
import com.cl0udly.suite.launcher.data.FolderPlacement
import com.cl0udly.suite.launcher.data.LauncherSettings
import com.cl0udly.suite.launcher.data.ClockStyle
import com.cl0udly.suite.launcher.data.AgendaAppearance
import com.cl0udly.suite.launcher.data.HomeLayout
import com.cl0udly.suite.launcher.data.MediaPlayerStyle
import com.cl0udly.suite.launcher.data.LauncherShortcut
import com.cl0udly.suite.launcher.data.ScheduleEvent
import com.cl0udly.suite.launcher.data.tasks.TaskItem
import com.cl0udly.suite.launcher.data.ShortcutResult
import com.cl0udly.suite.launcher.data.ShortcutStatus
import com.cl0udly.suite.launcher.data.WallpaperTextMode
import com.cl0udly.suite.launcher.data.media.MediaCommand

/** Platform actions are injected so all launcher surfaces can be previewed and tested. */
data class LauncherActions(
    val requestDefaultHome: () -> Unit = {},
    val exportBackup: suspend (Uri) -> Result<Unit> = { Result.failure(UnsupportedOperationException()) },
    val restoreBackup: suspend (Uri) -> Result<Unit> = { Result.failure(UnsupportedOperationException()) },
    val openHome: () -> Unit = {},
    val chooseWallpaper: () -> Unit = {},
    val requestUsageAccess: () -> Unit = {},
    val refreshUsageRanking: () -> Unit = {},
    val requestPrivateSpace: (Boolean, () -> Unit) -> Unit = { _, _ -> },
    val closePrivateSpace: () -> Unit = {},
    val openPrivateSpaceSettings: () -> Unit = {},
    val reorderPrivateApps: (List<String>) -> Unit = {},
    val resetPrivateSpaceAppearance: suspend () -> Boolean = { false },
    val reorderWorkApps: (List<String>) -> Unit = {},
    val resetWorkProfileAppearance: suspend () -> Boolean = { false },
    val openWorkProfileSettings: () -> Unit = {},
    val appInfo: (LauncherApp) -> Unit = {},
    val screenTime: (LauncherApp) -> Unit = {},
    val uninstall: (LauncherApp) -> Unit = {},
    val rename: (LauncherApp, String) -> Unit = { _, _ -> },
    val setItemIcon: suspend (LauncherApp, ItemIcon?) -> Boolean = { _, _ -> false },
    val importItemIcon: suspend (LauncherApp, Uri) -> Boolean = { _, _ -> false },
    val showShortcutInAppList: (LauncherApp, Boolean) -> Unit = { _, _ -> },
    val removeShortcut: suspend (LauncherApp) -> Boolean = { false },
    val rememberShortcut: suspend (LauncherApp) -> Boolean = { false },
    val updatePopup: (LauncherApp, List<LauncherApp>, (List<PopupItem>) -> List<PopupItem>) -> Unit = { _, _, _ -> },
    val addPopupWidget: (LauncherApp, List<LauncherApp>) -> Unit = { _, _ -> },
    val categorize: (LauncherApp, String?) -> Unit = { _, _ -> },
    val copyPackageName: (LauncherApp) -> Unit = {},
    val storePage: (LauncherApp) -> Unit = {},
    val newEvent: () -> Unit = {},
    val newTask: () -> Unit = {},
    val addAgendaWidget: () -> Unit = {},
    val openEvent: (ScheduleEvent) -> Unit = {},
    val refreshAgenda: () -> Unit = {},
    val refreshCalendarSources: () -> Unit = {},
    val requestTasksAccess: () -> Unit = {},
    val openTasksAccessSettings: () -> Unit = {},
    val refreshTasks: () -> Unit = {},
    val openTasks: () -> Unit = {},
    val getTasks: () -> Unit = {},
    val openTask: (TaskItem) -> Unit = {},
    val completeTask: (TaskItem) -> Unit = {},
    val textMode: (WallpaperTextMode) -> Unit = {},
    val themedIcons: (Boolean) -> Unit = {},
    val refreshIconPacks: () -> Unit = {},
    val refreshApps: () -> Unit = {},
    val updateSettings: ((LauncherSettings) -> LauncherSettings) -> Unit = {},
    val applyClockStyle: suspend (ClockStyle) -> Boolean = { false },
    val applyFontShadow: suspend (FontShadow) -> Boolean = { false },
    val applyAgendaAppearance: suspend (AgendaAppearance, HomeLayout?) -> Boolean = { _, _ -> false },
    val discardAgendaWidgetDraft: suspend () -> Boolean = { false },
    val applyMediaStyle: suspend (MediaPlayerStyle) -> Boolean = { false },
    val deleteFonts: suspend (Set<String>) -> Boolean = { false },
    val applyIconDesign: suspend (ItemIcon) -> Boolean = { false },
    val deleteIconDesigns: suspend (Set<String>) -> Boolean = { false },
    val setHiddenApps: (Set<String>) -> Unit = {},
    val hideApp: (LauncherApp) -> Unit = {},
    val setFolderAutoHide: (String, Boolean) -> Unit = { _, _ -> },
    val saveFolder: (LauncherFolder) -> Unit = {},
    val updateWidgetStackStyle: (String, WidgetStackStyle) -> Unit = { _, _ -> },
    val updateFolder: (String, String?, FolderPlacement?, Boolean?) -> Unit = { _, _, _, _ -> },
    val setFolderFavorites: suspend (Map<String, Boolean>) -> Boolean = { false },
    val deleteFolder: (String) -> Unit = {},
    val saveAppCategory: (AppCategory) -> Unit = {},
    val updateAppCategory: (String, (AppCategory) -> AppCategory) -> Unit = { _, _ -> },
    val deleteAppCategory: (String) -> Unit = {},
    val toggleCategoryItem: (String, LauncherApp) -> Unit = { _, _ -> },
    val shortcuts: suspend (LauncherApp) -> ShortcutResult = { ShortcutResult(ShortcutStatus.DefaultLauncherRequired) },
    val cachedShortcuts: (LauncherApp) -> ShortcutResult? = { null },
    val prepareShortcuts: (LauncherApp) -> Unit = {},
    /** Search's shortcut index, owned by the ViewModel so it survives closing search. */
    val searchShortcutApps: kotlinx.coroutines.flow.StateFlow<Map<String, List<IndexedSearchShortcut>>> =
        kotlinx.coroutines.flow.MutableStateFlow(emptyMap()),
    val ensureSearchShortcuts: (List<LauncherApp>) -> Unit = {},
    val pauseSearchShortcuts: () -> Unit = {},
    val reorderFavorites: (List<String>) -> Unit = {},
    val toggleFavorite: (LauncherApp) -> Unit = {},
    val launchAppAt: ((LauncherApp, Rect) -> Unit)? = null,
    val launchSearchApp: ((LauncherApp, Rect?) -> Unit)? = null,
    val launchShortcutAt: ((LauncherShortcut, Rect) -> Unit)? = null,
    val launchShortcut: (LauncherShortcut) -> Unit = {},
    val requestMediaAccess: () -> Unit = {},
    val controlMedia: (String, MediaCommand) -> Unit = { _, _ -> },
    val dismissMedia: (String, Long) -> Boolean = { _, _ -> false },
    val dismissNotification: (String, Long) -> Boolean = { _, _ -> false },
    val dismissAllNotifications: (String) -> Boolean = { false },
    val openNotification: (String, Long) -> Boolean = { _, _ -> false },
    val performNotificationAction: (String, Long, String, String?, Boolean) -> NotificationActionResult =
        { _, _, _, _, _ -> NotificationActionResult.Unavailable },
    val requestWeatherAccess: () -> Unit = {},
    val requestCalendarAccess: () -> Unit = {},
    val addWidget: () -> Unit = {},
    val configureWidget: () -> Unit = {},
    val removeWidget: () -> Unit = {},
    val moveWidget: () -> Unit = {},
    val refreshWeather: () -> Unit = {},
    val openWeatherApp: () -> Unit = {},
    val openBreezyWeather: () -> Unit = {},
    val installBreezyWeather: () -> Unit = {},
    val refreshWeatherIfNeeded: () -> Unit = {},
)
