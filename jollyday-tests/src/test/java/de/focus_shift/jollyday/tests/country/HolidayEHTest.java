package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.WESTERN_SAHARA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JUNE;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;

class HolidayEHTest {

  @Test
  void ensuresHolidays() {
    assertFor(WESTERN_SAHARA)
      .hasFixedHoliday("INDEPENDENCE_DAY", FEBRUARY, 27).and()
      .hasFixedHoliday("FIRST_MARTYR", MARCH, 8).and()
      .hasFixedHoliday("POLISARIO_FRONT_FOUNDATION", MAY, 10).and()
      .hasFixedHoliday("TWENTY_MAY_REVOLUTION", MAY, 20).and()
      .hasFixedHoliday("MARTYRS_DAY", JUNE, 9).and()
      .hasFixedHoliday("ZEMLA_INTIFADA", JUNE, 17).and()
      .hasFixedHoliday("NATIONAL_UNITY_DAY", OCTOBER, 12).and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
