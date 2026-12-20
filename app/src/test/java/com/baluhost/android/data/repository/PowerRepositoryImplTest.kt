package com.baluhost.android.data.repository

import com.baluhost.android.data.local.datastore.PreferencesManager
import com.baluhost.android.data.network.FritzBoxTR064Client
import com.baluhost.android.data.remote.api.SleepApi
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertSame
import org.junit.Test

class PowerRepositoryImplTest {

    private val sleepApi = mockk<SleepApi>()
    private val fritzBoxClient = mockk<FritzBoxTR064Client>()
    private val preferencesManager = mockk<PreferencesManager>()
    private val repository = PowerRepositoryImpl(sleepApi, fritzBoxClient, preferencesManager)

    private val cancellation = CancellationException("cancelled")

    @Test
    fun `sendSoftSleep rethrows CancellationException`() = runTest {
        coEvery { sleepApi.sendSoftSleep() } throws cancellation

        val thrown = runCatching { repository.sendSoftSleep() }.exceptionOrNull()

        assertSame(cancellation, thrown)
    }

    @Test
    fun `sendSuspend rethrows CancellationException`() = runTest {
        coEvery { sleepApi.sendSuspend() } throws cancellation

        val thrown = runCatching { repository.sendSuspend() }.exceptionOrNull()

        assertSame(cancellation, thrown)
    }

    @Test
    fun `sendWake rethrows CancellationException`() = runTest {
        coEvery { sleepApi.sendWake() } throws cancellation

        val thrown = runCatching { repository.sendWake() }.exceptionOrNull()

        assertSame(cancellation, thrown)
    }

    @Test
    fun `getMyPermissions rethrows CancellationException`() = runTest {
        coEvery { sleepApi.getMyPermissions() } throws cancellation

        val thrown = runCatching { repository.getMyPermissions() }.exceptionOrNull()

        assertSame(cancellation, thrown)
    }

    @Test
    fun `sendWol rethrows CancellationException from preferences`() = runTest {
        every { preferencesManager.getFritzBoxHost() } returns flow { throw cancellation }

        val thrown = runCatching { repository.sendWol() }.exceptionOrNull()

        assertSame(cancellation, thrown)
    }

    @Test
    fun `checkNasStatus rethrows CancellationException from preferences`() = runTest {
        every { preferencesManager.getFritzBoxMacAddress() } returns flow { throw cancellation }

        val thrown = runCatching { repository.checkNasStatus() }.exceptionOrNull()

        assertSame(cancellation, thrown)
    }
}
