package br.com.xadrezmat.feature.school;

import br.com.xadrezmat.core.database.SchoolDao;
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
public final class SchoolViewModel_Factory implements Factory<SchoolViewModel> {
  private final Provider<SchoolDao> daoProvider;

  public SchoolViewModel_Factory(Provider<SchoolDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public SchoolViewModel get() {
    return newInstance(daoProvider.get());
  }

  public static SchoolViewModel_Factory create(Provider<SchoolDao> daoProvider) {
    return new SchoolViewModel_Factory(daoProvider);
  }

  public static SchoolViewModel newInstance(SchoolDao dao) {
    return new SchoolViewModel(dao);
  }
}
