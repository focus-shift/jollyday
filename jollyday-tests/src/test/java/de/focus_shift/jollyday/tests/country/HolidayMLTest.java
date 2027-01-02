package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.MALI;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.SEPTEMBER;
import static java.time.Month.DECEMBER;

class HolidayMLTest {

  @Test
  void ensuresHolidays() {
    assertFor(MALI)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("ARMED_FORCES_DAY", JANUARY, 20)
        .notValidBetween(Year.of(1961), Year.of(1964))
        .validFrom(Year.of(1965))
      .and()
      .hasFixedHoliday("MARTYRS_DAY", MARCH, 26)
        .notValidBetween(Year.of(1961), Year.of(1991))
        .validFrom(Year.of(1992))
      .and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("AFRICA_DAY", MAY, 25)
        .notValidBetween(Year.of(1961), Year.of(1964))
        .validFrom(Year.of(1965))
      .and()
      .hasFixedHoliday("INDEPENDENCE_DAY", SEPTEMBER, 22).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasIslamicHoliday("ASCHURA").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("LAILAT_AL_QADR").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
