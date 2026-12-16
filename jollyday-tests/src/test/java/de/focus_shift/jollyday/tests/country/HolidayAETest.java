package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.UNITED_ARAB_EMIRATES;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.NOVEMBER;

class HolidayAETest {

  @Test
  void ensuresHolidays() {
    assertFor(UNITED_ARAB_EMIRATES)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("AE_COMMEMORATION_DAY", NOVEMBER, 30)
        .notValidBetween(Year.of(1900), Year.of(2014))
        .validBetween(Year.of(2015), Year.of(2015))
        .notValidBetween(Year.of(2016), Year.of(2016))
        .validBetween(Year.of(2017), Year.of(2018))
        .notValidBetween(Year.of(2019), Year.of(2500)).and()
      .hasFixedHoliday("AE_COMMEMORATION_DAY", DECEMBER, 1)
        .notValidBetween(Year.of(1900), Year.of(2015))
        .validBetween(Year.of(2016), Year.of(2016))
        .notValidBetween(Year.of(2017), Year.of(2018))
        .validBetween(Year.of(2019), Year.of(2022))
        .notValidBetween(Year.of(2023), Year.of(2500)).and()
      .hasFixedHoliday("NATIONAL_DAY", DECEMBER, 2).and()
      .hasFixedHoliday("NATIONAL_DAY", DECEMBER, 3).and()
      .hasIslamicHoliday("RAMADAN_END").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ID_AL_FITR_3").and()
      .hasIslamicHoliday("ARAFAAT").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").and()
      .hasIslamicHoliday("ID_UL_ADHA_3").and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("MAWLID_AN_NABI")
      .check();
  }
}
