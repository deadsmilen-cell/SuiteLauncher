package com.cl0udly.suite.launcher

import com.cl0udly.suite.launcher.data.FolderPlacement
import com.cl0udly.suite.launcher.data.LauncherFolder
import com.cl0udly.suite.launcher.data.PopupItem
import com.cl0udly.suite.launcher.ui.settings.groupPickerExcludedIds
import org.junit.Assert.*
import org.junit.Test

class AppGroupPickerTest {
    private fun folder(id: String, vararg members: String) = LauncherFolder(id, id, members.toList(), FolderPlacement.None)

    @Test fun excludesSelfAndTransitiveAncestorsButNotOtherFolders() {
        val folders = listOf(folder("self"), folder("parent", "folder:self"), folder("grandparent", "folder:parent"), folder("other"))
        assertEquals(setOf("self", "parent", "grandparent"), groupPickerExcludedIds("folder:self", folders, emptyMap()))
    }

    @Test fun usesEditedPopupMembershipInsteadOfOldFolderDefaults() {
        val folders = listOf(folder("self"), folder("old-parent", "folder:self"), folder("new-parent"))
        val popups = mapOf("folder:old-parent" to emptyList(), "folder:new-parent" to listOf(PopupItem("folder:self")))
        assertEquals(setOf("self", "new-parent"), groupPickerExcludedIds("folder:self", folders, popups))
    }

    @Test fun appAndWidgetEditorsCanPickAnyUserFolder() {
        val folders = listOf(folder("one", "test.app/Main"), folder("two"))
        assertTrue(groupPickerExcludedIds("test.app/Main", folders, emptyMap()).isEmpty())
        assertTrue(groupPickerExcludedIds("com.cl0udly.suite.launcher/widget-screen", folders, emptyMap()).isEmpty())
    }
}
