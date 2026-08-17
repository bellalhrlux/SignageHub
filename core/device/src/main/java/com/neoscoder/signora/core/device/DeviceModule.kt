package com.neoscoder.signora.core.device

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DeviceModule {
    @Binds
    @Singleton
    abstract fun bindDeviceInfoProvider(impl: AndroidDeviceInfoProvider): DeviceInfoProvider

    @Binds
    @Singleton
    abstract fun bindKioskManager(impl: AndroidKioskManager): KioskManager

    @Binds
    abstract fun bindBootManager(impl: AndroidBootManager): BootManager

    @Binds
    @Singleton
    abstract fun bindDeviceHealthManager(impl: AndroidDeviceHealthManager): DeviceHealthManager

    @Binds
    @Singleton
    abstract fun bindAppRestartManager(impl: AndroidAppRestartManager): AppRestartManager
}
