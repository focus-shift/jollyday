package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.HONDURAS;
import static de.focus_shift.jollyday.core.spi.Occurrence.FIRST;
import static de.focus_shift.jollyday.core.spi.Relation.AFTER;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.DayOfWeek.FRIDAY;
import static java.time.DayOfWeek.THURSDAY;
import static java.time.DayOfWeek.WEDNESDAY;
import static java.time.Month.APRIL;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;
import static java.time.Month.SEPTEMBER;

class HolidayHNTest {

  @Test
  void ensuresHolidays() {

    assertFor(HONDURAS)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("AMERICAS_DAY", APRIL, 14).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", SEPTEMBER, 15).and()
      .hasFixedHoliday("FRANCISCO_MORAZAN_DAY", OCTOBER, 3)
        .validTo(Year.of(2013))
      .and()
      .hasFixedHoliday("COLUMBUS_DAY", OCTOBER, 12)
        .validTo(Year.of(2013))
        .notValidBetween(Year.of(2014), Year.of(2500))
      .and()
      .hasFixedHoliday("ARMY_DAY", OCTOBER, 21)
        .validTo(Year.of(2013))
        .notValidBetween(Year.of(2014), Year.of(2500))
      .and()
      .hasFixedHoliday("FRANCISCO_MORAZAN_DAY", OCTOBER, 29)
        .validBetween(Year.of(2014), Year.of(2014))
        .notValidBetween(Year.of(2015), Year.of(2500))
      .and()
      .hasFixedHoliday("COLUMBUS_DAY", OCTOBER, 30)
        .validBetween(Year.of(2014), Year.of(2014))
        .notValidBetween(Year.of(2015), Year.of(2500))
      .and()
      .hasFixedHoliday("ARMY_DAY", OCTOBER, 31)
        .validBetween(Year.of(2014), Year.of(2014))
        .notValidBetween(Year.of(2015), Year.of(2500))
      .and()
      .hasFixedWeekdayHoliday("FRANCISCO_MORAZAN_DAY", FIRST, WEDNESDAY, OCTOBER)
        .notValidBetween(Year.of(2014), Year.of(2014))
        .validBetween(Year.of(2015), Year.of(2019))
        .notValidBetween(Year.of(2020), Year.of(2020))
        .validFrom(Year.of(2021))
      .and()
      .hasRelativeToWeekdayInMonthHoliday("COLUMBUS_DAY", THURSDAY, AFTER, FIRST, WEDNESDAY, OCTOBER)
        .notValidBetween(Year.of(1900), Year.of(2014))
        .validBetween(Year.of(2015), Year.of(2019))
        .notValidBetween(Year.of(2020), Year.of(2020))
        .validFrom(Year.of(2021))
      .and()
      .hasRelativeToWeekdayInMonthHoliday("ARMY_DAY", FRIDAY, AFTER, FIRST, WEDNESDAY, OCTOBER)
        .notValidBetween(Year.of(1900), Year.of(2014))
        .validBetween(Year.of(2015), Year.of(2019))
        .notValidBetween(Year.of(2020), Year.of(2020))
        .validFrom(Year.of(2021))
      .and()
      .hasFixedHoliday("FRANCISCO_MORAZAN_DAY", DECEMBER, 24)
        .notValidBetween(Year.of(1900), Year.of(2019))
        .validBetween(Year.of(2020), Year.of(2020))
        .notValidBetween(Year.of(2021), Year.of(2500))
      .and()
      .hasFixedHoliday("COLUMBUS_DAY", DECEMBER, 30)
        .notValidBetween(Year.of(1900), Year.of(2019))
        .validBetween(Year.of(2020), Year.of(2020))
        .notValidBetween(Year.of(2021), Year.of(2500))
      .and()
      .hasFixedHoliday("ARMY_DAY", DECEMBER, 31)
        .notValidBetween(Year.of(1900), Year.of(2019))
        .validBetween(Year.of(2020), Year.of(2020))
        .notValidBetween(Year.of(2021), Year.of(2500))
      .and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasChristianHoliday("MAUNDY_THURSDAY").and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER_SATURDAY").and()
      .hasChristianHoliday("EASTER")
      .check();
  }
}
