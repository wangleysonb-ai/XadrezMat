package br.com.xadrezmat.feature.math;

import br.com.xadrezmat.core.database.MathDao;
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
public final class MathViewModel_Factory implements Factory<MathViewModel> {
  private final Provider<MathDao> daoProvider;

  public MathViewModel_Factory(Provider<MathDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public MathViewModel get() {
    return newInstance(daoProvider.get());
  }

  public static MathViewModel_Factory create(Provider<MathDao> daoProvider) {
    return new MathViewModel_Factory(daoProvider);
  }

  public static MathViewModel newInstance(MathDao dao) {
    return new MathViewModel(dao);
  }
}
