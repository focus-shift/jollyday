package de.focus_shift.jollyday.core.spi;

import org.jspecify.annotations.NonNull;

import java.time.DayOfWeek;
import java.time.Month;

/**
 * Represents the configuration of a holiday that has a fixed weekday in a month based on its occurrence that can be
 *
 * <ul>
 *   <li>Movable</li>
 *   <li>Limited</li>
 *   <li>Described</li>
 * </ul>
 * <p>
 * Example: The first Saturday in January.
 * <p>
 * The {@link de.focus_shift.jollyday.core.parser.impl.FixedWeekdayInMonthParser} is used.
 */
public interface FixedWeekdayInMonthHolidayConfiguration extends Described, Limited, Movable {

  /**
   * Describes the day of the week, like Monday, Tuesday, ...
   *
   * @return the weekday on which the holiday occurs
   */
  @NonNull DayOfWeek weekday();

  /**
   * Describes the month in which the holiday will occur.
   *
   * @return the month in which the holiday occurs
   */
  @NonNull Month month();

  /**
   * Describes on which weekday the holiday occurs, like the first or second
   *
   * @return the occurrence
   */
  @NonNull Occurrence which();

  /**
   * Describes whether the holiday takes place one week later if it would fall in Holy Week, from Palm Sunday to Holy
   * Saturday of the Gregorian Easter.
   *
   * @return true if the holiday is not held in Holy Week
   */
  default boolean skipHolyWeek() {
    return false;
  }

}
