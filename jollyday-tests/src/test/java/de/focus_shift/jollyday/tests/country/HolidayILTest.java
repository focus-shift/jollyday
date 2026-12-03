package de.focus_shift.jollyday.tests.country;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayManager;
import de.focus_shift.jollyday.core.ManagerParameters;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Year;
import java.util.stream.IntStream;

import static de.focus_shift.jollyday.core.HolidayCalendar.ISRAEL;
import static de.focus_shift.jollyday.core.HolidayType.OBSERVANCE;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.DayOfWeek.FRIDAY;
import static java.time.DayOfWeek.MONDAY;
import static java.time.DayOfWeek.SATURDAY;
import static java.time.DayOfWeek.SUNDAY;
import static java.time.DayOfWeek.THURSDAY;
import static org.assertj.core.api.Assertions.assertThat;

class HolidayILTest {

  private static final Year YEAR_TO = Year.of(2173);

  private final HolidayManager holidayManager = HolidayManager.getInstance(ManagerParameters.create(ISRAEL));

  @Test
  void ensuresHolidays() {
    assertFor(ISRAEL)
      .hasHebrewHoliday("ROSH_HASHANAH").validBetween(Year.of(1948), YEAR_TO).and()
      .hasHebrewHoliday("ROSH_HASHANAH_2").validBetween(Year.of(1948), YEAR_TO).and()
      .hasHebrewHoliday("YOM_KIPPUR").validBetween(Year.of(1948), YEAR_TO).and()
      .hasHebrewHoliday("SUKKOT").validBetween(Year.of(1948), YEAR_TO).and()
      .hasHebrewHoliday("SHEMINI_ATZERET").validBetween(Year.of(1948), YEAR_TO).and()
      .hasHebrewHoliday("PESACH").validBetween(Year.of(1949), YEAR_TO).and()
      .hasHebrewHoliday("PESACH_7").validBetween(Year.of(1949), YEAR_TO).and()
      .hasHebrewHoliday("SHAVUOT").validBetween(Year.of(1949), YEAR_TO).and()
      .hasHebrewHoliday("INDEPENDENCE_DAY").validBetween(Year.of(1949), YEAR_TO).and()
      .hasHebrewHoliday("MEMORIAL_DAY", OBSERVANCE).validBetween(Year.of(1951), YEAR_TO).and()
      .hasHebrewHoliday("HOLOCAUST_REMEMBRANCE_DAY", OBSERVANCE).validBetween(Year.of(1951), YEAR_TO).and()
      .hasHebrewHoliday("TISHA_BAV", OBSERVANCE).validBetween(Year.of(1948), YEAR_TO)
      .check();
  }

  /**
   * Every holiday from 2021 to 2031, as listed by Google's Israeli holiday calendars, including the moved ones.
   */
  @ParameterizedTest
  @CsvSource({
    "2021-03-28,PESACH",
    "2021-04-03,PESACH_7",
    "2021-04-08,HOLOCAUST_REMEMBRANCE_DAY",
    "2021-04-14,MEMORIAL_DAY",
    "2021-04-15,INDEPENDENCE_DAY",
    "2021-05-17,SHAVUOT",
    "2021-07-18,TISHA_BAV",
    "2021-09-07,ROSH_HASHANAH",
    "2021-09-08,ROSH_HASHANAH_2",
    "2021-09-16,YOM_KIPPUR",
    "2021-09-21,SUKKOT",
    "2021-09-28,SHEMINI_ATZERET",
    "2022-04-16,PESACH",
    "2022-04-22,PESACH_7",
    "2022-04-28,HOLOCAUST_REMEMBRANCE_DAY",
    "2022-05-04,MEMORIAL_DAY",
    "2022-05-05,INDEPENDENCE_DAY",
    "2022-06-05,SHAVUOT",
    "2022-08-07,TISHA_BAV",
    "2022-09-26,ROSH_HASHANAH",
    "2022-09-27,ROSH_HASHANAH_2",
    "2022-10-05,YOM_KIPPUR",
    "2022-10-10,SUKKOT",
    "2022-10-17,SHEMINI_ATZERET",
    "2023-04-06,PESACH",
    "2023-04-12,PESACH_7",
    "2023-04-18,HOLOCAUST_REMEMBRANCE_DAY",
    "2023-04-25,MEMORIAL_DAY",
    "2023-04-26,INDEPENDENCE_DAY",
    "2023-05-26,SHAVUOT",
    "2023-07-27,TISHA_BAV",
    "2023-09-16,ROSH_HASHANAH",
    "2023-09-17,ROSH_HASHANAH_2",
    "2023-09-25,YOM_KIPPUR",
    "2023-09-30,SUKKOT",
    "2023-10-07,SHEMINI_ATZERET",
    "2024-04-23,PESACH",
    "2024-04-29,PESACH_7",
    "2024-05-06,HOLOCAUST_REMEMBRANCE_DAY",
    "2024-05-13,MEMORIAL_DAY",
    "2024-05-14,INDEPENDENCE_DAY",
    "2024-06-12,SHAVUOT",
    "2024-08-13,TISHA_BAV",
    "2024-10-03,ROSH_HASHANAH",
    "2024-10-04,ROSH_HASHANAH_2",
    "2024-10-12,YOM_KIPPUR",
    "2024-10-17,SUKKOT",
    "2024-10-24,SHEMINI_ATZERET",
    "2025-04-13,PESACH",
    "2025-04-19,PESACH_7",
    "2025-04-24,HOLOCAUST_REMEMBRANCE_DAY",
    "2025-04-30,MEMORIAL_DAY",
    "2025-05-01,INDEPENDENCE_DAY",
    "2025-06-02,SHAVUOT",
    "2025-08-03,TISHA_BAV",
    "2025-09-23,ROSH_HASHANAH",
    "2025-09-24,ROSH_HASHANAH_2",
    "2025-10-02,YOM_KIPPUR",
    "2025-10-07,SUKKOT",
    "2025-10-14,SHEMINI_ATZERET",
    "2026-04-02,PESACH",
    "2026-04-08,PESACH_7",
    "2026-04-14,HOLOCAUST_REMEMBRANCE_DAY",
    "2026-04-21,MEMORIAL_DAY",
    "2026-04-22,INDEPENDENCE_DAY",
    "2026-05-22,SHAVUOT",
    "2026-07-23,TISHA_BAV",
    "2026-09-12,ROSH_HASHANAH",
    "2026-09-13,ROSH_HASHANAH_2",
    "2026-09-21,YOM_KIPPUR",
    "2026-09-26,SUKKOT",
    "2026-10-03,SHEMINI_ATZERET",
    "2027-04-22,PESACH",
    "2027-04-28,PESACH_7",
    "2027-05-04,HOLOCAUST_REMEMBRANCE_DAY",
    "2027-05-11,MEMORIAL_DAY",
    "2027-05-12,INDEPENDENCE_DAY",
    "2027-06-11,SHAVUOT",
    "2027-08-12,TISHA_BAV",
    "2027-10-02,ROSH_HASHANAH",
    "2027-10-03,ROSH_HASHANAH_2",
    "2027-10-11,YOM_KIPPUR",
    "2027-10-16,SUKKOT",
    "2027-10-23,SHEMINI_ATZERET",
    "2028-04-11,PESACH",
    "2028-04-17,PESACH_7",
    "2028-04-24,HOLOCAUST_REMEMBRANCE_DAY",
    "2028-05-01,MEMORIAL_DAY",
    "2028-05-02,INDEPENDENCE_DAY",
    "2028-05-31,SHAVUOT",
    "2028-08-01,TISHA_BAV",
    "2028-09-21,ROSH_HASHANAH",
    "2028-09-22,ROSH_HASHANAH_2",
    "2028-09-30,YOM_KIPPUR",
    "2028-10-05,SUKKOT",
    "2028-10-12,SHEMINI_ATZERET",
    "2029-03-31,PESACH",
    "2029-04-06,PESACH_7",
    "2029-04-12,HOLOCAUST_REMEMBRANCE_DAY",
    "2029-04-18,MEMORIAL_DAY",
    "2029-04-19,INDEPENDENCE_DAY",
    "2029-05-20,SHAVUOT",
    "2029-07-22,TISHA_BAV",
    "2029-09-10,ROSH_HASHANAH",
    "2029-09-11,ROSH_HASHANAH_2",
    "2029-09-19,YOM_KIPPUR",
    "2029-09-24,SUKKOT",
    "2029-10-01,SHEMINI_ATZERET",
    "2030-04-18,PESACH",
    "2030-04-24,PESACH_7",
    "2030-04-30,HOLOCAUST_REMEMBRANCE_DAY",
    "2030-05-07,MEMORIAL_DAY",
    "2030-05-08,INDEPENDENCE_DAY",
    "2030-06-07,SHAVUOT",
    "2030-08-08,TISHA_BAV",
    "2030-09-28,ROSH_HASHANAH",
    "2030-09-29,ROSH_HASHANAH_2",
    "2030-10-07,YOM_KIPPUR",
    "2030-10-12,SUKKOT",
    "2030-10-19,SHEMINI_ATZERET",
    "2031-04-08,PESACH",
    "2031-04-14,PESACH_7",
    "2031-04-21,HOLOCAUST_REMEMBRANCE_DAY",
    "2031-04-28,MEMORIAL_DAY",
    "2031-04-29,INDEPENDENCE_DAY",
    "2031-05-28,SHAVUOT",
    "2031-07-29,TISHA_BAV",
    "2031-09-18,ROSH_HASHANAH",
    "2031-09-19,ROSH_HASHANAH_2",
    "2031-09-27,YOM_KIPPUR",
    "2031-10-02,SUKKOT",
    "2031-10-09,SHEMINI_ATZERET",
  })
  void ensuresDatesMatchPublishedCalendars(final LocalDate date, final String type) {
    assertThat(holidayManager.getHolidays(Year.of(date.getYear())))
      .filteredOn(holiday -> holiday.getPropertiesKey().equals("hebrew." + type))
      .extracting(Holiday::getDate)
      .containsExactly(date);
  }

  @Test
  void ensuresTwelveHolidaysEachYear() {
    IntStream.rangeClosed(1951, 2173).forEach(year ->
      assertThat(holidayManager.getHolidays(Year.of(year))).as("holidays in %d", year).hasSize(12));
  }

  @Test
  void ensuresIndependenceDayMovesAwayFromShabbatAndSinceTwoThousandFourFromMonday() {
    IntStream.rangeClosed(1949, 2173).forEach(year -> {
      final DayOfWeek weekday = dateOf("INDEPENDENCE_DAY", year).getDayOfWeek();
      assertThat(weekday).as("Independence Day %d", year).isNotIn(FRIDAY, SATURDAY);
      if (year >= 2004) {
        assertThat(weekday).as("Independence Day %d", year).isNotEqualTo(MONDAY);
      }
    });
    // 5 Iyar 5757 was a Monday, before the rule changed
    assertThat(dateOf("INDEPENDENCE_DAY", 1997)).isEqualTo(LocalDate.of(1997, 5, 12));
    assertThat(dateOf("MEMORIAL_DAY", 1997)).isEqualTo(LocalDate.of(1997, 5, 11));
    // 5 Iyar 5764 was a Monday, the first year it moved to Tuesday
    assertThat(dateOf("INDEPENDENCE_DAY", 2004)).isEqualTo(LocalDate.of(2004, 4, 27));
    assertThat(dateOf("MEMORIAL_DAY", 2004)).isEqualTo(LocalDate.of(2004, 4, 26));
  }

  @Test
  void ensuresMemorialDayIsTheDayBeforeIndependenceDay() {
    IntStream.rangeClosed(1951, 2173).forEach(year ->
      assertThat(dateOf("MEMORIAL_DAY", year)).as("Memorial Day %d", year).isEqualTo(dateOf("INDEPENDENCE_DAY", year).minusDays(1)));
  }

  @Test
  void ensuresHolocaustRemembranceDayAndTishaBavStayOffShabbat() {
    IntStream.rangeClosed(1951, 2173).forEach(year -> {
      assertThat(dateOf("HOLOCAUST_REMEMBRANCE_DAY", year).getDayOfWeek()).as("Holocaust Remembrance Day %d", year).isNotIn(FRIDAY, SATURDAY, SUNDAY);
      assertThat(dateOf("TISHA_BAV", year).getDayOfWeek()).as("Tisha B'Av %d", year).isNotEqualTo(SATURDAY);
    });
  }

  @Test
  void ensuresRoshHashanahNeverFallsOnSundayWednesdayOrFriday() {
    IntStream.rangeClosed(1948, 2173).forEach(year ->
      assertThat(dateOf("ROSH_HASHANAH", year).getDayOfWeek()).as("Rosh Hashanah %d", year)
        .isIn(MONDAY, DayOfWeek.TUESDAY, THURSDAY, SATURDAY));
  }

  private LocalDate dateOf(final String type, final int year) {
    return holidayManager.getHolidays(Year.of(year)).stream()
      .filter(holiday -> holiday.getPropertiesKey().equals("hebrew." + type))
      .map(Holiday::getDate)
      .findFirst()
      .orElseThrow();
  }
}
