package br.com.xadrezmat.core.di;

import br.com.xadrezmat.core.database.MathDao;
import br.com.xadrezmat.core.database.XadrezMatDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideMathDaoFactory implements Factory<MathDao> {
  private final Provider<XadrezMatDatabase> databaseProvider;

  public DatabaseModule_ProvideMathDaoFactory(Provider<XadrezMatDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public MathDao get() {
    return provideMathDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideMathDaoFactory create(
      Provider<XadrezMatDatabase> databaseProvider) {
    return new DatabaseModule_ProvideMathDaoFactory(databaseProvider);
  }

  public static MathDao provideMathDao(XadrezMatDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideMathDao(database));
  }
}
