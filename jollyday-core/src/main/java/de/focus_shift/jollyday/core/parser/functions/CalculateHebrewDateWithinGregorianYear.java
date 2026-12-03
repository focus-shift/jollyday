package de.focus_shift.jollyday.core.parser.functions;

import de.focus_shift.jollyday.core.calendar.HebrewCalendar;
import de.focus_shift.jollyday.core.calendar.HebrewMonth;
import org.jspecify.annotations.NonNull;

import java.time.LocalDate;
import java.time.Year;
import java.util.function.Function;
import java.util.stream.Stream;

/**
 * Returns the gregorian dates of a day and month of the Hebrew calendar that fall in the given gregorian year.
 * <p>
 * A gregorian year overlaps two Hebrew years, which start in September or October. A date in a month after Tishrei
 * occurs once per gregorian year in practice, but both Hebrew years are checked so that no date is ever missed.
 */
public class CalculateHebrewDateWithinGregorianYear implements Function<Year, Stream<LocalDate>> {

  /**
   * Hebrew year 1 started in 3761 BCE, so gregorian year {@code y} overlaps Hebrew years {@code y + 3760} and
   * {@code y + 3761}.
   */
  private static final int YEAR_OFFSET = 3760;

  private final HebrewMonth month;
  private final int day;

  public CalculateHebrewDateWithinGregorianYear(@NonNull final HebrewMonth month, final int day) {
    this.month = month;
    this.day = day;
  }

  @Override
  public @NonNull Stream<LocalDate> apply(@NonNull final Year gregorianYear) {
    final int firstHebrewYear = gregorianYear.getValue() + YEAR_OFFSET;
    return Stream.of(firstHebrewYear, firstHebrewYear + 1)
      .filter(hebrewYear -> hebrewYear >= HebrewCalendar.MIN_YEAR && hebrewYear <= HebrewCalendar.MAX_YEAR)
      .map(hebrewYear -> HebrewCalendar.toGregorian(hebrewYear, month, day))
      .filter(date -> date.getYear() == gregorianYear.getValue());
  }
}
