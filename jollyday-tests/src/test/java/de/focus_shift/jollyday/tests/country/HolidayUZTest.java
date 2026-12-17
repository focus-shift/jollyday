package de.focus_shift.jollyday.tests.country;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;
import java.time.Year;
import java.util.Set;

import static de.focus_shift.jollyday.core.HolidayCalendar.UZBEKISTAN;
import static de.focus_shift.jollyday.core.ManagerParameters.create;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.DayOfWeek.MONDAY;
import static java.time.DayOfWeek.SATURDAY;
import static java.time.DayOfWeek.SUNDAY;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.JUNE;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;
import static java.time.Month.SEPTEMBER;
import static org.assertj.core.api.Assertions.assertThat;

class HolidayUZTest {

  private static final Year YEAR_FROM = Year.of(1900);
  private static final Year YEAR_TO = Year.of(2173);

  @Test
  void ensuresHolidays() {
    assertFor(UZBEKISTAN)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1)
        .validBetween(YEAR_FROM, Year.of(2023))
      .and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1)
        .validBetween(Year.of(2024), YEAR_TO)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("INTERNATIONAL_WOMAN", MARCH, 8)
        .validBetween(YEAR_FROM, Year.of(2023))
      .and()
      .hasFixedHoliday("INTERNATIONAL_WOMAN", MARCH, 8)
        .validBetween(Year.of(2024), YEAR_TO)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("NOWRUZ", MARCH, 21)
        .validBetween(Year.of(1991), Year.of(2023))
        .notValidBetween(YEAR_FROM, Year.of(1990))
      .and()
      .hasFixedHoliday("NOWRUZ", MARCH, 21)
        .validBetween(Year.of(2024), YEAR_TO)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("VICTORY", MAY, 9)
        .validBetween(YEAR_FROM, Year.of(1998))
        .notValidBetween(Year.of(1999), YEAR_TO)
      .and()
      .hasFixedHoliday("REMEMBRANCE_AND_HONOUR", MAY, 9)
        .validBetween(Year.of(1999), Year.of(2022))
        .notValidBetween(YEAR_FROM, Year.of(1998))
      .and()
      .hasFixedHoliday("REMEMBRANCE_AND_HONOUR", MAY, 9)
        .validBetween(Year.of(2023), YEAR_TO)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("INDEPENDENCE_DAY", SEPTEMBER, 1)
        .validBetween(Year.of(1992), Year.of(2022))
        .notValidBetween(YEAR_FROM, Year.of(1991))
      .and()
      .hasFixedHoliday("INDEPENDENCE_DAY", SEPTEMBER, 1)
        .validBetween(Year.of(2023), YEAR_TO)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("TEACHERS_DAY", OCTOBER, 1)
        .validBetween(Year.of(1997), Year.of(2022))
        .notValidBetween(YEAR_FROM, Year.of(1996))
      .and()
      .hasFixedHoliday("TEACHERS_DAY", OCTOBER, 1)
        .validBetween(Year.of(2023), YEAR_TO)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("CONSTITUTION_DAY", DECEMBER, 8)
        .validBetween(Year.of(1993), Year.of(2022))
        .notValidBetween(YEAR_FROM, Year.of(1992))
      .and()
      .hasFixedHoliday("CONSTITUTION_DAY", DECEMBER, 8)
        .validBetween(Year.of(2023), YEAR_TO)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasIslamicHoliday("ID_AL_FITR")
        .validBetween(Year.of(1992), YEAR_TO)
        .notValidBetween(YEAR_FROM, Year.of(1991))
      .and()
      .hasIslamicHoliday("ID_UL_ADHA")
        .validBetween(Year.of(1991), YEAR_TO)
        .notValidBetween(YEAR_FROM, Year.of(1990))
      .check();
  }

  /**
   * The years in which the resolution of the President set another day than the calculated one.
   */
  @Test
  void ensuresIslamicHolidaysSetPerYear() {
    assertFor(UZBEKISTAN)
      .hasFixedHoliday("islamic.ID_UL_ADHA", JANUARY, 10).validBetween(Year.of(2006), Year.of(2006)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", DECEMBER, 30).validBetween(Year.of(2006), Year.of(2006)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", DECEMBER, 19).validBetween(Year.of(2007), Year.of(2007)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", SEPTEMBER, 21).validBetween(Year.of(2009), Year.of(2009)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", AUGUST, 31).validBetween(Year.of(2011), Year.of(2011)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", AUGUST, 9).validBetween(Year.of(2013), Year.of(2013)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", JULY, 18).validBetween(Year.of(2015), Year.of(2015)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", SEPTEMBER, 24).validBetween(Year.of(2015), Year.of(2015)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", SEPTEMBER, 12).validBetween(Year.of(2016), Year.of(2016)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", JUNE, 26).validBetween(Year.of(2017), Year.of(2017)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", JUNE, 5).validBetween(Year.of(2019), Year.of(2019))
      .check();
  }

  /**
   * In the years set per year, the calculated date must not appear next to the date of the resolution.
   */
  @ParameterizedTest
  @CsvSource({
    "islamic.ID_UL_ADHA, 2007-12-19",
    "islamic.ID_AL_FITR, 2009-09-21",
    "islamic.ID_AL_FITR, 2011-08-31",
    "islamic.ID_AL_FITR, 2013-08-09",
    "islamic.ID_AL_FITR, 2015-07-18",
    "islamic.ID_UL_ADHA, 2015-09-24",
    "islamic.ID_UL_ADHA, 2016-09-12",
    "islamic.ID_AL_FITR, 2017-06-26",
    "islamic.ID_AL_FITR, 2019-06-05"
  })
  void ensuresOnlyTheDateOfTheResolutionInTheYearsSetPerYear(final String propertiesKey, final LocalDate date) {
    assertThat(holidaysOf(date.getYear()))
      .filteredOn(holiday -> holiday.getPropertiesKey().equals(propertiesKey))
      .extracting(Holiday::getDate)
      .containsExactly(date);
  }

  @Test
  void ensuresTwoEidAlAdhaIn2006() {
    assertThat(holidaysOf(2006))
      .filteredOn(holiday -> holiday.getPropertiesKey().equals("islamic.ID_UL_ADHA"))
      .extracting(Holiday::getDate)
      .containsExactlyInAnyOrder(LocalDate.of(2006, JANUARY, 10), LocalDate.of(2006, DECEMBER, 30));
  }

  /**
   * Years with a resolution that is not on lex.uz but published by UzA, in which the calculated date is the date of the resolution.
   */
  @ParameterizedTest
  @CsvSource({
    "islamic.ID_UL_ADHA, 2011-11-06",
    "islamic.ID_AL_FITR, 2012-08-19",
    "islamic.ID_AL_FITR, 2014-07-28"
  })
  void ensuresCalculatedDateOfTheResolutionInTheOtherYears(final String propertiesKey, final LocalDate date) {
    assertThat(holidaysOf(date.getYear()))
      .filteredOn(holiday -> holiday.getPropertiesKey().equals(propertiesKey))
      .extracting(Holiday::getDate)
      .containsExactly(date);
  }

  /**
   * Labour Code 2022, Article 208, in force since 30 April 2023: a holiday on Saturday or Sunday gives the next Monday off.
   * 1 January 2023 was a Sunday before that date and stays where it is.
   */
  @ParameterizedTest
  @CsvSource({
    "NEW_YEAR, 2023-01-01",
    "TEACHERS_DAY, 2023-10-02",
    "islamic.ID_UL_ADHA, 2024-06-17",
    "INDEPENDENCE_DAY, 2024-09-02",
    "CONSTITUTION_DAY, 2024-12-09",
    "islamic.ID_AL_FITR, 2025-03-31",
    "INTERNATIONAL_WOMAN, 2026-03-09",
    "NOWRUZ, 2026-03-23",
    "REMEMBRANCE_AND_HONOUR, 2026-05-11"
  })
  void ensuresHolidaysOnTheWeekendMoveToMonday(final String propertiesKey, final LocalDate date) {
    assertThat(holidaysOf(date.getYear()))
      .filteredOn(holiday -> holiday.getPropertiesKey().equals(propertiesKey))
      .extracting(Holiday::getDate)
      .containsExactly(date);
  }

  private static Set<Holiday> holidaysOf(final int year) {
    return HolidayManager.getInstance(create(UZBEKISTAN)).getHolidays(Year.of(year));
  }
}
