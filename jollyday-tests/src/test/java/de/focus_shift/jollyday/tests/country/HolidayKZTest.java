package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.KAZAKHSTAN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.JULY;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;

class HolidayKZTest {

  @Test
  void ensuresHolidays() {
    assertFor(KAZAKHSTAN)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("INTERNATIONAL_WOMAN", MARCH, 8).and()
      .hasFixedHoliday("SPRING_DAY", MARCH, 22).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("VICTORY", MAY, 9).and()
      .hasFixedHoliday("REPUBLIC_DAY", JULY, 6).and()
      .hasFixedHoliday("CONSTITUTION_DAY", AUGUST, 30).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", DECEMBER, 16).and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
