package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.COMOROS;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MAY;
import static java.time.Month.MARCH;
import static java.time.Month.JULY;
import static java.time.Month.NOVEMBER;

class HolidayKMTest {

  @Test
  void ensuresHolidays() {
    assertFor(COMOROS)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("CHEIKH_AL_MAAROUF_DAY", MARCH, 18).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("NATIONAL_DAY", JULY, 6).and()
      .hasFixedHoliday("MAORE_DAY", NOVEMBER, 12).and()
      .hasIslamicHoliday("LAILAT_AL_MIRAJ").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ID_AL_FITR_3").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("MAWLID_AN_NABI")
      .check();
  }
}
