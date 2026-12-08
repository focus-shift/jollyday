package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.BONAIRE_SINT_EUSTATIUS_AND_SABA;
import static de.focus_shift.jollyday.core.spi.Occurrence.FIRST;
import static de.focus_shift.jollyday.core.spi.Occurrence.LAST;
import static de.focus_shift.jollyday.tests.CalendarChecker.Adjuster.PREVIOUS;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.DayOfWeek.FRIDAY;
import static java.time.DayOfWeek.MONDAY;
import static java.time.DayOfWeek.SATURDAY;
import static java.time.DayOfWeek.SUNDAY;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;
import static java.time.Month.SEPTEMBER;

class HolidayBQTest {

  @Test
  void ensuresHolidays() {
    assertFor(BONAIRE_SINT_EUSTATIUS_AND_SABA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      // Dutch royal tradition: moves backward to the preceding Saturday, not forward
      .hasFixedHoliday("KINGS_DAY", APRIL, 27)
        .canBeMovedFrom(SUNDAY, PREVIOUS, SATURDAY)
      .and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasFixedHoliday("SECOND_CHRISTMAS_DAY", DECEMBER, 26).and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER").and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasChristianHoliday("ASCENSION_DAY").and()
      // Whit Monday is explicitly NOT a recognized public holiday in the Caribbean Netherlands
      .hasChristianHoliday("PENTECOST").and()

      /* Bonaire */
      // Regeling feestdagen ambtenaren BES, Art. 1
      .hasFixedHoliday("RINCON_DAY", APRIL, 30)
        .inSubdivision("bo")
        .notValidBetween(Year.of(1900), Year.of(2019))
        .validFrom(Year.of(2020))
      .and()
      .hasFixedHoliday("BONAIRE_DAY", SEPTEMBER, 6)
        .inSubdivision("bo")
      .and()

      /* Sint Eustatius */
      .hasFixedHoliday("EMANCIPATION_DAY", JULY, 1)
        .inSubdivision("se")
      .and()
      .hasFixedHoliday("STATIA_DAY", NOVEMBER, 16)
        .inSubdivision("se")
      .and()

      /* Saba */
      // "de dag, vallende na de op Saba gehouden carnavalsoptocht" (Regeling feestdagen
      // ambtenaren BES, Art. 3) - the parade date changes every year, so each year is a one-off
      // taken from sabagov.nl; up to 2023 the earlier last-Monday-of-July rule is kept.
      .hasFixedWeekdayHoliday("CARNIVAL_MONDAY", LAST, MONDAY, JULY)
        .inSubdivision("sa")
        .validTo(Year.of(2023))
        .notValidBetween(Year.of(2024), Year.of(2500))
      .and()
      .hasFixedHoliday("CARNIVAL_MONDAY", JULY, 22)
        .inSubdivision("sa")
        .notValidBetween(Year.of(1900), Year.of(2023))
        .validBetween(Year.of(2024), Year.of(2024))
        .notValidBetween(Year.of(2025), Year.of(2500))
      .and()
      .hasFixedHoliday("CARNIVAL_MONDAY", AUGUST, 4)
        .inSubdivision("sa")
        .notValidBetween(Year.of(1900), Year.of(2024))
        .validBetween(Year.of(2025), Year.of(2025))
        .notValidBetween(Year.of(2026), Year.of(2500))
      .and()
      .hasFixedHoliday("CARNIVAL_MONDAY", AUGUST, 3)
        .inSubdivision("sa")
        .notValidBetween(Year.of(1900), Year.of(2025))
        .validBetween(Year.of(2026), Year.of(2026))
        .notValidBetween(Year.of(2027), Year.of(2500))
      .and()
      // "de eerste vrijdag van december" (Regeling feestdagen ambtenaren BES, Art. 3) - a floating
      // first-Friday-of-December rule, NOT the fixed 6 December date that Wikipedia's "Public
      // holidays in Saba" article incorrectly lists.
      .hasFixedWeekdayHoliday("SABA_DAY", FIRST, FRIDAY, DECEMBER).inSubdivision("sa")
      .check();
  }
}
