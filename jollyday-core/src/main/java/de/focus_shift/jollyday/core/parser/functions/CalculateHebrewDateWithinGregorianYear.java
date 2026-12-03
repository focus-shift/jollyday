package de.focus_shift.jollyday.core.parser.functions;

import de.focus_shift.jollyday.core.calendar.HebrewCalendar;
import de.focus_shift.jollyday.core.calendar.HebrewDate;
import de.focus_shift.jollyday.core.calendar.HebrewMonth;
import org.jspecify.annotations.NonNull;

import java.time.LocalDate;
import java.time.Year;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;

/**
 * Returns the gregorian dates of a day and month of the Hebrew calendar that fall in the given gregorian year.
 * <p>
 * A gregorian year overlaps two Hebrew years, so a Hebrew date can occur in it twice, once or not at all; every
 * Hebrew year that overlaps it is checked. Gregorian years outside {@link HebrewCalendar#MIN_DATE} to
 * {@link HebrewCalendar#MAX_DATE} only get the dates within that range.
 */
public class CalculateHebrewDateWithinGregorianYear implements Function<Year, Stream<LocalDate>> {

  private final HebrewMonth month;
  private final int day;

  public CalculateHebrewDateWithinGregorianYear(@NonNull final HebrewMonth month, final int day) {
    this.month = month;
    this.day = day;
  }

  @Override
  public @NonNull Stream<LocalDate> apply(@NonNull final Year gregorianYear) {
    final LocalDate first = max(LocalDate.of(gregorianYear.getValue(), JANUARY, 1), HebrewCalendar.MIN_DATE);
    final LocalDate last = min(LocalDate.of(gregorianYear.getValue(), DECEMBER, 31), HebrewCalendar.MAX_DATE);
    if (first.isAfter(last)) {
      return Stream.empty();
    }
    return IntStream.rangeClosed(HebrewDate.from(first).year(), HebrewDate.from(last).year())
      .mapToObj(hebrewYear -> HebrewCalendar.toGregorian(hebrewYear, month, day))
      .filter(date -> !date.isBefore(first) && !date.isAfter(last));
  }

  private static LocalDate max(final LocalDate a, final LocalDate b) {
    return a.isAfter(b) ? a : b;
  }

  private static LocalDate min(final LocalDate a, final LocalDate b) {
    return a.isBefore(b) ? a : b;
  }
}
