package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.SUDAN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;

class HolidaySDTest {

  @Test
  void ensuresHolidays() {
    assertFor(SUDAN)
      .hasFixedHoliday("INDEPENDENCE_DAY", JANUARY, 1).and()
      .hasFixedHoliday("COPTIC_CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasChristianHoliday("COPTIC_EASTER", true).and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
