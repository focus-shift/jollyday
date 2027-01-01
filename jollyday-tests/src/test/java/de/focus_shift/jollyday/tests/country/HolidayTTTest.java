package de.focus_shift.jollyday.tests.country;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayManager;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.TRINIDAD_AND_TOBAGO;
import static de.focus_shift.jollyday.core.HolidayType.PUBLIC_HOLIDAY;
import static de.focus_shift.jollyday.core.ManagerParameters.create;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.DayOfWeek.MONDAY;
import static java.time.DayOfWeek.SUNDAY;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.JANUARY;
import static java.time.Month.JUNE;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.SEPTEMBER;
import static org.assertj.core.api.Assertions.assertThat;

class HolidayTTTest {

  @Test
  void ensuresHolidays() {

    assertFor(TRINIDAD_AND_TOBAGO)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("SPIRITUAL_BAPTIST_SHOUTER_LIBERATION_DAY", MARCH, 30)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("INDIAN_ARRIVAL_DAY", MAY, 30)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("LABOUR_DAY", JUNE, 19)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("EMANCIPATION_DAY", AUGUST, 1)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("INDEPENDENCE_DAY", AUGUST, 31)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("REPUBLIC_DAY", SEPTEMBER, 24)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasFixedHoliday("BOXING_DAY", DECEMBER, 26)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .and()
      .hasChristianHoliday("GOOD_FRIDAY").and()
      .hasChristianHoliday("EASTER_MONDAY").and()
      .hasChristianHoliday("CORPUS_CHRISTI").and()
      .hasIslamicHoliday("ID_AL_FITR")
      .check();
  }

  @Test
  void observesCoincidentPublicHolidays() {
    final HolidayManager manager = HolidayManager.getInstance(create(TRINIDAD_AND_TOBAGO));
    final LocalDate collisionDate = LocalDate.of(2024, MAY, 30);
    final LocalDate substituteDate = collisionDate.plusDays(1);
    final Holiday substitute = new Holiday(substituteDate, "PUBLIC_HOLIDAY", PUBLIC_HOLIDAY);

    assertThat(manager.getHolidays(Year.of(2024), PUBLIC_HOLIDAY)).contains(
      new Holiday(collisionDate, "INDIAN_ARRIVAL_DAY", PUBLIC_HOLIDAY),
      new Holiday(collisionDate, "christian.CORPUS_CHRISTI", PUBLIC_HOLIDAY),
      substitute
    );
    assertThat(manager.getHolidays(substituteDate, substituteDate)).containsExactly(substitute);
    assertThat(manager.isHoliday(substituteDate, PUBLIC_HOLIDAY)).isTrue();
  }

  @Test
  void observesTheNextDayEvenWhenItIsSaturday() {
    final HolidayManager manager = HolidayManager.getInstance(create(TRINIDAD_AND_TOBAGO));
    assertThat(manager.isHoliday(LocalDate.of(2018, MARCH, 31), PUBLIC_HOLIDAY)).isTrue();
  }

  @Test
  void leavesTheDayAfterASingleHolidayUnchanged() {
    final HolidayManager manager = HolidayManager.getInstance(create(TRINIDAD_AND_TOBAGO));
    assertThat(manager.isHoliday(LocalDate.of(2023, MAY, 30), PUBLIC_HOLIDAY)).isTrue();
    assertThat(manager.isHoliday(LocalDate.of(2023, MAY, 31), PUBLIC_HOLIDAY)).isFalse();
  }
}
