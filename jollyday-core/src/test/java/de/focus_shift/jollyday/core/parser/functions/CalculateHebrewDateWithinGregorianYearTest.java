package de.focus_shift.jollyday.core.parser.functions;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Year;

import static de.focus_shift.jollyday.core.calendar.HebrewMonth.NISAN;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.TEVET;
import static de.focus_shift.jollyday.core.calendar.HebrewMonth.TISHREI;
import static org.assertj.core.api.Assertions.assertThat;

class CalculateHebrewDateWithinGregorianYearTest {

  @Test
  void ensuresDateAfterTishreiIsTakenFromTheHebrewYearStartingTheAutumnBefore() {
    assertThat(new CalculateHebrewDateWithinGregorianYear(NISAN, 15).apply(Year.of(2025)))
      .containsExactly(LocalDate.of(2025, 4, 13));
  }

  @Test
  void ensuresTishreiIsTakenFromTheHebrewYearStartingInTheAutumn() {
    assertThat(new CalculateHebrewDateWithinGregorianYear(TISHREI, 1).apply(Year.of(2025)))
      .containsExactly(LocalDate.of(2025, 9, 23));
  }

  @Test
  void ensuresDatesAroundTheTurnOfTheGregorianYearAreFoundOnce() {
    // 1 Tevet 5785 was 2025-01-01, 1 Tevet 5786 was 2025-12-21
    assertThat(new CalculateHebrewDateWithinGregorianYear(TEVET, 1).apply(Year.of(2025)))
      .containsExactly(LocalDate.of(2025, 1, 1), LocalDate.of(2025, 12, 21));
  }

  @Test
  void ensuresDatesAreFoundWhenTheNewYearHasDriftedIntoJanuary() {
    // 1 Tishrei 30000 is 26240-01-09, and 30000 is a 353-day year, so 1 Tishrei 30001 falls in the same year
    assertThat(new CalculateHebrewDateWithinGregorianYear(TISHREI, 1).apply(Year.of(26_240)))
      .containsExactly(LocalDate.of(26_240, 1, 9), LocalDate.of(26_240, 12, 28));
  }

  @Test
  void ensuresNothingOutsideTheSupportedRange() {
    assertThat(new CalculateHebrewDateWithinGregorianYear(TISHREI, 1).apply(Year.of(-5000))).isEmpty();
    assertThat(new CalculateHebrewDateWithinGregorianYear(TISHREI, 1).apply(Year.of(200_000))).isEmpty();
  }
}
