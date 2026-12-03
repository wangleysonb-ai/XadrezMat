package br.com.xadrezmat.feature.sync;

import br.com.xadrezmat.core.sync.AttemptSyncRepository;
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
public final class SyncViewModel_Factory implements Factory<SyncViewModel> {
  private final Provider<AttemptSyncRepository> repoProvider;

  public SyncViewModel_Factory(Provider<AttemptSyncRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public SyncViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static SyncViewModel_Factory create(Provider<AttemptSyncRepository> repoProvider) {
    return new SyncViewModel_Factory(repoProvider);
  }

  public static SyncViewModel newInstance(AttemptSyncRepository repo) {
    return new SyncViewModel(repo);
  }
}
