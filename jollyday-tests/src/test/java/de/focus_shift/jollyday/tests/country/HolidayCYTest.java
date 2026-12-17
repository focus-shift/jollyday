package de.focus_shift.jollyday.tests.country;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayManager;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.CYPRUS;
import static de.focus_shift.jollyday.core.ManagerParameters.create;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.JUNE;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.OCTOBER;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

class HolidayCYTest {

  @Test
  void ensuresHolidays() {
    assertFor(CYPRUS)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("EPIPHANY", JANUARY, 6).and()
      .hasFixedHoliday("GREEK_INDEPENDENCE_DAY", MARCH, 25).and()
      .hasFixedHoliday("CYPRUS_NATIONAL_DAY", APRIL, 1).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("VIRGIN_MARY", AUGUST, 15).and()
      .hasFixedHoliday("CYPRUS_INDEPENDENCE_DAY", OCTOBER, 1).and()
      .hasFixedHoliday("OCHI", OCTOBER, 28).and()
      .hasFixedHoliday("CHRISTMAS_EVE", DECEMBER, 24).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasFixedHoliday("STEPHENS", DECEMBER, 26).and()
      .hasChristianHoliday("CLEAN_MONDAY").and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasChristianHoliday("EASTER_TUESDAY").and()
      .hasChristianHoliday("PENTECOST").and()
      .hasChristianHoliday("WHIT_MONDAY")
      .check();
  }

  @Test
  void ensuresEasterHolidaysFollowTheGreekOrthodoxEaster() {
    final HolidayManager holidayManager = HolidayManager.getInstance(create(CYPRUS));

    // Greek Orthodox Easter Sunday was 5 May 2024 (Western Easter: 31 March 2024)
    assertThat(holidayManager.getHolidays(Year.of(2024)))
      .filteredOn(holiday -> holiday.getPropertiesKey().startsWith("christian."))
      .extracting(Holiday::getPropertiesKey, Holiday::getDate)
      .containsExactlyInAnyOrder(
        tuple("christian.CLEAN_MONDAY", LocalDate.of(2024, MARCH, 18)),
        tuple("christian.GOOD_FRIDAY", LocalDate.of(2024, MAY, 3)),
        tuple("christian.EASTER_MONDAY", LocalDate.of(2024, MAY, 6)),
        tuple("christian.EASTER_TUESDAY", LocalDate.of(2024, MAY, 7)),
        tuple("christian.PENTECOST", LocalDate.of(2024, JUNE, 23)),
        tuple("christian.WHIT_MONDAY", LocalDate.of(2024, JUNE, 24))
      );

    // Central Bank of Cyprus, bank holidays 2026 (Greek Orthodox Easter Sunday: 12 April 2026)
    assertThat(holidayManager.getHolidays(Year.of(2026)))
      .filteredOn(holiday -> holiday.getPropertiesKey().startsWith("christian."))
      .extracting(Holiday::getPropertiesKey, Holiday::getDate)
      .containsExactlyInAnyOrder(
        tuple("christian.CLEAN_MONDAY", LocalDate.of(2026, FEBRUARY, 23)),
        tuple("christian.GOOD_FRIDAY", LocalDate.of(2026, APRIL, 10)),
        tuple("christian.EASTER_MONDAY", LocalDate.of(2026, APRIL, 13)),
        tuple("christian.EASTER_TUESDAY", LocalDate.of(2026, APRIL, 14)),
        tuple("christian.PENTECOST", LocalDate.of(2026, MAY, 31)),
        tuple("christian.WHIT_MONDAY", LocalDate.of(2026, JUNE, 1))
      );
  }
}
