package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.TANZANIA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;

class HolidayTZTest {

  @Test
  void ensuresHolidays() {
    assertFor(TANZANIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("ZANZIBAR_REVOLUTION_DAY", JANUARY, 12).and()
      .hasFixedHoliday("KARUME_DAY", APRIL, 7).and()
      .hasFixedHoliday("UNION_DAY", APRIL, 26).and()
      .hasFixedHoliday("INTERNATIONAL_WORKERS_DAY", MAY, 1).and()
      .hasFixedHoliday("SABA_SABA_DAY", JULY, 7).and()
      .hasFixedHoliday("NANE_NANE_DAY", AUGUST, 8).and()
      .hasFixedHoliday("NYERERE_DAY", OCTOBER, 14).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", DECEMBER, 9).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasFixedHoliday("BOXING_DAY", DECEMBER, 26).and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
