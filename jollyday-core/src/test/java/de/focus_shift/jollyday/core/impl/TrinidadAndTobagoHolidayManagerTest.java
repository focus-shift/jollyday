package de.focus_shift.jollyday.core.impl;

import de.focus_shift.jollyday.core.Holiday;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static de.focus_shift.jollyday.core.HolidayType.BANK_HOLIDAY;
import static de.focus_shift.jollyday.core.HolidayType.OBSERVANCE;
import static de.focus_shift.jollyday.core.HolidayType.PUBLIC_HOLIDAY;
import static org.assertj.core.api.Assertions.assertThat;

class TrinidadAndTobagoHolidayManagerTest {

  @Test
  void skipsExistingPublicHolidaysAndSunday() {
    final LocalDate friday = LocalDate.of(2025, 5, 30);
    final LocalDate monday = friday.plusDays(3);
    final Set<Holiday> holidays = Set.of(
      new Holiday(friday, "HOLIDAY_1", PUBLIC_HOLIDAY),
      new Holiday(friday, "HOLIDAY_2", PUBLIC_HOLIDAY),
      new Holiday(friday.plusDays(1), "HOLIDAY_3", PUBLIC_HOLIDAY),
      new Holiday(monday, "BANK_HOLIDAY", BANK_HOLIDAY)
    );

    assertThat(TrinidadAndTobagoHolidayManager.withSubstituteHolidays(holidays))
      .containsAll(holidays)
      .contains(new Holiday(monday, "PUBLIC_HOLIDAY", PUBLIC_HOLIDAY))
      .hasSize(holidays.size() + 1);
  }

  @Test
  void onlyCountsPublicHolidaysTowardACollision() {
    final LocalDate date = LocalDate.of(2025, 5, 30);
    final Set<Holiday> holidays = Set.of(
      new Holiday(date, "HOLIDAY_1", PUBLIC_HOLIDAY),
      new Holiday(date, "OBSERVANCE", OBSERVANCE),
      new Holiday(date.plusDays(1), "BANK_HOLIDAY", BANK_HOLIDAY),
      new Holiday(date.plusDays(1), "OBSERVANCE", OBSERVANCE)
    );

    assertThat(TrinidadAndTobagoHolidayManager.withSubstituteHolidays(holidays))
      .containsExactlyInAnyOrderElementsOf(holidays);
  }
}
