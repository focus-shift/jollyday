package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.MOROCCO;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.AUGUST;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;
import static java.time.Month.OCTOBER;

class HolidayMATest {

  @Test
  void ensuresHolidays() {

    assertFor(MOROCCO)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("PROCLAMATION_OF_INDEPENDENCE", JANUARY, 11).and()
      .hasFixedHoliday("AMAZIGH_NEW_YEAR", JANUARY, 14)
        .notValidBetween(Year.of(1900), Year.of(2023))
        .validFrom(Year.of(2024))
      .and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("ENTHRONEMENT", JULY, 30).and()
      .hasFixedHoliday("ZIKRA_OUED_ED_DAHAB", AUGUST, 14).and()
      .hasFixedHoliday("REVOLUTION_OF_THE_KING_AND_THE_PEOPLE", AUGUST, 20).and()
      .hasFixedHoliday("YOUTH", AUGUST, 21).and()
      .hasFixedHoliday("UNITY", OCTOBER, 31)
        .notValidBetween(Year.of(1900), Year.of(2025))
        .validFrom(Year.of(2026))
      .and()
      .hasFixedHoliday("GREEN_MARCH", NOVEMBER, 6).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", NOVEMBER, 18).and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("MAWLID_AN_NABI")
      .check();
  }
}
