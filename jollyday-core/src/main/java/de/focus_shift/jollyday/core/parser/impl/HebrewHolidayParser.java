package de.focus_shift.jollyday.core.parser.impl;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.parser.HolidayParser;
import de.focus_shift.jollyday.core.parser.functions.CalculateHebrewDateWithinGregorianYear;
import de.focus_shift.jollyday.core.parser.functions.CreateHoliday;
import de.focus_shift.jollyday.core.parser.functions.MoveDateRelative;
import de.focus_shift.jollyday.core.parser.predicates.ValidLimitation;
import de.focus_shift.jollyday.core.spi.HebrewHolidayConfiguration.HebrewHolidayType;
import de.focus_shift.jollyday.core.spi.HolidayConfigurations;
import org.jspecify.annotations.NonNull;

import java.time.Year;
import java.util.List;

import static de.focus_shift.jollyday.core.calendar.HebrewMonth.AV;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.IYAR;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.NISAN;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.SIVAN;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.TISHREI;

/**
 * This parser calculates gregorian dates for holidays on fixed dates of the Hebrew calendar.
 */
public class HebrewHolidayParser implements HolidayParser {

  @Override
  public @NonNull List<Holiday> parse(@NonNull final Year year, @NonNull final HolidayConfigurations holidays) {
    return holidays.hebrewHolidays().stream()
      .filter(new ValidLimitation(year))
      .flatMap(hebrewHoliday -> dateOf(hebrewHoliday.type()).apply(year)
        .map(date -> new CreateHoliday(date, new MoveDateRelative(date).apply(hebrewHoliday).orElse(null)).apply(hebrewHoliday)))
      .toList();
  }

  private static CalculateHebrewDateWithinGregorianYear dateOf(final HebrewHolidayType type) {
    return switch (type) {
      case ROSH_HASHANAH -> new CalculateHebrewDateWithinGregorianYear(TISHREI, 1);
      case ROSH_HASHANAH_2 -> new CalculateHebrewDateWithinGregorianYear(TISHREI, 2);
      case YOM_KIPPUR -> new CalculateHebrewDateWithinGregorianYear(TISHREI, 10);
      case SUKKOT -> new CalculateHebrewDateWithinGregorianYear(TISHREI, 15);
      case SHEMINI_ATZERET -> new CalculateHebrewDateWithinGregorianYear(TISHREI, 22);
      case PESACH -> new CalculateHebrewDateWithinGregorianYear(NISAN, 15);
      case PESACH_7 -> new CalculateHebrewDateWithinGregorianYear(NISAN, 21);
      case HOLOCAUST_REMEMBRANCE_DAY -> new CalculateHebrewDateWithinGregorianYear(NISAN, 27);
      case MEMORIAL_DAY -> new CalculateHebrewDateWithinGregorianYear(IYAR, 4);
      case INDEPENDENCE_DAY -> new CalculateHebrewDateWithinGregorianYear(IYAR, 5);
      case SHAVUOT -> new CalculateHebrewDateWithinGregorianYear(SIVAN, 6);
      case TISHA_BAV -> new CalculateHebrewDateWithinGregorianYear(AV, 9);
    };
  }
}
