package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.GAMBIA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.DayOfWeek.MONDAY;
import static java.time.DayOfWeek.SATURDAY;
import static java.time.DayOfWeek.SUNDAY;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MAY;

class HolidayGMTest {

  @Test
  void ensuresHolidays() {
    assertFor(GAMBIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1)
        .validTo(Year.of(2021))
      .and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1)
        .validFrom(Year.of(2022))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("INDEPENDENCE_DAY", FEBRUARY, 18)
        .validTo(Year.of(2021))
      .and()
      .hasFixedHoliday("INDEPENDENCE_DAY", FEBRUARY, 18)
        .validFrom(Year.of(2022))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1)
        .validTo(Year.of(2021))
      .and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1)
        .validFrom(Year.of(2022))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("AFRICAN_FREEDOM_DAY", MAY, 25)
        .validTo(Year.of(2021))
      .and()
      .hasFixedHoliday("AFRICAN_FREEDOM_DAY", MAY, 25)
        .validFrom(Year.of(2022))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("REVOLUTION", JULY, 22).and()
      .hasFixedHoliday("ASSUMPTION_DAY", AUGUST, 15)
        .validTo(Year.of(2020))
      .and()
      .hasFixedHoliday("ASSUMPTION_DAY", AUGUST, 15)
        .validFrom(Year.of(2021))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25)
        .validTo(Year.of(2020))
      .and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25)
        .validFrom(Year.of(2021))
        .canBeMovedFrom(SATURDAY, MONDAY)
      .and()
      .hasFixedHoliday("BOXING_DAY", DECEMBER, 26)
        .notValidBetween(Year.of(1900), Year.of(2016))
        .validBetween(Year.of(2017), Year.of(2020))
      .and()
      .hasFixedHoliday("BOXING_DAY", DECEMBER, 26)
        .validFrom(Year.of(2021))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasIslamicHoliday("ASCHURA").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("LAILAT_AL_QADR").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
