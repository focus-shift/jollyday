package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.KYRGYZSTAN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;

class HolidayKGTest {

  @Test
  void ensuresHolidays() {
    assertFor(KYRGYZSTAN)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("ORTHODOX_CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("DEFENDER_FATHERLAND", FEBRUARY, 23).and()
      .hasFixedHoliday("INTERNATIONAL_WOMAN", MARCH, 8).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 21).and()
      .hasFixedHoliday("APRIL_REVOLUTION", APRIL, 7).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("CONSTITUTION_DAY", MAY, 5).and()
      .hasFixedHoliday("VICTORY", MAY, 9).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", AUGUST, 31).and()
      .hasFixedHoliday("DAYS_OF_HISTORY", NOVEMBER, 7).and()
      .hasFixedHoliday("DAYS_OF_HISTORY", NOVEMBER, 8).and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}

