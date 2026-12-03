package br.com.xadrezmat.core.di;

import br.com.xadrezmat.core.database.SchoolDao;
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
public final class DatabaseModule_ProvideSchoolDaoFactory implements Factory<SchoolDao> {
  private final Provider<XadrezMatDatabase> databaseProvider;

  public DatabaseModule_ProvideSchoolDaoFactory(Provider<XadrezMatDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public SchoolDao get() {
    return provideSchoolDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideSchoolDaoFactory create(
      Provider<XadrezMatDatabase> databaseProvider) {
    return new DatabaseModule_ProvideSchoolDaoFactory(databaseProvider);
  }

  public static SchoolDao provideSchoolDao(XadrezMatDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideSchoolDao(database));
  }
}
