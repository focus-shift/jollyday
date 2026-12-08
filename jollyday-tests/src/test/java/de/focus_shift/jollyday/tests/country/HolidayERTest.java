package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.ERITREA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.JUNE;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.SEPTEMBER;

class HolidayERTest {

  @Test
  void ensuresHolidays() {
    assertFor(ERITREA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("ORTHODOX_CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("EPIPHANY", JANUARY, 19).and()
      .hasFixedHoliday("WOMENS_DAY", MARCH, 8).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", MAY, 24).and()
      .hasFixedHoliday("MARTYRS_DAY", JUNE, 20).and()
      .hasFixedHoliday("REVOLUTION", SEPTEMBER, 1).and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
