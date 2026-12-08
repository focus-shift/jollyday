package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.KUWAIT;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;

class HolidayKWTest {

  @Test
  void ensuresHolidays() {
    assertFor(KUWAIT)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("NATIONAL_DAY", FEBRUARY, 25).and()
      .hasFixedHoliday("LIBERATION_DAY", FEBRUARY, 26).and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("LAILAT_AL_MIRAJ").and()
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
