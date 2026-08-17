package com.neoscoder.signora.feature.signage;

import com.neoscoder.signora.core.common.TimeProvider;
import com.neoscoder.signora.core.media.SignagePlayerManager;
import com.neoscoder.signora.core.model.repository.ContentRepository;
import com.neoscoder.signora.core.model.repository.PlaylistRepository;
import com.neoscoder.signora.core.model.repository.ScheduleRepository;
import com.neoscoder.signora.feature.signage.domain.ActivePlaylistResolver;
import com.neoscoder.signora.feature.signage.domain.PlayableItemsResolver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class SignageViewModel_Factory implements Factory<SignageViewModel> {
  private final Provider<ScheduleRepository> scheduleRepositoryProvider;

  private final Provider<PlaylistRepository> playlistRepositoryProvider;

  private final Provider<ContentRepository> contentRepositoryProvider;

  private final Provider<TimeProvider> timeProvider;

  private final Provider<ActivePlaylistResolver> activePlaylistResolverProvider;

  private final Provider<PlayableItemsResolver> playableItemsResolverProvider;

  private final Provider<SignagePlayerManager> signagePlayerManagerProvider;

  private SignageViewModel_Factory(Provider<ScheduleRepository> scheduleRepositoryProvider,
      Provider<PlaylistRepository> playlistRepositoryProvider,
      Provider<ContentRepository> contentRepositoryProvider, Provider<TimeProvider> timeProvider,
      Provider<ActivePlaylistResolver> activePlaylistResolverProvider,
      Provider<PlayableItemsResolver> playableItemsResolverProvider,
      Provider<SignagePlayerManager> signagePlayerManagerProvider) {
    this.scheduleRepositoryProvider = scheduleRepositoryProvider;
    this.playlistRepositoryProvider = playlistRepositoryProvider;
    this.contentRepositoryProvider = contentRepositoryProvider;
    this.timeProvider = timeProvider;
    this.activePlaylistResolverProvider = activePlaylistResolverProvider;
    this.playableItemsResolverProvider = playableItemsResolverProvider;
    this.signagePlayerManagerProvider = signagePlayerManagerProvider;
  }

  @Override
  public SignageViewModel get() {
    return newInstance(scheduleRepositoryProvider.get(), playlistRepositoryProvider.get(), contentRepositoryProvider.get(), timeProvider.get(), activePlaylistResolverProvider.get(), playableItemsResolverProvider.get(), signagePlayerManagerProvider.get());
  }

  public static SignageViewModel_Factory create(
      Provider<ScheduleRepository> scheduleRepositoryProvider,
      Provider<PlaylistRepository> playlistRepositoryProvider,
      Provider<ContentRepository> contentRepositoryProvider, Provider<TimeProvider> timeProvider,
      Provider<ActivePlaylistResolver> activePlaylistResolverProvider,
      Provider<PlayableItemsResolver> playableItemsResolverProvider,
      Provider<SignagePlayerManager> signagePlayerManagerProvider) {
    return new SignageViewModel_Factory(scheduleRepositoryProvider, playlistRepositoryProvider, contentRepositoryProvider, timeProvider, activePlaylistResolverProvider, playableItemsResolverProvider, signagePlayerManagerProvider);
  }

  public static SignageViewModel newInstance(ScheduleRepository scheduleRepository,
      PlaylistRepository playlistRepository, ContentRepository contentRepository,
      TimeProvider timeProvider, ActivePlaylistResolver activePlaylistResolver,
      PlayableItemsResolver playableItemsResolver, SignagePlayerManager signagePlayerManager) {
    return new SignageViewModel(scheduleRepository, playlistRepository, contentRepository, timeProvider, activePlaylistResolver, playableItemsResolver, signagePlayerManager);
  }
}
