package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.AFGHANISTAN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.FEBRUARY;
import static java.time.Month.MAY;

class HolidayAFTest {

  @Test
  void ensuresHolidays() {
    assertFor(AFGHANISTAN)
      .hasFixedHoliday("LIBERATION_DAY", FEBRUARY, 15).and()
      .hasFixedHoliday("MUJAHIDEEN_VICTORY_DAY", APRIL, 28).and()
      .hasFixedHoliday("INTERNATIONAL_WORKERS_DAY", MAY, 1).and()
      .hasFixedHoliday("VICTORY_DAY", AUGUST, 15).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", AUGUST, 19).and()
      .hasFixedHoliday("DEPARTURE_DAY", AUGUST, 31).and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ARAFAAT").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ASCHURA").and()
      .hasIslamicHoliday("MAWLID_AN_NABI")
      .check();
  }
}

