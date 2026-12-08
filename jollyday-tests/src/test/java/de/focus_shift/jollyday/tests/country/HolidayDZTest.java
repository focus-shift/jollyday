package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.ALGERIA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MAY;
import static java.time.Month.JULY;
import static java.time.Month.NOVEMBER;

class HolidayDZTest {

  @Test
  void ensuresHolidays() {
    assertFor(ALGERIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("AMAZIGH_NEW_YEAR", JANUARY, 12).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", JULY, 5).validFrom(Year.of(1962)).and()
      .hasFixedHoliday("REVOLUTION", NOVEMBER, 1).validFrom(Year.of(1954)).and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("ASCHURA").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
