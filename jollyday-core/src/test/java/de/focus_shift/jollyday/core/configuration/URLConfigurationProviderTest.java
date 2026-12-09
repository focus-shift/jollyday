package de.focus_shift.jollyday.core.configuration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import static de.focus_shift.jollyday.core.configuration.URLConfigurationProvider.CONFIG_URLS_PROPERTY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class URLConfigurationProviderTest {

  private URLConfigurationProvider sut;

  @BeforeEach
  void setUp() {
    sut = new URLConfigurationProvider();
  }

  @Test
  void ensuresToDoNothingIfConfigProvidersPropertyIsNotSet() {
    System.clearProperty(CONFIG_URLS_PROPERTY);

    final Properties properties = sut.getProperties();
    assertThat(properties).isEmpty();
  }

  @Test
  void testPutConfigurationWithPropertySetEmpty() {
    System.setProperty(CONFIG_URLS_PROPERTY, "");
    final Properties props = sut.getProperties();
    assertThat(props).isEmpty();
    System.clearProperty(CONFIG_URLS_PROPERTY);
  }

  @Test
  void testPutConfigurationWithPropertyWithIllegalURL() {
    System.setProperty(CONFIG_URLS_PROPERTY, "TestIllegalData");
    final Properties props = sut.getProperties();
    assertThat(props).isEmpty();
    System.clearProperty(CONFIG_URLS_PROPERTY);
  }

  @Test
  void ensuresThatCorrectUrlSyntaxWithNotAvailablePropertiesThrowsIllegalStateException() {
    System.setProperty(CONFIG_URLS_PROPERTY, "file:./src/test/resources/NotAvailable.properties");
    assertThrows(IllegalStateException.class, () -> sut.getProperties());
    System.clearProperty(CONFIG_URLS_PROPERTY);
  }

  @Test
  void testPutConfigurationWithPropertyWithCorrectURL() {
    System.setProperty(CONFIG_URLS_PROPERTY, "file:./src/test/resources/URLConfigurationProviderTest.properties");
    final Properties props = sut.getProperties();
    assertThat(props.getProperty("manager.impl.url")).isEqualTo("UrlConfigurationProviderOverloaded.url");
    assertThat(props.getProperty("manager.impl")).isEqualTo("UrlConfigurationProviderOverloaded");
    System.clearProperty(CONFIG_URLS_PROPERTY);
  }

  @Test
  void ensuresToReadTheUrlsAgainOnlyWhenThePropertyChanges(@TempDir final Path tempDir) throws IOException {
    final Path first = Files.writeString(tempDir.resolve("first.properties"), "manager.impl=First");
    final Path second = Files.writeString(tempDir.resolve("second.properties"), "manager.impl=Second");

    System.setProperty(CONFIG_URLS_PROPERTY, first.toUri().toString());
    assertThat(sut.getProperties().getProperty("manager.impl")).isEqualTo("First");

    Files.delete(first);
    assertThat(sut.getProperties().getProperty("manager.impl")).isEqualTo("First");

    System.setProperty(CONFIG_URLS_PROPERTY, second.toUri().toString());
    assertThat(sut.getProperties().getProperty("manager.impl")).isEqualTo("Second");

    System.clearProperty(CONFIG_URLS_PROPERTY);
    assertThat(sut.getProperties()).isEmpty();
  }

  @Test
  void ensuresToReadTheUrlsAgainAfterAFailedRead(@TempDir final Path tempDir) throws IOException {
    final Path file = tempDir.resolve("later.properties");

    System.setProperty(CONFIG_URLS_PROPERTY, file.toUri().toString());
    assertThrows(IllegalStateException.class, () -> sut.getProperties());

    Files.writeString(file, "manager.impl=Later");
    assertThat(sut.getProperties().getProperty("manager.impl")).isEqualTo("Later");

    System.clearProperty(CONFIG_URLS_PROPERTY);
  }
}
