package de.focus_shift.jollyday.core.configuration;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Properties;
import java.util.concurrent.atomic.AtomicInteger;

import static de.focus_shift.jollyday.core.configuration.ProviderClassesConfigurationProvider.CONFIG_PROVIDERS_PROPERTY;
import static org.assertj.core.api.Assertions.assertThat;

class ProviderClassesConfigurationProviderTest {

  private ProviderClassesConfigurationProvider sut;

  @BeforeEach
  void setUp() {
    sut = new ProviderClassesConfigurationProvider();
  }

  @ParameterizedTest
  @CsvSource(value = {
    "de.focus_shift.jollyday.core.configuration.ProviderClassesConfigurationProviderTest$TestProvider:value",
    "de.focus_shift.jollyday.core.configuration.ProviderClassesConfigurationProviderTest$TestProvider,de.focus_shift.jollyday.core.configuration.ProviderClassesConfigurationProviderTest$SecondTestProvider:second-value",
    "de.focus_shift.jollyday.core.configuration.ProviderClassesConfigurationProviderTest$TestProvider,java.lang.String:value",
  }, delimiter = ':')
  void ensuresToOverridePropertiesAndIgnoreExceptions(final String classList, final String propertyValue) {
    System.setProperty(CONFIG_PROVIDERS_PROPERTY, classList);

    final Properties properties = sut.getProperties();
    assertThat(properties.getProperty("key")).isEqualTo(propertyValue);

    System.clearProperty(CONFIG_PROVIDERS_PROPERTY);
  }

  @Test
  void ensuresToCreateTheProvidersOnlyOnceButAskThemOnEveryCall() {
    CountingProvider.created.set(0);
    CountingProvider.asked.set(0);
    System.setProperty(CONFIG_PROVIDERS_PROPERTY, CountingProvider.class.getName());

    sut.getProperties();
    sut.getProperties();

    assertThat(CountingProvider.created).hasValue(1);
    assertThat(CountingProvider.asked).hasValue(2);

    System.clearProperty(CONFIG_PROVIDERS_PROPERTY);
    assertThat(sut.getProperties()).isEmpty();
  }

  @Test
  void ensuresToDoNothingIfConfigProvidersPropertyIsNotSet() {
    System.clearProperty(CONFIG_PROVIDERS_PROPERTY);

    final Properties properties = sut.getProperties();
    assertThat(properties).isEmpty();
  }

  @Test
  void ensuresCorrectConfigProvidersPropertyKey() {
    assertThat(CONFIG_PROVIDERS_PROPERTY).isEqualTo("de.focus_shift.jollyday.config.providers");
  }

  static class TestProvider implements ConfigurationProvider {

    private final Properties properties = new Properties();

    TestProvider() {
      properties.setProperty("key", "value");
    }

    @Override
    public @NonNull Properties getProperties() {
      return properties;
    }
  }

  static class SecondTestProvider implements ConfigurationProvider {

    private final Properties properties = new Properties();

    SecondTestProvider() {
      properties.setProperty("key", "second-value");
    }

    @Override
    public @NonNull Properties getProperties() {
      return properties;
    }
  }

  static class CountingProvider implements ConfigurationProvider {

    static final AtomicInteger created = new AtomicInteger();
    static final AtomicInteger asked = new AtomicInteger();

    CountingProvider() {
      created.incrementAndGet();
    }

    @Override
    public @NonNull Properties getProperties() {
      asked.incrementAndGet();
      return new Properties();
    }
  }
}
