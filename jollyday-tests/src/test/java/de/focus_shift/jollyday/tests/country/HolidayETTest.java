package de.focus_shift.jollyday.tests.country;

import de.focus_shift.jollyday.core.HolidayManager;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.ETHIOPIA;
import static de.focus_shift.jollyday.core.HolidayType.OBSERVANCE;
import static de.focus_shift.jollyday.core.ManagerParameters.create;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static org.assertj.core.api.Assertions.assertThat;

class HolidayETTest {

  @Test
  void ensuresHolidays() {
    assertFor(ETHIOPIA)
      .hasFixedHoliday("CHRISTMAS", JANUARY, 7).and()
      .hasFixedHoliday("VICTORY_ADWA", MARCH, 2).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("VICTORY", MAY, 5).and()
      .hasFixedHoliday("NATIONAL_DAY", MAY, 28).validTo(Year.of(2024)).and()
      .hasIslamicHoliday("RAMADAN", OBSERVANCE).and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasChristianHoliday("EASTER").and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasEthiopianOrthodoxHoliday("TIMKAT").and()
      .hasEthiopianOrthodoxHoliday("ENKUTATASH").and()
      .hasEthiopianOrthodoxHoliday("MESKEL")
      .check();
  }

  @Test
  void ensuresFirstOfJanuaryIsNoHoliday() {
    final HolidayManager holidayManager = HolidayManager.getInstance(create(ETHIOPIA));
    assertThat(holidayManager.isHoliday(LocalDate.of(2024, JANUARY, 1))).isFalse();
    assertThat(holidayManager.isHoliday(LocalDate.of(2026, JANUARY, 1))).isFalse();
  }
}
