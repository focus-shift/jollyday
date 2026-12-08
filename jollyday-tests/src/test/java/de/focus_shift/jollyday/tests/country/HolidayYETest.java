package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.YEMEN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.MAY;
import static java.time.Month.SEPTEMBER;
import static java.time.Month.OCTOBER;
import static java.time.Month.NOVEMBER;

class HolidayYETest {

  @Test
  void ensuresHolidays() {
    assertFor(YEMEN)
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("UNITY", MAY, 22).and()
      .hasFixedHoliday("REVOLUTION", SEPTEMBER, 26).and()
      .hasFixedHoliday("LIBERATION_DAY", OCTOBER, 14).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", NOVEMBER, 30).and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ID_AL_FITR_3").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").and()
      .hasIslamicHoliday("ID_UL_ADHA_3").and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("MAWLID_AN_NABI")
      .check();
  }
}
