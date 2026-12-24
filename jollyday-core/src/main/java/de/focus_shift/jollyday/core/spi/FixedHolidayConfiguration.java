package de.focus_shift.jollyday.core.spi;

import org.jspecify.annotations.NonNull;

import java.time.MonthDay;

/**
 * Represents the configuration of a holiday that can be
 *
 * <ul>
 *   <li>Movable</li>
 *   <li>Limited</li>
 *   <li>Described</li>
 * </ul>
 * <p>
 * and occurs on the same day and month on every year.
 * <p>
 * Example: A holiday on the first January, like New Year.
 * <p>
 * The {@link de.focus_shift.jollyday.core.parser.impl.FixedParser} is used.
 */
public interface FixedHolidayConfiguration extends Described, Movable, Limited {

  /**
   * Contains the information on which day and month this holiday occurs.
   *
   * @return month and day on which this holiday will occur
   */
  @NonNull MonthDay day();

  /**
   * Whether this holiday replaces the holidays with the same description properties key that are inherited from the
   * parent configurations. This is used by subdivisions that observe a nationwide holiday differently.
   * <p>
   * A default method, so that implementations outside this library keep compiling.
   *
   * @return true if the inherited holidays are replaced by this one
   */
  default boolean replacesInherited() {
    return false;
  }

}
