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
}
