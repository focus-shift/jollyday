package de.focus_shift.jollyday.core.calendar;

import org.jspecify.annotations.NonNull;

import java.time.DateTimeException;
import java.time.LocalDate;

import static de.focus_shift.jollyday.core.calendar.HebrewMonth.ADAR_II;

/**
 * Converts between the gregorian and the Hebrew calendar.
 * <p>
 * The JDK has no Hebrew chronology, so this implements the fixed (arithmetic) Hebrew calendar from its published
 * rules:
 * <ul>
 *   <li>A 19-year cycle of 12 common and 7 leap years; a leap year adds Adar II.</li>
 *   <li>Each year starts on 1 Tishrei, near the molad (the mean new moon) of Tishrei. Moladot are counted in
 *   "parts" (1/1080 of an hour) from the first one, Monday 5 hours and 204 parts, and are 29 days, 12 hours and
 *   793 parts apart.</li>
 *   <li>Four postponement rules (dehiyyot) move 1 Tishrei by a day or two, and the lengths of Cheshvan and Kislev
 *   absorb the difference, so a year has 353, 354 or 355 days (383, 384 or 385 in a leap year).</li>
 * </ul>
 * <p>
 * Conventions:
 * <ul>
 *   <li>A Hebrew day begins at sunset, but this class maps civil days, midnight to midnight: a Hebrew date
 *   corresponds to the {@link LocalDate} that holds its daytime. A holiday on 1 Tishrei begins on the evening
 *   before the returned date.</li>
 *   <li>{@link LocalDate} uses the proleptic gregorian calendar with astronomical year numbering. 1 Tishrei of year
 *   1 is {@code -3760-09-07} as a {@link LocalDate}, which is 7 October 3761 BCE in the proleptic Julian calendar.</li>
 *   <li>Supported years are {@value #MIN_YEAR} to {@value #MAX_YEAR}, from {@link #MIN_DATE} to {@link #MAX_DATE}.
 *   The Hebrew year is slightly longer on average than the gregorian one, so 1 Tishrei drifts through the gregorian
 *   year over that range: it is in September or October today, but in December by Hebrew year 20000.</li>
 * </ul>
 *
 * @see <a href="https://en.wikipedia.org/wiki/Hebrew_calendar">Hebrew calendar (Wikipedia), for the molad and the
 * rules of postponement</a>
 * @see "Reingold and Dershowitz, Calendrical Calculations: The Ultimate Edition (2018), chapter 8"
 */
public final class HebrewCalendar {

  public static final int MIN_YEAR = 1;
  public static final int MAX_YEAR = 100_000;

  private static final long PARTS_PER_HOUR = 1080;
  private static final long HOURS_PER_DAY = 24;
  /**
   * Hours are counted from 6 pm, the start of the day, so a molad at noon or later is at 18 hours or more.
   */
  private static final long MOLAD_ZAKEN_PARTS = 18 * PARTS_PER_HOUR;
  /**
   * Tuesday 9 hours 204 parts: a later molad in a common year would make the year 356 days long (GaTaRaD).
   */
  private static final long GATARAD_PARTS = 9 * PARTS_PER_HOUR + 204;
  /**
   * Monday 15 hours 589 parts: a later molad after a leap year would leave that year 382 days long (BeTUTaKPaT).
   */
  private static final long BETUTAKPAT_PARTS = 15 * PARTS_PER_HOUR + 589;
  private static final long SUNDAY = 0;
  private static final long MONDAY = 1;
  private static final long TUESDAY = 2;
  private static final long WEDNESDAY = 3;
  private static final long FRIDAY = 5;
  /**
   * Added to a {@link #newYearDayNumber day number} to get the epoch day. Day 1 is 1 Tishrei of year 1.
   */
  private static final long EPOCH_DAY_OFFSET = -2_092_591;

  /**
   * 1 Tishrei of {@value #MIN_YEAR}, the first supported date.
   */
  public static final LocalDate MIN_DATE = LocalDate.ofEpochDay(newYearEpochDay(MIN_YEAR));
  /**
   * 29 Elul of {@value #MAX_YEAR}, the last supported date.
   */
  public static final LocalDate MAX_DATE = LocalDate.ofEpochDay(newYearEpochDay(MAX_YEAR + 1L) - 1);

  private HebrewCalendar() {
  }

  /**
   * @param year a Hebrew year
   * @return whether the year has thirteen months (years 3, 6, 8, 11, 14, 17 and 19 of the 19-year cycle)
   */
  public static boolean isLeapYear(final int year) {
    return Math.floorMod(7L * year + 1, 19) < 7;
  }

  /**
   * @param year a Hebrew year
   * @return the number of days in the year: 353, 354, 355, 383, 384 or 385
   */
  public static int lengthOfYear(final int year) {
    checkYear(year);
    return (int) (newYearDayNumber(year + 1L) - newYearDayNumber(year));
  }

  /**
   * @param year  a Hebrew year
   * @param month a month of that year
   * @return the number of days in the month, 29 or 30
   * @throws DateTimeException if the year is out of range, or the month is {@link HebrewMonth#ADAR_II}
   *                                     in a common year
   */
  public static int lengthOfMonth(final int year, @NonNull final HebrewMonth month) {
    checkYear(year);
    return switch (month) {
      case TISHREI, SHEVAT, NISAN, SIVAN, AV -> 30;
      case TEVET, IYAR, TAMMUZ, ELUL -> 29;
      // A "complete" year (355 or 385 days) has a long Cheshvan, a "deficient" one (353 or 383) a short Kislev.
      case CHESHVAN -> lengthOfYear(year) % 10 == 5 ? 30 : 29;
      case KISLEV -> lengthOfYear(year) % 10 == 3 ? 29 : 30;
      case ADAR -> isLeapYear(year) ? 30 : 29;
      case ADAR_II -> {
        if (!isLeapYear(year)) {
          throw new DateTimeException("Adar II does not exist in the common year " + year);
        }
        yield 29;
      }
    };
  }

  /**
   * @param date a Hebrew date
   * @return the same day in the gregorian calendar
   */
  public static @NonNull LocalDate toGregorian(@NonNull final HebrewDate date) {
    long epochDay = newYearEpochDay(date.year());
    for (final HebrewMonth month : HebrewMonth.values()) {
      if (month == date.month()) {
        break;
      }
      if (month != ADAR_II || isLeapYear(date.year())) {
        epochDay += lengthOfMonth(date.year(), month);
      }
    }
    return LocalDate.ofEpochDay(epochDay + date.day() - 1);
  }

  /**
   * @param year  a Hebrew year
   * @param month a month of that year
   * @param day   a day of that month
   * @return the same day in the gregorian calendar
   * @throws DateTimeException if there is no such Hebrew date
   */
  public static @NonNull LocalDate toGregorian(final int year, @NonNull final HebrewMonth month, final int day) {
    return toGregorian(new HebrewDate(year, month, day));
  }

  /**
   * @param date a gregorian date
   * @return the same day in the Hebrew calendar
   * @throws DateTimeException if the date is before {@link #MIN_DATE} or after {@link #MAX_DATE}
   */
  public static @NonNull HebrewDate toHebrew(@NonNull final LocalDate date) {
    if (date.isBefore(MIN_DATE) || date.isAfter(MAX_DATE)) {
      throw new DateTimeException("Date out of the supported range " + MIN_DATE + " to " + MAX_DATE + ": " + date);
    }
    final long epochDay = date.toEpochDay();
    // 1 Tishrei of year y + 3760 falls in or near gregorian year y; correct the guess for the drift.
    int year = Math.max(MIN_YEAR, Math.min(MAX_YEAR, date.getYear() + 3760));
    while (newYearEpochDay(year) > epochDay) {
      year--;
    }
    while (newYearEpochDay(year + 1L) <= epochDay) {
      year++;
    }

    int dayOfYear = (int) (epochDay - newYearEpochDay(year));
    for (final HebrewMonth month : HebrewMonth.values()) {
      if (month == ADAR_II && !isLeapYear(year)) {
        continue;
      }
      final int length = lengthOfMonth(year, month);
      if (dayOfYear < length) {
        return new HebrewDate(year, month, dayOfYear + 1);
      }
      dayOfYear -= length;
    }
    throw new IllegalStateException("Day " + dayOfYear + " is past the end of the Hebrew year " + year);
  }

  private static long newYearEpochDay(final long year) {
    return EPOCH_DAY_OFFSET + newYearDayNumber(year);
  }

  /**
   * The day number of 1 Tishrei of the given year, counting 1 Tishrei of year 1 as day 1.
   * Day numbers modulo 7 give the weekday: 0 is Sunday, 1 Monday, and so on.
   */
  private static long newYearDayNumber(final long year) {
    final long monthsElapsed = Math.floorDiv(235 * year - 234, 19);
    final long partsElapsed = 204 + 793 * (monthsElapsed % PARTS_PER_HOUR);
    final long hoursElapsed = 5 + 12 * monthsElapsed + 793 * (monthsElapsed / PARTS_PER_HOUR) + partsElapsed / PARTS_PER_HOUR;
    final long moladParts = PARTS_PER_HOUR * (hoursElapsed % HOURS_PER_DAY) + partsElapsed % PARTS_PER_HOUR;
    long day = 1 + 29 * monthsElapsed + hoursElapsed / HOURS_PER_DAY;

    // The first three postponements look at the weekday of the molad itself.
    final long moladWeekday = day % 7;
    final boolean moladZaken = moladParts >= MOLAD_ZAKEN_PARTS;
    final boolean gatarad = moladWeekday == TUESDAY && moladParts >= GATARAD_PARTS && !isLeapYear((int) year);
    final boolean betutakpat = moladWeekday == MONDAY && moladParts >= BETUTAKPAT_PARTS && isLeapYear((int) year - 1);
    if (moladZaken || gatarad || betutakpat) {
      day++;
    }
    // Lo ADU Rosh: 1 Tishrei never falls on Sunday, Wednesday or Friday.
    final long weekday = day % 7;
    if (weekday == SUNDAY || weekday == WEDNESDAY || weekday == FRIDAY) {
      day++;
    }
    return day;
  }

  private static void checkYear(final long year) {
    if (year < MIN_YEAR || year > MAX_YEAR) {
      throw new DateTimeException("Hebrew year out of range: " + year);
    }
  }
}
