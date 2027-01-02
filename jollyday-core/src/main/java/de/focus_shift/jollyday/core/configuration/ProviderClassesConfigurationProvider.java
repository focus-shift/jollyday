package de.focus_shift.jollyday.core.configuration;

import de.focus_shift.jollyday.core.util.ClassLoadingUtil;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;

import static java.util.Arrays.stream;
import static java.util.function.Predicate.not;

class ProviderClassesConfigurationProvider implements ConfigurationProvider {

  /**
   * System property to define a comma separated list of custom
   * {@link ConfigurationProvider} implementations to use for jollyday
   * configuration.
   */
  static final String CONFIG_PROVIDERS_PROPERTY = "de.focus_shift.jollyday.config.providers";

  private static final Logger LOG = LoggerFactory.getLogger(ProviderClassesConfigurationProvider.class);

  private @Nullable String loadedProviderClassNames;
  private List<ConfigurationProvider> providers = List.of();

  ProviderClassesConfigurationProvider() {
    // ok
  }

  /**
   * Returns the properties of the provider classes listed in the system property
   * 'de.focus_shift.jollyday.config.providers'. The providers are created again only
   * when the system property changes, but asked for their properties on every call.
   */
  @Override
  public @NonNull Properties getProperties() {
    final Properties properties = new Properties();
    for (final ConfigurationProvider provider : currentProviders()) {
      try {
        properties.putAll(provider.getProperties());
      } catch (Exception e) {
        LOG.warn("Cannot load configuration from provider class '{}'. {} ({}).", provider.getClass().getName(), e.getClass().getSimpleName(), e.getMessage());
      }
    }
    return properties;
  }

  // Only the swap is locked, so slow providers do not make other threads wait.
  private synchronized @NonNull List<ConfigurationProvider> currentProviders() {
    final String providerClassNames = System.getProperty(CONFIG_PROVIDERS_PROPERTY);
    if (!Objects.equals(providerClassNames, loadedProviderClassNames)) {
      providers = createProviders(providerClassNames);
      loadedProviderClassNames = providerClassNames;
    }
    return providers;
  }

  private static @NonNull List<ConfigurationProvider> createProviders(@Nullable final String providerClassNames) {
    if (providerClassNames == null) {
      return List.of();
    }
    return stream(providerClassNames.split(","))
      .filter(not(String::isEmpty))
      .map(String::trim)
      .map(ProviderClassesConfigurationProvider::createProvider)
      .flatMap(Optional::stream)
      .toList();
  }

  private static @NonNull Optional<ConfigurationProvider> createProvider(@NonNull final String providerClassName) {
    try {
      final Class<?> providerClass = Class.forName(providerClassName, true, ClassLoadingUtil.getClassloader());
      return Optional.of((ConfigurationProvider) providerClass.getDeclaredConstructor().newInstance());
    } catch (Exception e) {
      LOG.warn("Cannot load configuration from provider class '{}'. {} ({}).", providerClassName, e.getClass().getSimpleName(), e.getMessage());
      return Optional.empty();
    }
  }
}
