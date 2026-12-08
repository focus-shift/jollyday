package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.UZBEKISTAN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.SEPTEMBER;
import static java.time.Month.OCTOBER;
import static java.time.Month.DECEMBER;

class HolidayUZTest {

  @Test
  void ensuresHolidays() {
    assertFor(UZBEKISTAN)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("INTERNATIONAL_WOMAN", MARCH, 8).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 21).and()
      .hasFixedHoliday("VICTORY", MAY, 9).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", SEPTEMBER, 1).and()
      .hasFixedHoliday("TEACHERS_DAY", OCTOBER, 1).and()
      .hasFixedHoliday("CONSTITUTION_DAY", DECEMBER, 8).and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
