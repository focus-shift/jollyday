package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.NIGERIA;
import static de.focus_shift.jollyday.core.HolidayType.OBSERVANCE;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.JUNE;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;
import static java.time.Month.DECEMBER;

class HolidayNGTest {

  @Test
  void ensuresHolidays() {
    assertFor(NIGERIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("CHILDRENS_DAY", MAY, 27, OBSERVANCE).and()
      .hasFixedHoliday("FREEDOM_DEMOCRACY", MAY, 29).validTo(Year.of(2018)).and()
      .hasFixedHoliday("FREEDOM_DEMOCRACY", JUNE, 12).validFrom(Year.of(2019)).and()
      .hasFixedHoliday("ELECTION_DAY", JUNE, 12).inSubdivision("la").validTo(Year.of(2018)).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", OCTOBER, 1).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasFixedHoliday("BOXING_DAY", DECEMBER, 26).and()
      .hasChristianHoliday("EASTER", OBSERVANCE).and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasIslamicHoliday("RAMADAN", OBSERVANCE).and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA")
      .check();
  }
}
