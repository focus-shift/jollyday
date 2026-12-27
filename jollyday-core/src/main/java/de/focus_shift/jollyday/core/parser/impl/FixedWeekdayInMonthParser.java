package de.focus_shift.jollyday.core.parser.impl;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.parser.HolidayParser;
import de.focus_shift.jollyday.core.parser.functions.CalculateEasterSunday;
import de.focus_shift.jollyday.core.parser.functions.CreateHoliday;
import de.focus_shift.jollyday.core.parser.functions.FindWeekDayInMonth;
import de.focus_shift.jollyday.core.parser.functions.MoveDateRelative;
import de.focus_shift.jollyday.core.parser.predicates.ValidLimitation;
import de.focus_shift.jollyday.core.spi.HolidayConfigurations;
import org.jspecify.annotations.NonNull;

import java.time.LocalDate;
import java.time.Year;
import java.time.chrono.IsoChronology;
import java.util.List;

/**
 * The Class FixedWeekdayInMonthParser.
 */
public class FixedWeekdayInMonthParser implements HolidayParser {

  @Override
  public @NonNull List<Holiday> parse(@NonNull final Year year, @NonNull final HolidayConfigurations holidays) {
    return holidays.fixedWeekdays().stream()
      .filter(new ValidLimitation(year))
      .map(fwm -> {
        final LocalDate weekdayDate = new FindWeekDayInMonth(year).apply(fwm);
        final LocalDate actualDate = fwm.skipHolyWeek() ? skipHolyWeek(year, weekdayDate) : weekdayDate;
        final LocalDate observedDate = new MoveDateRelative(actualDate).apply(fwm).orElse(null);
        return new DescribedDateHolder(fwm, actualDate, observedDate);
      })
      .map(holder -> new CreateHoliday(holder.getActualDate(), holder.getObservedDate()).apply(holder.getDescribed()))
      .toList();
  }

  private static LocalDate skipHolyWeek(final Year year, final LocalDate date) {
    final LocalDate easterSunday = new CalculateEasterSunday(year).apply(IsoChronology.INSTANCE);
    final boolean holyWeek = !date.isBefore(easterSunday.minusDays(7)) && date.isBefore(easterSunday);
    return holyWeek ? date.plusWeeks(1) : date;
  }
}
