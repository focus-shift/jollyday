package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.LEBANON;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;

class HolidayLBTest {

  @Test
  void ensuresHolidays() {
    assertFor(LEBANON)
      // Fixed date national holidays
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("EPIPHANY", JANUARY, 6).and()
      .hasFixedHoliday("SAINT_MARONS", FEBRUARY, 9).and()
      .hasFixedHoliday("HARIRI_MEMORIAL_DAY", FEBRUARY, 14).and()
      .hasFixedHoliday("ANNUNCIATION", MARCH, 25).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("RESISTANCE_LIBERATION_DAY", MAY, 25).and()
      .hasFixedHoliday("ASSUMPTION_DAY", AUGUST, 15).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", NOVEMBER, 22).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      // Moveable Christian holidays
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER").and()
      // Islamic holidays (lunar calendar driven)
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("ASCHURA").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
