package com.aurora.filemanager

import android.Manifest
import android.content.pm.PackageManager
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.aurora.filemanager.util.AppIconManager
import com.aurora.filemanager.util.AppIconPreset
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented test verifying package identity, strict privacy guarantees
 * (confirming that `android.permission.INTERNET` is NOT requested in the merged manifest),
 * and that all custom app icon activity-alias components resolve in PackageManager.
 */
@RunWith(AndroidJUnit4::class)
class AuroraAppInstrumentedTest {

    @Test
    fun verifyPackageAndNoInternetPermission() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertTrue(appContext.packageName.startsWith("com.aurora.filemanager"))

        val pkgInfo = appContext.packageManager.getPackageInfo(
            appContext.packageName,
            PackageManager.GET_PERMISSIONS
        )
        val requestedPermissions = pkgInfo.requestedPermissions?.toSet() ?: emptySet()
        assertFalse(
            "Privacy violation: INTERNET permission must never be present",
            Manifest.permission.INTERNET in requestedPermissions
        )
    }

    @Test
    fun verifyAllCustomAppIconAliasesResolve() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        val pm = appContext.packageManager
        for (preset in AppIconPreset.entries) {
            val component = AppIconManager.componentNameFor(appContext.packageName, preset)
            val info = pm.getActivityInfo(component, PackageManager.MATCH_DISABLED_COMPONENTS)
            assertNotNull("Missing activity-alias for ${preset.displayName}", info)
        }
    }

    private fun assertTrue(condition: Boolean) {
        org.junit.Assert.assertTrue(condition)
    }
}
