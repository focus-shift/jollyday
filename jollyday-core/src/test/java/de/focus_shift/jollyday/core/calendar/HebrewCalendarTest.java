package de.focus_shift.jollyday.core.calendar;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.time.api.constraints.DateRange;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Set;

import static de.focus_shift.jollyday.core.calendar.HebrewMonth.ADAR;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.ADAR_II;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.CHESHVAN;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.ELUL;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.IYAR;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.KISLEV;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.NISAN;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.TISHREI;
import static java.time.DayOfWeek.SATURDAY;
import static java.time.DayOfWeek.SUNDAY;
import static java.time.DayOfWeek.THURSDAY;
import static java.time.DayOfWeek.TUESDAY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class HebrewCalendarTest {

  /**
   * The fourteen possible year types: the weekday of Rosh Hashanah and the length of the year.
   */
  private static final Set<String> YEAR_TYPES = Set.of(
    "MONDAY/353", "MONDAY/355", "TUESDAY/354", "THURSDAY/354", "THURSDAY/355", "SATURDAY/353", "SATURDAY/355",
    "MONDAY/383", "MONDAY/385", "TUESDAY/384", "THURSDAY/383", "THURSDAY/385", "SATURDAY/383", "SATURDAY/385"
  );

  @ParameterizedTest
  @CsvFileSource(resources = "/de/focus_shift/jollyday/core/calendar/rosh-hashanah.csv", numLinesToSkip = 1)
  void ensureRoshHashanahForEachYear(final int year, final LocalDate expected) {
    assertThat(HebrewCalendar.toGregorian(year, TISHREI, 1)).isEqualTo(expected);
    assertThat(HebrewCalendar.toHebrew(expected)).isEqualTo(new HebrewDate(year, TISHREI, 1));
  }

  /**
   * One year of each of the fourteen types, which between them exercise every postponement rule and every
   * combination of Cheshvan and Kislev lengths. Generated with ICU4J.
   */
  @ParameterizedTest
  @CsvSource({
    // 5700 THURSDAY/385 leap
    "5700,CHESHVAN,29,1939-11-11",
    "5700,KISLEV,1,1939-11-13",
    "5700,TEVET,1,1939-12-13",
    "5700,ADAR,1,1940-02-10",
    "5700,ADAR,30,1940-03-10",
    "5700,ADAR_II,14,1940-03-24",
    "5700,NISAN,15,1940-04-23",
    "5700,IYAR,5,1940-05-13",
    "5700,ELUL,29,1940-10-02",
    // 5701 THURSDAY/354
    "5701,CHESHVAN,29,1940-11-30",
    "5701,KISLEV,1,1940-12-01",
    "5701,TEVET,1,1940-12-31",
    "5701,ADAR,14,1941-03-13",
    "5701,NISAN,15,1941-04-12",
    "5701,IYAR,5,1941-05-02",
    "5701,ELUL,29,1941-09-21",
    // 5702 MONDAY/355
    "5702,CHESHVAN,29,1941-11-19",
    "5702,KISLEV,1,1941-11-21",
    "5702,TEVET,1,1941-12-21",
    "5702,ADAR,14,1942-03-03",
    "5702,NISAN,15,1942-04-02",
    "5702,IYAR,5,1942-04-22",
    "5702,ELUL,29,1942-09-11",
    // 5703 SATURDAY/383 leap
    "5703,CHESHVAN,29,1942-11-09",
    "5703,KISLEV,1,1942-11-10",
    "5703,TEVET,1,1942-12-09",
    "5703,ADAR,1,1943-02-06",
    "5703,ADAR,30,1943-03-07",
    "5703,ADAR_II,14,1943-03-21",
    "5703,NISAN,15,1943-04-20",
    "5703,IYAR,5,1943-05-10",
    "5703,ELUL,29,1943-09-29",
    // 5708 MONDAY/385 leap
    "5708,CHESHVAN,29,1947-11-12",
    "5708,KISLEV,1,1947-11-14",
    "5708,TEVET,1,1947-12-14",
    "5708,ADAR,1,1948-02-11",
    "5708,ADAR,30,1948-03-11",
    "5708,ADAR_II,14,1948-03-25",
    "5708,NISAN,15,1948-04-24",
    "5708,IYAR,5,1948-05-14",
    "5708,ELUL,29,1948-10-03",
    // 5710 SATURDAY/353
    "5710,CHESHVAN,29,1949-11-21",
    "5710,KISLEV,1,1949-11-22",
    "5710,TEVET,1,1949-12-21",
    "5710,ADAR,14,1950-03-03",
    "5710,NISAN,15,1950-04-02",
    "5710,IYAR,5,1950-04-22",
    "5710,ELUL,29,1950-09-11",
    // 5711 TUESDAY/384 leap
    "5711,CHESHVAN,29,1950-11-09",
    "5711,KISLEV,1,1950-11-10",
    "5711,TEVET,1,1950-12-10",
    "5711,ADAR,1,1951-02-07",
    "5711,ADAR,30,1951-03-08",
    "5711,ADAR_II,14,1951-03-22",
    "5711,NISAN,15,1951-04-21",
    "5711,IYAR,5,1951-05-11",
    "5711,ELUL,29,1951-09-30",
    // 5713 SATURDAY/355
    "5713,CHESHVAN,29,1952-11-17",
    "5713,KISLEV,1,1952-11-19",
    "5713,TEVET,1,1952-12-19",
    "5713,ADAR,14,1953-03-01",
    "5713,NISAN,15,1953-03-31",
    "5713,IYAR,5,1953-04-20",
    "5713,ELUL,29,1953-09-09",
    // 5714 THURSDAY/383 leap
    "5714,CHESHVAN,29,1953-11-07",
    "5714,KISLEV,1,1953-11-08",
    "5714,TEVET,1,1953-12-07",
    "5714,ADAR,1,1954-02-04",
    "5714,ADAR,30,1954-03-05",
    "5714,ADAR_II,14,1954-03-19",
    "5714,NISAN,15,1954-04-18",
    "5714,IYAR,5,1954-05-08",
    "5714,ELUL,29,1954-09-27",
    // 5715 TUESDAY/354
    "5715,CHESHVAN,29,1954-11-25",
    "5715,KISLEV,1,1954-11-26",
    "5715,TEVET,1,1954-12-26",
    "5715,ADAR,14,1955-03-08",
    "5715,NISAN,15,1955-04-07",
    "5715,IYAR,5,1955-04-27",
    "5715,ELUL,29,1955-09-16",
    // 5719 MONDAY/383 leap
    "5719,CHESHVAN,29,1958-11-12",
    "5719,KISLEV,1,1958-11-13",
    "5719,TEVET,1,1958-12-12",
    "5719,ADAR,1,1959-02-09",
    "5719,ADAR,30,1959-03-10",
    "5719,ADAR_II,14,1959-03-24",
    "5719,NISAN,15,1959-04-23",
    "5719,IYAR,5,1959-05-13",
    "5719,ELUL,29,1959-10-02",
    // 5726 MONDAY/353
    "5726,CHESHVAN,29,1965-11-24",
    "5726,KISLEV,1,1965-11-25",
    "5726,TEVET,1,1965-12-24",
    "5726,ADAR,14,1966-03-06",
    "5726,NISAN,15,1966-04-05",
    "5726,IYAR,5,1966-04-25",
    "5726,ELUL,29,1966-09-14",
    // 5734 THURSDAY/355
    "5734,CHESHVAN,29,1973-11-24",
    "5734,KISLEV,1,1973-11-26",
    "5734,TEVET,1,1973-12-26",
    "5734,ADAR,14,1974-03-08",
    "5734,NISAN,15,1974-04-07",
    "5734,IYAR,5,1974-04-27",
    "5734,ELUL,29,1974-09-16",
    // 5736 SATURDAY/385 leap
    "5736,CHESHVAN,29,1975-11-03",
    "5736,KISLEV,1,1975-11-05",
    "5736,TEVET,1,1975-12-05",
    "5736,ADAR,1,1976-02-02",
    "5736,ADAR,30,1976-03-02",
    "5736,ADAR_II,14,1976-03-16",
    "5736,NISAN,15,1976-04-15",
    "5736,IYAR,5,1976-05-05",
    "5736,ELUL,29,1976-09-24",
  })
  void ensureDatesInEachYearType(final int year, final HebrewMonth month, final int day, final LocalDate expected) {
    assertThat(HebrewCalendar.toGregorian(year, month, day)).isEqualTo(expected);
    assertThat(HebrewCalendar.toHebrew(expected)).isEqualTo(new HebrewDate(year, month, day));
  }

  @Test
  void ensureIsraeliDeclarationOfIndependence() {
    assertThat(HebrewCalendar.toGregorian(5708, IYAR, 5)).isEqualTo(LocalDate.of(1948, 5, 14));
  }

  @Test
  void ensureYearAndGregorianYearBoundaries() {
    assertThat(HebrewCalendar.toHebrew(LocalDate.of(2025, 9, 22))).isEqualTo(new HebrewDate(5785, ELUL, 29));
    assertThat(HebrewCalendar.toHebrew(LocalDate.of(2025, 9, 23))).isEqualTo(new HebrewDate(5786, TISHREI, 1));
    assertThat(HebrewCalendar.toHebrew(LocalDate.of(2025, 12, 31)).year()).isEqualTo(5786);
    assertThat(HebrewCalendar.toHebrew(LocalDate.of(2026, 1, 1)).year()).isEqualTo(5786);
  }

  @ParameterizedTest
  @CsvSource({
    "5784, true",
    "5785, false",
    "5786, false",
    "5787, true",
    "5790, true",
    "5793, true",
    "5795, true",
    "5798, true",
    "5801, true",
    "5802, false",
    "5803, true",
  })
  void ensureLeapYears(final int year, final boolean leap) {
    assertThat(HebrewCalendar.isLeapYear(year)).isEqualTo(leap);
  }

  @Test
  void ensureMonthLengthsFollowTheYearType() {
    // 5726 is deficient (353 days), 5715 regular (354), 5734 complete (355)
    assertThat(HebrewCalendar.lengthOfMonth(5726, CHESHVAN)).isEqualTo(29);
    assertThat(HebrewCalendar.lengthOfMonth(5726, KISLEV)).isEqualTo(29);
    assertThat(HebrewCalendar.lengthOfMonth(5715, CHESHVAN)).isEqualTo(29);
    assertThat(HebrewCalendar.lengthOfMonth(5715, KISLEV)).isEqualTo(30);
    assertThat(HebrewCalendar.lengthOfMonth(5734, CHESHVAN)).isEqualTo(30);
    assertThat(HebrewCalendar.lengthOfMonth(5734, KISLEV)).isEqualTo(30);
    // Adar has 30 days as Adar I in a leap year, 29 otherwise
    assertThat(HebrewCalendar.lengthOfMonth(5784, ADAR)).isEqualTo(30);
    assertThat(HebrewCalendar.lengthOfMonth(5784, ADAR_II)).isEqualTo(29);
    assertThat(HebrewCalendar.lengthOfMonth(5785, ADAR)).isEqualTo(29);
  }

  @Test
  void ensureAdarIIDoesNotExistInACommonYear() {
    assertThatThrownBy(() -> new HebrewDate(5785, ADAR_II, 1)).isInstanceOf(DateTimeException.class);
    assertThatThrownBy(() -> HebrewCalendar.lengthOfMonth(5785, ADAR_II)).isInstanceOf(DateTimeException.class);
  }

  @Test
  void ensureInvalidDaysAreRejected() {
    assertThatThrownBy(() -> new HebrewDate(5726, CHESHVAN, 30)).isInstanceOf(DateTimeException.class);
    assertThatThrownBy(() -> new HebrewDate(5726, KISLEV, 30)).isInstanceOf(DateTimeException.class);
    assertThatThrownBy(() -> new HebrewDate(5786, NISAN, 0)).isInstanceOf(DateTimeException.class);
    assertThatThrownBy(() -> new HebrewDate(5786, IYAR, 30)).isInstanceOf(DateTimeException.class);
    assertThatThrownBy(() -> new HebrewDate(0, TISHREI, 1)).isInstanceOf(DateTimeException.class);
    assertThatThrownBy(() -> new HebrewDate(5786, null, 1)).isInstanceOf(DateTimeException.class);
  }

  @Test
  void ensureSupportedRangeIsEnforced() {
    assertThat(HebrewCalendar.MIN_DATE).isEqualTo(LocalDate.of(-3760, 9, 7));
    assertThat(HebrewCalendar.toHebrew(HebrewCalendar.MIN_DATE)).isEqualTo(new HebrewDate(1, TISHREI, 1));
    assertThat(HebrewCalendar.toHebrew(HebrewCalendar.MAX_DATE)).isEqualTo(new HebrewDate(100_000, ELUL, 29));
    assertThatThrownBy(() -> HebrewCalendar.toHebrew(HebrewCalendar.MIN_DATE.minusDays(1))).isInstanceOf(DateTimeException.class);
    assertThatThrownBy(() -> HebrewCalendar.toHebrew(HebrewCalendar.MAX_DATE.plusDays(1))).isInstanceOf(DateTimeException.class);
    assertThatThrownBy(() -> HebrewCalendar.toHebrew(LocalDate.MIN)).isInstanceOf(DateTimeException.class);
    assertThatThrownBy(() -> HebrewCalendar.toHebrew(LocalDate.MAX)).isInstanceOf(DateTimeException.class);
  }

  /**
   * 1 Tishrei drifts through the gregorian year over the supported range, so the year boundary has to be found
   * without assuming it is in September or October.
   */
  @Property
  void ensureYearBoundariesAcrossTheWholeRange(@ForAll @IntRange(min = 2, max = 100_000) final int year) {
    final LocalDate newYear = HebrewCalendar.toGregorian(year, TISHREI, 1);
    assertThat(HebrewCalendar.toHebrew(newYear)).isEqualTo(new HebrewDate(year, TISHREI, 1));
    assertThat(HebrewCalendar.toHebrew(newYear.minusDays(1))).isEqualTo(new HebrewDate(year - 1, ELUL, 29));
  }

  @Test
  void ensureYearBoundariesWhereNewYearIsFarFromSeptember() {
    assertThat(HebrewCalendar.toGregorian(30_000, TISHREI, 1)).isEqualTo(LocalDate.of(26_240, 1, 9));
    assertThat(HebrewCalendar.toHebrew(LocalDate.of(26_240, 1, 8))).isEqualTo(new HebrewDate(29_999, ELUL, 29));
    assertThat(HebrewCalendar.toHebrew(LocalDate.of(26_240, 1, 9))).isEqualTo(new HebrewDate(30_000, TISHREI, 1));
  }

  @Property
  void ensureConversionRoundTrips(@ForAll @DateRange(min = "1600-01-01", max = "2600-12-31") final LocalDate date) {
    assertThat(HebrewCalendar.toGregorian(HebrewCalendar.toHebrew(date))).isEqualTo(date);
  }

  @Property
  void ensureConsecutiveDaysAreConsecutive(@ForAll @DateRange(min = "1600-01-01", max = "2600-12-31") final LocalDate date) {
    final HebrewDate today = HebrewCalendar.toHebrew(date);
    final HebrewDate tomorrow = HebrewCalendar.toHebrew(date.plusDays(1));
    if (tomorrow.day() == 1) {
      assertThat(today.day()).isEqualTo(HebrewCalendar.lengthOfMonth(today.year(), today.month()));
    } else {
      assertThat(tomorrow).isEqualTo(new HebrewDate(today.year(), today.month(), today.day() + 1));
    }
  }

  @Property
  void ensureEveryYearIsOfAValidType(@ForAll @IntRange(min = 1, max = 99_999) final int year) {
    final DayOfWeek roshHashanah = HebrewCalendar.toGregorian(year, TISHREI, 1).getDayOfWeek();
    assertThat(roshHashanah + "/" + HebrewCalendar.lengthOfYear(year)).isIn(YEAR_TYPES);
    assertThat(HebrewCalendar.isLeapYear(year)).isEqualTo(HebrewCalendar.lengthOfYear(year) > 380);
  }

  @Property
  void ensureYearsFollowEachOther(@ForAll @IntRange(min = 1, max = 99_999) final int year) {
    final LocalDate newYear = HebrewCalendar.toGregorian(year, TISHREI, 1);
    assertThat(HebrewCalendar.toGregorian(year + 1, TISHREI, 1)).isEqualTo(newYear.plusDays(HebrewCalendar.lengthOfYear(year)));
  }

  @Property
  void ensurePesachNeverFallsOnMondayWednesdayOrFriday(@ForAll @IntRange(min = 1, max = 99_999) final int year) {
    assertThat(HebrewCalendar.toGregorian(year, NISAN, 15).getDayOfWeek()).isIn(SUNDAY, TUESDAY, THURSDAY, SATURDAY);
  }
}
