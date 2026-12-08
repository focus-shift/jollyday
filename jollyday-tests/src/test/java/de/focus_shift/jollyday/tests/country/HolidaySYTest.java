package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.SYRIA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;

class HolidaySYTest {

  @Test
  void ensuresHolidays() {
    assertFor(SYRIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("SYRIAN_REVOLUTION_DAY", MARCH, 18).and()
      .hasFixedHoliday("NEWROZ", MARCH, 21).and()
      .hasFixedHoliday("MOTHERS_DAY", MARCH, 21).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", APRIL, 17).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("LIBERATION_DAY", DECEMBER, 8).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasChristianHoliday("EASTER").and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("MAWLID_AN_NABI")
      .check();
  }
}
