package com.neoscoder.signora.core.security

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class SecurityModule {
    @Binds
    @Singleton
    abstract fun bindSecureStorage(impl: KeystoreSecureStorage): SecureStorage

    @Binds
    @Singleton
    abstract fun bindDeviceIdentityStore(impl: SecureDeviceIdentityStore): DeviceIdentityStore
}
