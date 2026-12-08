package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.SAINT_MARTIN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;

class HolidayMFTest {

  @Test
  void ensuresHolidays() {
    assertFor(SAINT_MARTIN)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("VICTORY_DAY", MAY, 8).and()
      // Code du travail Art. L3422-2 designates 27 May, inherited from Guadeloupe; superseded
      // in practice by an interministerial circular of 4 May 2018 which authorized 28 May instead
      .hasFixedHoliday("ABOLITION_OF_SLAVERY", MAY, 27)
        .validTo(Year.of(2017))
        .notValidBetween(Year.of(2018), Year.of(2500))
      .and()
      .hasFixedHoliday("ABOLITION_OF_SLAVERY", MAY, 28)
        .notValidBetween(Year.of(1900), Year.of(2017))
        .validFrom(Year.of(2018))
      .and()
      .hasFixedHoliday("NATIONAL_DAY", JULY, 14).and()
      .hasFixedHoliday("ASSUMPTION_MARY", AUGUST, 15).and()
      .hasFixedHoliday("ALL_SAINTS", NOVEMBER, 1).and()
      .hasFixedHoliday("ARMISTICE", NOVEMBER, 11).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasChristianHoliday("ASCENSION_DAY").and()
      // Whit Monday was not a day off from 2004 to 2007 (Journée de solidarité)
      .hasChristianHoliday("WHIT_MONDAY")
        .validTo(Year.of(2003))
        .notValidBetween(Year.of(2004), Year.of(2007))
        .validFrom(Year.of(2008))
      .check();
  }
}
