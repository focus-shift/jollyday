package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.IRAQ;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.*;

class HolidayIQTest {

  @Test
  void ensuresHolidays() {
    assertFor(IRAQ)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("ARMY_DAY", JANUARY, 6).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 21).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("NATIONAL_DAY", OCTOBER, 3).and()
      .hasFixedHoliday("VICTORY_DAY", DECEMBER, 10).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      // Islamic holidays
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("ASCHURA").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ID_AL_FITR_3").and()
      .hasIslamicHoliday("ARAFAAT").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").and()
      .hasIslamicHoliday("ID_UL_ADHA_3")
      .check();
  }
}

