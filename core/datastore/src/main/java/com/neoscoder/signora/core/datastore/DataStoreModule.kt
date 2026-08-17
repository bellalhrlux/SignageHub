package com.neoscoder.signora.core.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

private const val PREFERENCES_NAME = "signora_preferences"

private val Context.signoraDataStore: DataStore<Preferences> by preferencesDataStore(
    name = PREFERENCES_NAME,
)

/**
 * Lightweight configuration store: onboarding state, feature flags, app
 * preferences. NOT the main content database — that's Room (core:database).
 */
@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {
    @Provides
    @Singleton
    fun providePreferencesDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        context.signoraDataStore
}
