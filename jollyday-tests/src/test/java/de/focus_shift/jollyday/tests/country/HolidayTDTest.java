package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.CHAD;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.AUGUST;
import static java.time.Month.NOVEMBER;
import static java.time.Month.DECEMBER;

class HolidayTDTest {

  @Test
  void ensuresHolidays() {
    assertFor(CHAD)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("WOMENS_DAY", MARCH, 8).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", AUGUST, 11).and()
      .hasFixedHoliday("ALL_SAINTS", NOVEMBER, 1).and()
      .hasFixedHoliday("REPUBLIC_DAY", NOVEMBER, 28).and()
      .hasFixedHoliday("FREEDOM_DEMOCRACY", DECEMBER, 1).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
