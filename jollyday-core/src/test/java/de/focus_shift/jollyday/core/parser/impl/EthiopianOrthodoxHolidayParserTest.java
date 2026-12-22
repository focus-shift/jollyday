package de.focus_shift.jollyday.core.parser.impl;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayType;
import de.focus_shift.jollyday.core.spi.EthiopianOrthodoxHolidayConfiguration;
import de.focus_shift.jollyday.core.spi.HolidayConfigurations;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static de.focus_shift.jollyday.core.HolidayType.PUBLIC_HOLIDAY;
import static de.focus_shift.jollyday.core.spi.EthiopianOrthodoxHolidayConfiguration.EthiopianOrthodoxHolidayType.TIMKAT;
import static de.focus_shift.jollyday.core.spi.Limited.YearCycle.EVERY_YEAR;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EthiopianOrthodoxHolidayParserTest {

  @Mock
  private HolidayConfigurations holidays;

  @Nested
  @TestInstance(TestInstance.Lifecycle.PER_CLASS)
  class EthiopianOrthodoxHolidayTypeTests {

    private Stream<Arguments> ethiopianOrthodoxHolidaysWithLocalDates() {
      final EthiopianOrthodoxHolidayConfiguration.EthiopianOrthodoxHolidayType[] ethiopianOrthodoxHoliday = EthiopianOrthodoxHolidayConfiguration.EthiopianOrthodoxHolidayType.values();
      final String[] ethiopianOrthodoxHolidayDates = {
        "2022-01-19",
        "2022-09-11",
        "2022-09-27"
      };

      return IntStream.range(0, ethiopianOrthodoxHoliday.length)
        .mapToObj(i -> Arguments.of(ethiopianOrthodoxHoliday[i], ethiopianOrthodoxHolidayDates[i]));
    }

    @ParameterizedTest
    @MethodSource("ethiopianOrthodoxHolidaysWithLocalDates")
    void ensureThatAllEthiopianOrthodoxHolidayTypesProvideAHoliday(final EthiopianOrthodoxHolidayConfiguration.EthiopianOrthodoxHolidayType type, final LocalDate expected) {

      final EthiopianOrthodoxHolidayConfiguration ethiopianOrthodoxHoliday = getEthiopianOrthodoxHoliday(type);

      final EthiopianOrthodoxHolidayParser sut = new EthiopianOrthodoxHolidayParser();
      when(holidays.ethiopianOrthodoxHolidays()).thenReturn(List.of(ethiopianOrthodoxHoliday));

      final List<Holiday> calculatedHoliday = sut.parse(Year.of(2022), holidays);
      assertThat(calculatedHoliday.get(0).getPropertiesKey()).isEqualTo(type.name());
      assertThat(calculatedHoliday.get(0).getDate()).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
      "2020, 2020-01-20",
      "2021, 2021-01-19",
      "2023, 2023-01-19",
      "2024, 2024-01-20"
    })
    void ensureThatTimkatIsOnJanuary19AndOnJanuary20InLeapYears(final int year, final LocalDate expected) {

      final EthiopianOrthodoxHolidayConfiguration ethiopianOrthodoxHoliday = getEthiopianOrthodoxHoliday(TIMKAT);

      final EthiopianOrthodoxHolidayParser sut = new EthiopianOrthodoxHolidayParser();
      when(holidays.ethiopianOrthodoxHolidays()).thenReturn(List.of(ethiopianOrthodoxHoliday));

      final List<Holiday> calculatedHoliday = sut.parse(Year.of(year), holidays);
      assertThat(calculatedHoliday).extracting(Holiday::getDate).containsExactly(expected);
    }
  }

  @Nested
  class LimitedTests {

    @Test
    void ensureThatEthiopianOrthodoxHolidaysAreLimitedAndIsValid() {

      final EthiopianOrthodoxHolidayConfiguration ethiopianOrthodoxHoliday = getEthiopianOrthodoxHoliday(TIMKAT, Year.of(2022), Year.of(2022));

      final EthiopianOrthodoxHolidayParser sut = new EthiopianOrthodoxHolidayParser();
      when(holidays.ethiopianOrthodoxHolidays()).thenReturn(List.of(ethiopianOrthodoxHoliday));

      final List<Holiday> calculatedHoliday = sut.parse(Year.of(2022), holidays);
      assertThat(calculatedHoliday.get(0).getPropertiesKey()).isEqualTo("TIMKAT");
    }

    @Test
    void ensureThatEthiopianOrthodoxHolidaysAreLimitedAndIsInvalid() {

      final EthiopianOrthodoxHolidayConfiguration ethiopianOrthodoxHoliday = getEthiopianOrthodoxHoliday(TIMKAT, Year.of(2023), Year.of(2023));

      final EthiopianOrthodoxHolidayParser sut = new EthiopianOrthodoxHolidayParser();
      when(holidays.ethiopianOrthodoxHolidays()).thenReturn(List.of(ethiopianOrthodoxHoliday));

      final List<Holiday> calculatedHoliday = sut.parse(Year.of(2022), holidays);
      assertThat(calculatedHoliday).isEmpty();
    }
  }

  private static EthiopianOrthodoxHolidayConfiguration getEthiopianOrthodoxHoliday(final EthiopianOrthodoxHolidayConfiguration.EthiopianOrthodoxHolidayType type) {
    return getEthiopianOrthodoxHoliday(type, null, null);
  }

  private static EthiopianOrthodoxHolidayConfiguration getEthiopianOrthodoxHoliday(
    final EthiopianOrthodoxHolidayConfiguration.EthiopianOrthodoxHolidayType type,
    final Year validFrom,
    final Year validTo
  ) {
    return new EthiopianOrthodoxHolidayConfiguration() {

      @Override
      public @NonNull String descriptionPropertiesKey() {
        return type.name();
      }

      @Override
      public @NonNull HolidayType holidayType() {
        return PUBLIC_HOLIDAY;
      }

      @Override
      public @NonNull EthiopianOrthodoxHolidayType type() {
        return type;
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
    };
  }
}
