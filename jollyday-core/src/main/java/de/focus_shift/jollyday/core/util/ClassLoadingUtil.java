package de.focus_shift.jollyday.core.util;


import org.jspecify.annotations.NonNull;

/**
 * <p>
 * ClassLoadingUtil class.
 * </p>
 */
public final class ClassLoadingUtil {

  private ClassLoadingUtil() {
    // ok
  }

  /**
   * Loads and initializes the class by class name with the classloader of jollyday.
   *
   * @param className a {@link java.lang.String} object.
   * @return a {@link java.lang.Class} object.
   * @throws java.lang.ClassNotFoundException if any.
   */
  public static @NonNull Class<?> loadClass(@NonNull final String className) throws ClassNotFoundException {
    return Class.forName(className, true, getClassloader());
  }

  /**
   * Returns the classloader.
   *
   * @return the current classloader
   * @see Class#getClassLoader()
   */
  public static @NonNull ClassLoader getClassloader() {
    return ClassLoadingUtil.class.getClassLoader();
  }
}
