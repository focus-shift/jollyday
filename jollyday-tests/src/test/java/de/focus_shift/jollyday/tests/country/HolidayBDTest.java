package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.BANGLADESH;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;

class HolidayBDTest {

  @Test
  void ensuresHolidays() {
    assertFor(BANGLADESH)
      .hasFixedHoliday("MOTHER_LANGUAGE_DAY", FEBRUARY, 21).and()
      .hasFixedHoliday("INDEPENDENCE_AND_NATIONAL_DAY", MARCH, 26).and()
      .hasFixedHoliday("BENGALI_NEW_YEAR", APRIL, 14).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("JULY_MASS_UPRISING_DAY", AUGUST, 5).validFrom(Year.of(2025)).and()
      .hasFixedHoliday("VICTORY", DECEMBER, 16).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasIslamicHoliday("JUMUATUL_WIDA").and()
      .hasIslamicHoliday("RAMADAN").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ARAFAAT").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").and()
      .hasIslamicHoliday("ID_UL_ADHA_3").and()
      .hasIslamicHoliday("MAWLID_AN_NABI")
      .check();
  }
}
