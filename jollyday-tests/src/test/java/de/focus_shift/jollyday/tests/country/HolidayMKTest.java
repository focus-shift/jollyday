package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.MACEDONIA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;
import static java.time.Month.SEPTEMBER;

class HolidayMKTest {

  @Test
  void ensuresHolidays() {
    assertFor(MACEDONIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 2).and()
      .hasFixedHoliday("CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("CYRUS_METHODIUS", MAY, 24).and()
      .hasFixedHoliday("REPUBLIC_DAY", AUGUST, 2).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", SEPTEMBER, 8).and()
      .hasFixedHoliday("REVOLUTION", OCTOBER, 11).and()
      .hasFixedHoliday("NATIONAL_DAY", OCTOBER, 23).and()
      .hasFixedHoliday("SAINT_CLEMENT", DECEMBER, 8).and()
      .hasChristianHoliday("EASTER").and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasIslamicHoliday("ID_AL_FITR")
      .check();
  }
}
