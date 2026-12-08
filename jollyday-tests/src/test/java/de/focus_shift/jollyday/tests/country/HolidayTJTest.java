package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.TAJIKISTAN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.JUNE;
import static java.time.Month.SEPTEMBER;
import static java.time.Month.NOVEMBER;

class HolidayTJTest {

  @Test
  void ensuresHolidays() {
    assertFor(TAJIKISTAN)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("INTERNATIONAL_WOMAN", MARCH, 8).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 21).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 22).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 23).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 24).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("VICTORY", MAY, 9).and()
      .hasFixedHoliday("NATIONAL_UNITY_DAY", JUNE, 27).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", SEPTEMBER, 9).and()
      .hasFixedHoliday("CONSTITUTION_DAY", NOVEMBER, 6).and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}

