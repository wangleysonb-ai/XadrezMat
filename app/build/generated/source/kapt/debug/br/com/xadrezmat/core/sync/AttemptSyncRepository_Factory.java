package br.com.xadrezmat.core.sync;

import br.com.xadrezmat.core.database.XadrezMatDatabase;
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
public final class AttemptSyncRepository_Factory implements Factory<AttemptSyncRepository> {
  private final Provider<XadrezMatDatabase> databaseProvider;

  public AttemptSyncRepository_Factory(Provider<XadrezMatDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public AttemptSyncRepository get() {
    return newInstance(databaseProvider.get());
  }

  public static AttemptSyncRepository_Factory create(Provider<XadrezMatDatabase> databaseProvider) {
    return new AttemptSyncRepository_Factory(databaseProvider);
  }

  public static AttemptSyncRepository newInstance(XadrezMatDatabase database) {
    return new AttemptSyncRepository(database);
  }
}
