package br.com.xadrezmat.feature.reports;

import br.com.xadrezmat.core.database.MathDao;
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
public final class ReportsViewModel_Factory implements Factory<ReportsViewModel> {
  private final Provider<SchoolDao> schoolDaoProvider;

  private final Provider<MathDao> mathDaoProvider;

  public ReportsViewModel_Factory(Provider<SchoolDao> schoolDaoProvider,
      Provider<MathDao> mathDaoProvider) {
    this.schoolDaoProvider = schoolDaoProvider;
    this.mathDaoProvider = mathDaoProvider;
  }

  @Override
  public ReportsViewModel get() {
    return newInstance(schoolDaoProvider.get(), mathDaoProvider.get());
  }

  public static ReportsViewModel_Factory create(Provider<SchoolDao> schoolDaoProvider,
      Provider<MathDao> mathDaoProvider) {
    return new ReportsViewModel_Factory(schoolDaoProvider, mathDaoProvider);
  }

  public static ReportsViewModel newInstance(SchoolDao schoolDao, MathDao mathDao) {
    return new ReportsViewModel(schoolDao, mathDao);
  }
}
