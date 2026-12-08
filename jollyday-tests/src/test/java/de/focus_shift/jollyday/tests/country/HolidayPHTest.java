package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.PHILIPPINES;
import static de.focus_shift.jollyday.core.spi.Occurrence.LAST;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.DayOfWeek.MONDAY;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JUNE;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;
import static java.time.Month.APRIL;

class HolidayPHTest {

  @Test
  void ensuresHolidays() {
    // R.A. No. 9492 nominally moves several regular holidays to the "Monday nearest"
    // their statutory date, but the President has consistently overridden that default
    // every year observed (CY2024-CY2026) to keep them on their literal calendar date,
    // so all fixed-date holidays are asserted unmoved here.
    assertFor(PHILIPPINES)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("ARAW_NG_KAGITINGAN", APRIL, 9).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", JUNE, 12).and()
      .hasFixedHoliday("NINOY_AQUINO_DAY", AUGUST, 21).and()
      .hasFixedHoliday("ALL_SAINTS", NOVEMBER, 1).and()
      .hasFixedHoliday("BONIFACIO_DAY", NOVEMBER, 30).and()
      .hasFixedHoliday("IMMACULATE_CONCEPTION", DECEMBER, 8).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasFixedHoliday("RIZAL_DAY", DECEMBER, 30).and()
      .hasFixedHoliday("NEW_YEARS_EVE", DECEMBER, 31).and()
      .hasChristianHoliday("MAUNDY_THURSDAY").and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasFixedWeekdayHoliday("NATIONAL_HEROES_DAY", LAST, MONDAY, AUGUST)
      .check();
  }
}
