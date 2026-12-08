package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.ETHIOPIA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;

class HolidayETTest {

  @Test
  void ensuresHolidays() {
    assertFor(ETHIOPIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("VICTORY_ADWA", MARCH, 2).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("VICTORY", MAY, 5).and()
      .hasFixedHoliday("NATIONAL_DAY", MAY, 28).and()
      .hasIslamicHoliday("RAMADAN").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasChristianHoliday("EASTER").and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasEthiopianOrthodoxHoliday("TIMKAT").and()
      .hasEthiopianOrthodoxHoliday("ENKUTATASH").and()
      .hasEthiopianOrthodoxHoliday("MESKEL")
      .check();
  }
}
