package de.focus_shift.jollyday.core.parser.impl;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayType;
import de.focus_shift.jollyday.core.spi.HebrewHolidayConfiguration;
import de.focus_shift.jollyday.core.spi.HebrewHolidayConfiguration.HebrewHolidayType;
import de.focus_shift.jollyday.core.spi.HolidayConfigurations;
import de.focus_shift.jollyday.core.spi.Movable;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Optional;

import static de.focus_shift.jollyday.core.spi.HebrewHolidayConfiguration.HebrewHolidayType.INDEPENDENCE_DAY;
import static de.focus_shift.jollyday.core.spi.Limited.YearCycle.EVERY_YEAR;
import static java.time.DayOfWeek.SATURDAY;
import static java.time.DayOfWeek.THURSDAY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HebrewHolidayParserTest {

  @Mock
  private HolidayConfigurations holidays;

  private final HebrewHolidayParser sut = new HebrewHolidayParser();

  /**
   * The dates themselves in 2025, before any moving condition applies.
   */
  @ParameterizedTest
  @CsvSource({
    "ROSH_HASHANAH, 2025-09-23",
    "ROSH_HASHANAH_2, 2025-09-24",
    "YOM_KIPPUR, 2025-10-02",
    "SUKKOT, 2025-10-07",
    "SHEMINI_ATZERET, 2025-10-14",
    "PESACH, 2025-04-13",
    "PESACH_7, 2025-04-19",
    "HOLOCAUST_REMEMBRANCE_DAY, 2025-04-25",
    "MEMORIAL_DAY, 2025-05-02",
    "INDEPENDENCE_DAY, 2025-05-03",
    "SHAVUOT, 2025-06-02",
    "TISHA_BAV, 2025-08-03",
  })
  void ensureThatAllHebrewHolidayTypesProvideAHoliday(final HebrewHolidayType type, final LocalDate expected) {
    when(holidays.hebrewHolidays()).thenReturn(List.of(hebrewHoliday(type, null, null, List.of())));

    final List<Holiday> calculated = sut.parse(Year.of(2025), holidays);
    assertThat(calculated).hasSize(1);
    assertThat(calculated.get(0).getPropertiesKey()).isEqualTo(type.name());
    assertThat(calculated.get(0).getDate()).isEqualTo(expected);
  }

  @Test
  void ensureThatEveryTypeHasADate() {
    for (final HebrewHolidayType type : HebrewHolidayType.values()) {
      when(holidays.hebrewHolidays()).thenReturn(List.of(hebrewHoliday(type, null, null, List.of())));
      assertThat(sut.parse(Year.of(2025), holidays)).as(type.name()).hasSize(1);
    }
  }

  @Test
  void ensureThatHebrewHolidaysAreLimited() {
    when(holidays.hebrewHolidays()).thenReturn(List.of(hebrewHoliday(INDEPENDENCE_DAY, Year.of(2026), null, List.of())));

    assertThat(sut.parse(Year.of(2025), holidays)).isEmpty();
    assertThat(sut.parse(Year.of(2026), holidays)).hasSize(1);
  }

  @Test
  void ensureThatHebrewHolidaysAreMovable() {
    final Movable.MovingCondition saturdayToThursday = new Movable.MovingCondition() {
      @Override
      public @NonNull DayOfWeek substitute() {
        return SATURDAY;
      }

      @Override
      public @NonNull With with() {
        return With.PREVIOUS;
      }

      @Override
      public @NonNull DayOfWeek weekday() {
        return THURSDAY;
      }
    };
    when(holidays.hebrewHolidays()).thenReturn(List.of(hebrewHoliday(INDEPENDENCE_DAY, null, null, List.of(saturdayToThursday))));

    // 5 Iyar 5785 was a Saturday
    final List<Holiday> calculated = sut.parse(Year.of(2025), holidays);
    assertThat(calculated.get(0).getActualDate()).isEqualTo(LocalDate.of(2025, 5, 3));
    assertThat(calculated.get(0).getDate()).isEqualTo(LocalDate.of(2025, 5, 1));
  }

  private static HebrewHolidayConfiguration hebrewHoliday(final HebrewHolidayType type, final Year validFrom, final Year validTo,
                                                          final List<Movable.MovingCondition> conditions) {
    return new HebrewHolidayConfiguration() {
      @Override
      public @NonNull HebrewHolidayType type() {
        return type;
      }

      @Override
      public @NonNull String descriptionPropertiesKey() {
        return type.name();
      }

      @Override
      public @NonNull HolidayType holidayType() {
        return HolidayType.PUBLIC_HOLIDAY;
      }

      @Override
      public @NonNull Optional<Year> validFrom() {
        return Optional.ofNullable(validFrom);
      }

      @Override
      public @NonNull Optional<Year> validTo() {
        return Optional.ofNullable(validTo);
      }

      @Override
      public @NonNull YearCycle cycle() {
        return EVERY_YEAR;
      }

      @Override
      public @NonNull List<Movable.MovingCondition> conditions() {
        return conditions;
      }
    };
  }
}
