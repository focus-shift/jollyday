package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.VIETNAM;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;
import static java.time.Month.SEPTEMBER;

class HolidayVNTest {

  @Test
  void ensuresHolidays() {

    assertFor(VIETNAM)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("UNIFICATION", APRIL, 30).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("WAR_INVALIDS_AND_MARTYRS_DAY", JULY, 27).validFrom(Year.of(2027)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 2).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", FEBRUARY, 10).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", FEBRUARY, 11).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 12).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("SECOND_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 13).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("THIRD_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 14).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 15).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 16).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", JANUARY, 31).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 1).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("SECOND_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 2).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("THIRD_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 3).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 4).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", JANUARY, 20).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", JANUARY, 21).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", JANUARY, 22).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("SECOND_DAY_OF_LUNAR_NEW_YEAR", JANUARY, 23).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("THIRD_DAY_OF_LUNAR_NEW_YEAR", JANUARY, 24).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", JANUARY, 25).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", JANUARY, 26).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", FEBRUARY, 8).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", FEBRUARY, 9).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 10).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("SECOND_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 11).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("THIRD_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 12).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 13).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 14).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", JANUARY, 27).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", JANUARY, 28).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", JANUARY, 29).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("SECOND_DAY_OF_LUNAR_NEW_YEAR", JANUARY, 30).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("THIRD_DAY_OF_LUNAR_NEW_YEAR", JANUARY, 31).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", FEBRUARY, 16).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 17).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("SECOND_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 18).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("THIRD_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 19).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 20).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", FEBRUARY, 4).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("DAY_PRECEDING_LUNAR_NEW_YEAR", FEBRUARY, 5).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 6).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("SECOND_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 7).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("THIRD_DAY_OF_LUNAR_NEW_YEAR", FEBRUARY, 8).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 9).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("LUNAR_NEW_YEARS_DAY", FEBRUARY, 10).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("HUNG_KINGS_DAY", APRIL, 26).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("HUNG_KINGS_DAY", APRIL, 27).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("HUNG_KINGS_DAY", APRIL, 16).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 3).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 1).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 1).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 4).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 3).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 1).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 1).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("NATIONAL_DAY", SEPTEMBER, 3).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("CULTURE_DAY", NOVEMBER, 24).validFrom(Year.of(2026))
      .check();
  }
}
