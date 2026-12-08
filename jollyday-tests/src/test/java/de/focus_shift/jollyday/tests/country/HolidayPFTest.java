package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.FRENCH_POLYNESIA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.JUNE;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;

class HolidayPFTest {

  @Test
  void ensuresHolidays() {
    assertFor(FRENCH_POLYNESIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("GOSPEL_DAY", MARCH, 5).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("VICTORY_DAY", MAY, 8).and()
      // Fête de l'autonomie: instituted in 1985, repealed from 2026 by Loi du Pays n° 2025-12
      .hasFixedHoliday("AUTONOMY_DAY", JUNE, 29)
        .notValidBetween(Year.of(1900), Year.of(1984))
        .validBetween(Year.of(1985), Year.of(2025))
        .notValidBetween(Year.of(2026), Year.of(2500))
      .and()
      .hasFixedHoliday("NATIONAL_DAY", JULY, 14).and()
      .hasFixedHoliday("ASSUMPTION_MARY", AUGUST, 15).and()
      .hasFixedHoliday("ALL_SAINTS", NOVEMBER, 1).and()
      .hasFixedHoliday("ARMISTICE", NOVEMBER, 11).and()
      // Matari'i: replaces AUTONOMY_DAY as jour férié from 2026 by Loi du Pays n° 2025-12
      .hasFixedHoliday("MATARII", NOVEMBER, 20)
        .notValidBetween(Year.of(1900), Year.of(2025))
        .validFrom(Year.of(2026))
      .and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasChristianHoliday("ASCENSION_DAY").and()
      .hasChristianHoliday("WHIT_MONDAY")
      .check();
  }
}
