package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.RWANDA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MAY;

class HolidayRWTest {

  @Test
  void ensuresHolidays() {
    assertFor(RWANDA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("NEW_YEAR_HOLIDAY", JANUARY, 2).and()
      .hasFixedHoliday("NATIONAL_HEROES_DAY", FEBRUARY, 1).and()
      .hasFixedHoliday("TUTSI_GENOCIDE_MEMORIAL_DAY", APRIL, 7).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", JULY, 1).and()
      .hasFixedHoliday("LIBERATION_DAY", JULY, 4).and()
      .hasFixedHoliday("ASSUMPTION_DAY", AUGUST, 15).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasFixedHoliday("BOXING_DAY", DECEMBER, 26).and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
