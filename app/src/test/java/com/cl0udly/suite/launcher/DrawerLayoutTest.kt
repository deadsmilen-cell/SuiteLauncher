package com.cl0udly.suite.launcher

import com.cl0udly.suite.launcher.data.FolderPlacement
import com.cl0udly.suite.launcher.data.LauncherFolder
import com.cl0udly.suite.launcher.data.PrivateSpaceFolderId
import com.cl0udly.suite.launcher.data.RecentlyInstalledFolderId
import com.cl0udly.suite.launcher.data.WidgetStackStyle
import com.cl0udly.suite.launcher.data.WorkProfileFolderId
import com.cl0udly.suite.launcher.ui.drawer.AppListModel
import com.cl0udly.suite.launcher.ui.drawer.DrawerItem
import com.cl0udly.suite.launcher.ui.drawer.FolderSection
import com.cl0udly.suite.launcher.ui.drawer.GraceSection
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DrawerLayoutTest {
    private fun folder(id: String) = LauncherFolder(id, id, emptyList(), FolderPlacement.AppList)

    @Test fun singleAndPairedRowsHaveDistinctHeadingTargetsButKeepTheSameOrder() {
        val folders = listOf(folder("first"), folder("second"), folder("third"))
        val model = AppListModel(emptyList(), folders, recentlyInstalledFolder = folder(RecentlyInstalledFolderId))
        val paired = model.rows(dualColumn = true)
        assertEquals(model.items, model.rows(false).map { it.first })
        assertEquals(model.items, paired.flatMap { listOfNotNull(it.first, it.second) })
        assertEquals(DrawerItem.Header(FolderSection), paired.first().first)
        assertNull(paired.first().second)
        assertEquals(DrawerItem.Folder(folders[0]), paired[1].first)
        assertEquals(DrawerItem.Folder(folders[1]), paired[1].second)
        assertNull(paired[2].second)
        assertEquals(4, model.indexOfSection(GraceSection))
        assertEquals(3, model.indexOfSection(GraceSection, dualColumn = true))
        model.letters.forEach { letter ->
            assertEquals(DrawerItem.Header(letter), paired[model.indexOfSection(letter, true)].first)
        }
    }

    @Test fun stacksAndProfileRowsBreakRunsAndNeverSwallowAnAdjacentEntry() {
        val folders = listOf(
            folder("a"), folder("stack").copy(isAppStack = true), folder("b"),
            folder("widgets").copy(widgetStack = WidgetStackStyle()), folder("c"),
        )
        val model = AppListModel(emptyList(), folders, workFolder = folder(WorkProfileFolderId),
            workExpanded = true, privateFolder = folder(PrivateSpaceFolderId), privateExpanded = true)
        val rows = model.rows(dualColumn = true)
        assertEquals(model.items, rows.map { it.first })
        rows.forEach { assertNull(it.second) }
        assertEquals(DrawerItem.WorkStatus, rows[7].first)
        assertEquals(DrawerItem.PrivateStatus, rows.last().first)
    }
}
