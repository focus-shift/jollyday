package de.focus_shift.jollyday.core.calendar;

import org.jspecify.annotations.NonNull;

import java.time.DateTimeException;
import java.time.LocalDate;

/**
 * A date in the Hebrew calendar.
 * <p>
 * Instances are always valid: the constructor rejects a month the year doesn't have ({@link HebrewMonth#ADAR_II}
 * in a common year) and a day beyond the end of the month.
 *
 * @param year  the Hebrew year (anno mundi), 1 or later; e.g. 5786 began in September 2025
 * @param month the month
 * @param day   the day of the month, starting at 1
 */
public record HebrewDate(int year, @NonNull HebrewMonth month, int day) {

  public HebrewDate {
    if (year < HebrewCalendar.MIN_YEAR || year > HebrewCalendar.MAX_YEAR) {
      throw new DateTimeException("Hebrew year out of range: " + year);
    }
    if (month == null) {
      throw new DateTimeException("Hebrew month must not be null");
    }
    if (month == HebrewMonth.ADAR_II && !HebrewCalendar.isLeapYear(year)) {
      throw new DateTimeException("Adar II does not exist in the common year " + year);
    }
    if (day < 1 || day > HebrewCalendar.lengthOfMonth(year, month)) {
      throw new DateTimeException("Invalid day " + day + " for " + month + " " + year);
    }
  }

  /**
   * @param date a gregorian date
   * @return the same day in the Hebrew calendar
   */
  public static @NonNull HebrewDate from(@NonNull final LocalDate date) {
    return HebrewCalendar.toHebrew(date);
  }

  /**
   * @return the same day in the gregorian calendar
   */
  public @NonNull LocalDate toLocalDate() {
    return HebrewCalendar.toGregorian(this);
  }
}
