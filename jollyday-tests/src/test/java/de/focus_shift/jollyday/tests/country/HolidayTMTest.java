package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.TURKMENISTAN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;
import static java.time.Month.SEPTEMBER;

class HolidayTMTest {

  private static final Year YEAR_FROM = Year.of(1991);

  @Test
  void ensuresHolidays() {
    assertFor(TURKMENISTAN)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1)
        .validFrom(YEAR_FROM)
      .and()
      .hasFixedHoliday("INTERNATIONAL_WOMAN", MARCH, 8)
        .validFrom(YEAR_FROM)
      .and()
      .hasFixedHoliday("NOWRUZ", MARCH, 21)
        .validFrom(YEAR_FROM)
      .and()
      .hasFixedHoliday("NOWRUZ", MARCH, 22)
        .validFrom(YEAR_FROM)
      .and()
      .hasFixedHoliday("STATE_FLAG_AND_CONSTITUTION_DAY", MAY, 18)
        .validFrom(YEAR_FROM)
      .and()
      .hasFixedHoliday("INDEPENDENCE_DAY", SEPTEMBER, 27)
        .validFrom(YEAR_FROM)
      .and()
      .hasFixedHoliday("DAY_OF_REMEMBRANCE_TM", OCTOBER, 6)
        .validFrom(YEAR_FROM)
      .and()
      .hasFixedHoliday("DAY_OF_NEUTRALITY", DECEMBER, 12)
        .validFrom(YEAR_FROM)
      .and()
      .hasIslamicHoliday("ID_AL_FITR")
        .validFrom(YEAR_FROM)
      .and()
      .hasIslamicHoliday("ID_UL_ADHA")
        .validFrom(YEAR_FROM)
      .check();
  }
}
