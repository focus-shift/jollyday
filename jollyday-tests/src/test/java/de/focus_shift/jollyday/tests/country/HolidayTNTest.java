package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.TUNISIA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;

class HolidayTNTest {

  @Test
  void ensuresHolidays() {
    assertFor(TUNISIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", MARCH, 20).validFrom(Year.of(2012)).and()
      .hasFixedHoliday("MARTYRS_DAY", APRIL, 9).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("REPUBLIC_DAY", JULY, 25).validFrom(Year.of(2015)).and()
      .hasFixedHoliday("WOMENS_DAY", AUGUST, 13).and()
      .hasFixedHoliday("EVACUATION", OCTOBER, 15).and()
      .hasFixedHoliday("REVOLUTION", DECEMBER, 17).validFrom(Year.of(2021)).and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
