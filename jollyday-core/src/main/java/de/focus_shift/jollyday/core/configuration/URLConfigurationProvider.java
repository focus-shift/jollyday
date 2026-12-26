package de.focus_shift.jollyday.core.configuration;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Objects;
import java.util.Properties;

import static java.util.Arrays.stream;
import static java.util.function.Predicate.not;

/**
 * An {@link ConfigurationProvider} implementation which reads a list of URLs
 * provided by the system property 'config.urls' in order they are
 * provided into a {@link Properties} instance.
 */
class URLConfigurationProvider implements ConfigurationProvider {

  /**
   * System property to define URLs to overriding jollyday configuration files.
   */
  static final String CONFIG_URLS_PROPERTY = "de.focus_shift.jollyday.config.urls";

  private static final Logger LOG = LoggerFactory.getLogger(URLConfigurationProvider.class);

  private @Nullable String loadedConfigURLs;
  private Properties loadedProperties = new Properties();

  URLConfigurationProvider() {
    // ok
  }

  /**
   * Returns the properties by reading from the URLs provided by the system
   * property 'config.urls'. The URLs are read again only when the system property changes.
   */
  @Override
  public synchronized @NonNull Properties getProperties() {
    final String configURLs = System.getProperty(CONFIG_URLS_PROPERTY);
    if (!Objects.equals(configURLs, loadedConfigURLs)) {
      loadedProperties = readProperties(configURLs);
      loadedConfigURLs = configURLs;
    }
    return loadedProperties;
  }

  private @NonNull Properties readProperties(@Nullable final String configURLs) {
    final Properties properties = new Properties();
    if (configURLs != null) {
      stream(configURLs.split(","))
        .filter(not(String::isEmpty))
        .map(String::trim)
        .map(this::createUrl)
        .filter(Objects::nonNull)
        .forEach(url -> readPropertiesFromURL(properties, url));
    }

    return properties;
  }

  private void readPropertiesFromURL(@NonNull final Properties properties, @NonNull final URL url) {
    try (final InputStream inputStream = url.openStream()) {
      properties.load(inputStream);
    } catch (IOException e) {
      throw new IllegalStateException("Could not load property from '" + url + "'.", e);
    }
  }

  private URL createUrl(@NonNull final String stringUrl) {
    URL url = null;
    try {
      url = new URL(stringUrl);
    } catch (MalformedURLException e) {
      LOG.warn("Cannot read configuration from '{}' with message '{}'.", stringUrl, e.getMessage());
    }
    return url;
  }
}
