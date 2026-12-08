package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.TIMOR_LESTE;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;

class HolidayTLTest {

  @Test
  void ensuresHolidays() {
    assertFor(TIMOR_LESTE)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("VETERANS_DAY", MARCH, 3).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("RESTORATION_OF_INDEPENDENCE", MAY, 20).and()
      .hasFixedHoliday("POPULAR_CONSULTATION_DAY", AUGUST, 30).and()
      .hasFixedHoliday("ALL_SAINTS", NOVEMBER, 1).and()
      .hasFixedHoliday("ALL_SOULS", NOVEMBER, 2).and()
      .hasFixedHoliday("NATIONAL_WOMENS_DAY", NOVEMBER, 3).and()
      .hasFixedHoliday("NATIONAL_YOUTH_DAY", NOVEMBER, 12).and()
      .hasFixedHoliday("PROCLAMATION_OF_INDEPENDENCE", NOVEMBER, 28).and()
      .hasFixedHoliday("MEMORIAL_DAY", DECEMBER, 7).and()
      .hasFixedHoliday("IMMACULATE_CONCEPTION", DECEMBER, 8).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasFixedHoliday("NATIONAL_HEROES_DAY", DECEMBER, 31).and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("CORPUS_CHRISTI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
