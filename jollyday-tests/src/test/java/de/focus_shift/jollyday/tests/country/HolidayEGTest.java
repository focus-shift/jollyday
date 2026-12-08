package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.EGYPT;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.JUNE;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;

class HolidayEGTest {

  @Test
  void ensuresHolidays() {
    assertFor(EGYPT)
      .hasFixedHoliday("COPTIC_CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("EGYPT_25_JAN_REVOLUTION", JANUARY, 25)
        .validFrom(Year.of(2012))
        .notValidBetween(Year.of(1900), Year.of(2011))
      .and()
      .hasFixedHoliday("EGYPT_SINAI_LIBERATION", APRIL, 25).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("EGYPT_30_JUNE_REVOLUTION", JUNE, 30)
        .validFrom(Year.of(2015))
        .notValidBetween(Year.of(1900), Year.of(2014))
      .and()
      .hasFixedHoliday("EGYPT_23_JULY_REVOLUTION", JULY, 23).and()
      .hasFixedHoliday("EGYPT_ARMED_FORCES_DAY", OCTOBER, 6).and()
      .hasChristianHoliday("EASTER_MONDAY").and()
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
