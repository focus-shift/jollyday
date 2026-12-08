package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.BOSNIA_HERZIGOWINA;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.JUNE;
import static java.time.Month.JULY;
import static java.time.Month.AUGUST;
import static java.time.Month.SEPTEMBER;
import static java.time.Month.NOVEMBER;
import static java.time.Month.DECEMBER;

class HolidayBATest {

  @Test
  void ensuresHolidays() {
    assertFor(BOSNIA_HERZIGOWINA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 14).and()
      .hasFixedHoliday("MAY_DAY", MAY, 1).and()
      .hasFixedHoliday("ST_GEORGE", MAY, 6).and()
      .hasFixedHoliday("ST_VITUS", JUNE, 28).and()
      .hasFixedHoliday("ST_PETER", JULY, 12).and()
      .hasFixedHoliday("ST_ELIJAH", AUGUST, 2).and()
      .hasFixedHoliday("ASSUMPTION_DAY", AUGUST, 15).and()
      .hasFixedHoliday("ASSUMPTION_DAY", AUGUST, 28).and()
      .hasFixedHoliday("NATIVITY_MARY", SEPTEMBER, 8).and()
      .hasFixedHoliday("NATIVITY_MARY", SEPTEMBER, 21).and()
      .hasFixedHoliday("ALL_SAINTS", NOVEMBER, 1).and()
      .hasFixedHoliday("ALL_SOULS", NOVEMBER, 2).and()
      .hasFixedHoliday("ST_DEMETRIUS", NOVEMBER, 8).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()

      /* Republika Srpska */
      .hasFixedHoliday("REPUBLIC_DAY", JANUARY, 9)
        .inSubdivision("srp")
      .and()
      .hasFixedHoliday("VICTORY", MAY, 9)
        .inSubdivision("srp")
      .and()
      .hasFixedHoliday("DAYTON", NOVEMBER, 21)
        .inSubdivision("srp")
      .and()

      /* Federation of Bosnia and Herzegovina */
      .hasFixedHoliday("INDEPENDENCE_DAY", MARCH, 1)
        .inSubdivision("bih")
        .and()
      .hasFixedHoliday("NATIONAL_DAY", NOVEMBER, 25)
        .inSubdivision("bih")
      .check();
  }
}

