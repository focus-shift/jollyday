package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.KAZAKHSTAN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;

class HolidayKZTest {

  @Test
  void ensuresHolidays() {
    assertFor(KAZAKHSTAN)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 2).and()
      .hasFixedHoliday("CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("INTERNATIONAL_WOMAN", MARCH, 8).and()
      .hasFixedHoliday("CONSTITUTION_DAY", MARCH, 15)
        .validFrom(Year.of(2027))
      .and()
      .hasFixedHoliday("SPRING_DAY", MARCH, 21).and()
      .hasFixedHoliday("SPRING_DAY", MARCH, 22).and()
      .hasFixedHoliday("SPRING_DAY", MARCH, 23).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("DEFENDER_FATHERLAND", MAY, 7)
        .validFrom(Year.of(2013))
      .and()
      .hasFixedHoliday("VICTORY", MAY, 9).and()
      .hasFixedHoliday("CITY_DAY", JULY, 6).and()
      .hasFixedHoliday("CONSTITUTION_DAY", AUGUST, 30)
        .validTo(Year.of(2025))
      .and()
      .hasFixedHoliday("REPUBLIC_DAY", OCTOBER, 25)
        .validFrom(Year.of(2022))
      .and()
      .hasFixedHoliday("PRESIDENTS_DAY", DECEMBER, 1)
        .validBetween(Year.of(2012), Year.of(2021))
      .and()
      .hasFixedHoliday("INDEPENDENCE_DAY", DECEMBER, 16).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", DECEMBER, 17)
        .validTo(Year.of(2021))
      .and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
