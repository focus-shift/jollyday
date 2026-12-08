package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.QATAR;
import static de.focus_shift.jollyday.core.spi.Occurrence.SECOND;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.DayOfWeek.SATURDAY;
import static java.time.DayOfWeek.SUNDAY;
import static java.time.DayOfWeek.TUESDAY;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.SEPTEMBER;

class HolidayQATest {

  @Test
  void ensuresHolidays() {
    assertFor(QATAR)
      .hasFixedHoliday("INDEPENDENCE_DAY", SEPTEMBER, 3)
        .validTo(Year.of(2006))
      .and()
      .hasFixedHoliday("NATIONAL_DAY", DECEMBER, 18)
        .validFrom(Year.of(2007))
        .canBeMovedFrom(SATURDAY, SUNDAY)
      .and()
      .hasFixedWeekdayHoliday("SPORTS_DAY", SECOND, TUESDAY, FEBRUARY)
        .validFrom(Year.of(2012))
      .and()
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
