package com.follow.clash.packages

import android.Manifest
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PackageResolverTest {
    @Test
    fun `lists the framework and regular apps but not itself`() {
        val appPackageName = "com.example.flclash"
        assertTrue(PackageResolver.shouldIncludePackage("android", appPackageName))
        assertTrue(PackageResolver.shouldIncludePackage("com.example.chat", appPackageName))
        assertFalse(PackageResolver.shouldIncludePackage(appPackageName, appPackageName))
    }

    @Test
    fun `core system UIDs do not need to declare internet permission`() {
        for (uid in listOf(1000, 2000)) {
            assertTrue(PackageResolver.hasInternetAccess(null, uid))
            assertTrue(PackageResolver.hasInternetAccess(emptyArray(), uid))
        }
    }

    @Test
    fun `application UIDs need to declare internet permission`() {
        for (uid in listOf(10000, 10234)) {
            assertFalse(PackageResolver.hasInternetAccess(null, uid))
            assertFalse(PackageResolver.hasInternetAccess(emptyArray(), uid))
            assertTrue(PackageResolver.hasInternetAccess(arrayOf(Manifest.permission.INTERNET), uid))
        }
    }

    @Test
    fun `an unknown UID does not bypass the permission check`() {
        assertFalse(PackageResolver.hasInternetAccess(null, null))
    }
}
