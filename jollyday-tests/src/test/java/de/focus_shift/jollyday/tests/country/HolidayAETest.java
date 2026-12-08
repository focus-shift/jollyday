package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.UNITED_ARAB_EMIRATES;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;

class HolidayAETest {

  @Test
  void ensuresHolidays() {
    assertFor(UNITED_ARAB_EMIRATES)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("AE_COMMEMORATION_DAY", DECEMBER, 1).and()
      .hasFixedHoliday("NATIONAL_DAY", DECEMBER, 2).and()
      .hasFixedHoliday("NATIONAL_DAY", DECEMBER, 3).and()
      .hasIslamicHoliday("RAMADAN_END").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ID_AL_FITR_3").and()
      .hasIslamicHoliday("ARAFAAT").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").and()
      .hasIslamicHoliday("ID_UL_ADHA_3").and()
      .hasIslamicHoliday("NEWYEAR")
      .check();
  }
}
