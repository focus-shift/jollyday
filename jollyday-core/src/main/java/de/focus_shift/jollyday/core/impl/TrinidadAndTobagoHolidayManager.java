package de.focus_shift.jollyday.core.impl;

import de.focus_shift.jollyday.core.Holiday;
import org.jspecify.annotations.NonNull;

import java.time.LocalDate;
import java.time.Year;
import java.util.HashSet;
import java.util.Set;

import static de.focus_shift.jollyday.core.HolidayType.PUBLIC_HOLIDAY;
import static java.time.DayOfWeek.SUNDAY;

/**
 * Adds the public holidays arising from coincident public holidays in Trinidad and Tobago.
 * See section 3(2) and the Schedule of the Public Holidays and Festivals Act, Chapter 19:05.
 */
public class TrinidadAndTobagoHolidayManager extends DefaultHolidayManager {

  @Override
  public @NonNull Set<Holiday> getHolidays(@NonNull final Year year, @NonNull final String... args) {
    return withSubstituteHolidays(super.getHolidays(year, args));
  }

  static Set<Holiday> withSubstituteHolidays(final Set<Holiday> holidays) {
    final Set<LocalDate> publicDates = new HashSet<>();
    final Set<LocalDate> coincidentDates = new HashSet<>();
    for (final Holiday holiday : holidays) {
      if (holiday.getType() == PUBLIC_HOLIDAY && !publicDates.add(holiday.getDate())) {
        coincidentDates.add(holiday.getDate());
      }
    }

    final Set<Holiday> result = new HashSet<>(holidays);
    for (final LocalDate date : coincidentDates) {
      LocalDate substitute = date.plusDays(1);
      while (substitute.getDayOfWeek() == SUNDAY || publicDates.contains(substitute)) {
        substitute = substitute.plusDays(1);
      }
      result.add(new Holiday(substitute, "PUBLIC_HOLIDAY", PUBLIC_HOLIDAY));
    }
    return result;
  }
}
