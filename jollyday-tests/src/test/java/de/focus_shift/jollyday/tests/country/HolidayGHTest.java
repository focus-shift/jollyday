package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.GHANA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static de.focus_shift.jollyday.tests.CalendarChecker.Adjuster.NEXT;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.SEPTEMBER;

class HolidayGHTest {

  private static final Year YEAR_FROM = Year.of(1957);

  @Test
  void ensuresHolidays() {
    assertFor(GHANA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1)
        .validFrom(YEAR_FROM)
        .canBeMovedFrom(DayOfWeek.SUNDAY, NEXT, DayOfWeek.MONDAY)
      .and()
      .hasFixedHoliday("CONSTITUTION_DAY", JANUARY, 7)
        .validFrom(YEAR_FROM)
        .canBeMovedFrom(DayOfWeek.SUNDAY, NEXT, DayOfWeek.MONDAY)
      .and()
      .hasFixedHoliday("INDEPENDENCE_DAY", MARCH, 6)
        .validFrom(YEAR_FROM)
        .canBeMovedFrom(DayOfWeek.SUNDAY, NEXT, DayOfWeek.MONDAY)
      .and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1)
        .validFrom(YEAR_FROM)
        .canBeMovedFrom(DayOfWeek.SUNDAY, NEXT, DayOfWeek.MONDAY)
      .and()
      .hasFixedHoliday("REPUBLIC_DAY", JULY, 1)
        .validFrom(YEAR_FROM)
        .canBeMovedFrom(DayOfWeek.SUNDAY, NEXT, DayOfWeek.MONDAY)
      .and()
      .hasFixedHoliday("FOUNDERS_DAY", SEPTEMBER, 21)
        .validFrom(YEAR_FROM)
        .canBeMovedFrom(DayOfWeek.SUNDAY, NEXT, DayOfWeek.MONDAY)
      .and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25)
        .validFrom(YEAR_FROM)
        .canBeMovedFrom(DayOfWeek.SUNDAY, NEXT, DayOfWeek.MONDAY)
      .and()
      .hasFixedHoliday("BOXING_DAY", DECEMBER, 26)
        .validFrom(YEAR_FROM)
        .canBeMovedFrom(DayOfWeek.MONDAY, NEXT, DayOfWeek.TUESDAY)
      .and()
      .hasChristianHoliday("GOOD_FRIDAY").validFrom(YEAR_FROM).and()
      .hasChristianHoliday("EASTER_MONDAY").validFrom(YEAR_FROM).and()
      .hasIslamicHoliday("ID_AL_FITR").validFrom(YEAR_FROM).and()
      .hasIslamicHoliday("ID_UL_ADHA").validFrom(YEAR_FROM)
      .check();
  }
}
