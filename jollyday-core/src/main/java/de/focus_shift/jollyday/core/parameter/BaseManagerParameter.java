package de.focus_shift.jollyday.core.parameter;

import de.focus_shift.jollyday.core.ManagerParameter;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

public abstract class BaseManagerParameter implements ManagerParameter {

  // never changed in place but replaced by a changed copy, so readers on other threads never see a half-merged state
  // and concurrent writes do not get lost
  private final AtomicReference<Properties> properties = new AtomicReference<>(new Properties());

  BaseManagerParameter(@Nullable final Properties properties) {
    if (properties != null) {
      this.properties.get().putAll(properties);
    }
  }

  @Override
  public void mergeProperties(@Nullable final Properties properties) {
    if (properties != null) {
      this.properties.updateAndGet(current -> {
        final Properties merged = new Properties();
        merged.putAll(properties);
        merged.putAll(current);
        return merged;
      });
    }
  }

  /**
   * The properties in a stable order, so that managers created with different properties are cached separately.
   * <p>
   * The characters {@code \ = , { }} in names and values are escaped with a backslash. Otherwise, different properties
   * could result in the same key, e.g. one value {@code "1, b=2"} and two properties with the values {@code "1"} and {@code "2"}.
   *
   * @return the sorted properties as string
   */
  protected @NonNull String propertiesCacheKey() {
    final TreeMap<String, String> sorted = new TreeMap<>();
    for (final Map.Entry<Object, Object> entry : properties.get().entrySet()) {
      sorted.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
    }
    return sorted.entrySet().stream()
      .map(entry -> escapeCacheKeyPart(entry.getKey()) + "=" + escapeCacheKeyPart(entry.getValue()))
      .collect(Collectors.joining(", ", "{", "}"));
  }

  private static String escapeCacheKeyPart(final String value) {
    final StringBuilder sb = new StringBuilder(value.length());
    for (int i = 0; i < value.length(); i++) {
      final char c = value.charAt(i);
      switch (c) {
        case '\\', '=', ',', '{', '}' -> sb.append('\\').append(c);
        default -> sb.append(c);
      }
    }
    return sb.toString();
  }

  @Override
  public @NonNull Optional<String> getProperty(@NonNull String key) {
    return Optional.ofNullable(properties.get().getProperty(key));
  }

  @Override
  public void setProperty(@NonNull String key, @NonNull String value) {
    this.properties.updateAndGet(current -> {
      final Properties changed = new Properties();
      changed.putAll(current);
      changed.setProperty(key, value);
      return changed;
    });
  }

  @Override
  public @NonNull String getManagerImplClassName() {
    final Optional<String> managerImplClass = getProperty(MANAGER_IMPL_CLASS_PREFIX);
    if (managerImplClass.isEmpty()) {
      throw new IllegalStateException("Missing configuration '" + MANAGER_IMPL_CLASS_PREFIX + "'. Cannot create manager.");
    }
    return managerImplClass.get();
  }

  @Override
  public @NonNull String getParserImplClassName(@NonNull final String className) {
    final Optional<String> parserImplClass = getProperty(PARSER_IMPL_PREFIX + className);
    if (parserImplClass.isEmpty()) {
      throw new IllegalStateException("Cannot create parsers. No parser implementation defined for key: " + PARSER_IMPL_PREFIX + className);
    }
    return parserImplClass.get();
  }

  @Override
  public @NonNull String getConfigurationServiceImplClassName() {
    final Optional<String> configurationServiceImplClass = getProperty(CONFIGURATION_SERVICE_IMPL);
    if (configurationServiceImplClass.isEmpty()) {
      throw new IllegalStateException("Missing configuration '" + CONFIGURATION_SERVICE_IMPL + "'. Cannot create configuration service.");
    }
    return configurationServiceImplClass.get();
  }
}
