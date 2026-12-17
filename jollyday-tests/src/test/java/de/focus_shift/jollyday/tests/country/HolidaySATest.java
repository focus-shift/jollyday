package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.SAUDI_ARABIA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.FEBRUARY;
import static java.time.Month.SEPTEMBER;

class HolidaySATest {

  @Test
  void ensuresHolidays() {
    assertFor(SAUDI_ARABIA)
      .hasFixedHoliday("FOUNDING_DAY", FEBRUARY, 22)
        .validFrom(Year.of(2022)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 23).and()
      .hasIslamicHoliday("RAMADAN_END").and()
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

