package de.focus_shift.jollyday.core.parser.impl;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayType;
import de.focus_shift.jollyday.core.spi.HolidayConfigurations;
import de.focus_shift.jollyday.core.spi.IslamicHolidayConfiguration;
import de.focus_shift.jollyday.core.spi.IslamicHolidayConfiguration.IslamicHolidayType;
import de.focus_shift.jollyday.core.spi.Movable;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static de.focus_shift.jollyday.core.spi.IslamicHolidayConfiguration.IslamicHolidayType.ASCHURA;
import static de.focus_shift.jollyday.core.spi.IslamicHolidayConfiguration.IslamicHolidayType.ID_UL_ADHA_2;
import static de.focus_shift.jollyday.core.spi.IslamicHolidayConfiguration.IslamicHolidayType.JUMUATUL_WIDA;
import static de.focus_shift.jollyday.core.spi.IslamicHolidayConfiguration.IslamicHolidayType.MAWLID_AN_NABI;
import static de.focus_shift.jollyday.core.spi.IslamicHolidayConfiguration.IslamicHolidayType.NEWYEAR;
import static de.focus_shift.jollyday.core.spi.IslamicHolidayConfiguration.IslamicHolidayType.RAMADAN_END;
import static de.focus_shift.jollyday.core.spi.Limited.YearCycle.EVERY_YEAR;
import static java.time.DayOfWeek.FRIDAY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class IslamicHolidayParserTest {

  @Mock
  private HolidayConfigurations holidays;

   @Nested
   @TestInstance(TestInstance.Lifecycle.PER_CLASS)
   class IslamicHolidayTypeTests {

     private Stream<Arguments> islamicHolidaysWithLocalDates() {
       final IslamicHolidayConfiguration.IslamicHolidayType[] islamicHolidayTypes = IslamicHolidayConfiguration.IslamicHolidayType.values();
       final String[] islamicHolidayDates = {
         "2022-07-30",  // NEWYEAR
         "2022-08-08",  // ASCHURA
         "2022-08-07",  // TASUA
         "2022-10-08",  // MAWLID_AN_NABI
         "2022-02-28",  // LAILAT_AL_MIRAJ
         "2022-03-18",  // LAILAT_AL_BARAT
         "2022-04-02",  // RAMADAN
         "2022-04-18",  // NUZUL_AL_QURAN (17 Ramadan)
         "2022-04-29",  // JUMUATUL_WIDA (Friday before Ramadan ends)
         "2022-04-28",  // LAILAT_AL_QADR
         "2022-05-01",  // RAMADAN_END
         "2022-05-02",  // ID_AL_FITR
         "2022-05-03",  // ID_AL_FITR_2
         "2022-05-04",  // ID_AL_FITR_3
         "2022-07-08",  // ARAFAAT
         "2022-07-09",  // ID_UL_ADHA
         "2022-07-10",  // ID_UL_ADHA_2
         "2022-07-11",  // ID_UL_ADHA_3
         "2022-07-17",   // ID_AL_GHADIR
         "2022-09-14",  // GRAND_MAGAL_OF_TOUBA
         "2022-09-27",  // QAUMEE_DHUVAS
         "2022-10-26",  // EMBRACING_OF_ISLAM_DAY
         "2022-09-16",  // ARBAEEN
         "2022-09-24",  // DEATH_OF_MUHAMMAD_AND_HASAN_MOJTABA
         "2022-09-25",  // DEATH_OF_IMAM_REZA
         "2022-10-04",  // DEATH_OF_IMAM_HASAN_ASKARI
         "2022-10-13",  // BIRTH_OF_MUHAMMAD_AND_IMAM_SADIQ
         "2022-01-06",  // DEATH_OF_FATIMA (occurs twice in 2022, first occurrence expected here)
         "2022-02-14",  // BIRTH_OF_IMAM_ALI
         "2022-04-22",  // DEATH_OF_IMAM_ALI
         "2022-05-26"   // DEATH_OF_IMAM_SADIQ
       };

       return IntStream.range(0, islamicHolidayTypes.length)
         .mapToObj(i -> Arguments.of(islamicHolidayTypes[i], islamicHolidayDates[i]));
     }

    @ParameterizedTest
    @MethodSource("islamicHolidaysWithLocalDates")
    void ensureThatAllIslamicHolidayTypesProvideAHoliday(final IslamicHolidayType type, final LocalDate expected) {

      final IslamicHolidayConfiguration islamicHoliday = getIslamicHoliday(type);

      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(islamicHoliday));

      final List<Holiday> calculatedHoliday = sut.parse(Year.of(2022), holidays);
      assertThat(calculatedHoliday.get(0).getPropertiesKey()).isEqualTo(type.name());
      assertThat(calculatedHoliday.get(0).getDate()).isEqualTo(expected);
    }
  }

  @Nested
  class LimitedTests {

    @Test
    void ensureThatIslamicHolidaysAreLimitedAndIsValid() {

      final IslamicHolidayConfiguration islamicHoliday = getIslamicHoliday(MAWLID_AN_NABI, Year.of(2022), Year.of(2022));

      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(islamicHoliday));

      final List<Holiday> calculatedHoliday = sut.parse(Year.of(2022), holidays);
      assertThat(calculatedHoliday.get(0).getPropertiesKey()).isEqualTo("MAWLID_AN_NABI");
    }

    @Test
    void ensureThatIslamicHolidaysAreLimitedAndIsInvalid() {

      final IslamicHolidayConfiguration islamicHoliday = getIslamicHoliday(MAWLID_AN_NABI, Year.of(2023), Year.of(2023));

      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(islamicHoliday));

      final List<Holiday> calculatedHoliday = sut.parse(Year.of(2022), holidays);
      assertThat(calculatedHoliday).isEmpty();
    }
  }

  @Nested
  class MovableTests {
    @Test
    void ensureThatIslamicHolidaysAreMovable() {

      final Movable.MovingCondition movingCondition = new Movable.MovingCondition() {
        @Override
        public @NonNull DayOfWeek substitute() {
          return DayOfWeek.SUNDAY;
        }

        @Override
        public @NonNull With with() {
          return With.NEXT;
        }

        @Override
        public @NonNull DayOfWeek weekday() {
          return DayOfWeek.MONDAY;
        }
      };

      final IslamicHolidayConfiguration islamicHoliday = getIslamicHoliday(ID_UL_ADHA_2, movingCondition);

      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(islamicHoliday));

      // ID_UL_ADHA_2 will be on a sunday in 2022
      final List<Holiday> calculatedHoliday = sut.parse(Year.of(2022), holidays);
      assertThat(calculatedHoliday.get(0).getPropertiesKey()).isEqualTo("ID_UL_ADHA_2");
      assertThat(calculatedHoliday.get(0).getDate().getDayOfWeek()).isEqualTo(DayOfWeek.MONDAY);
      assertThat(calculatedHoliday.get(0).getActualDate().getDayOfWeek()).isEqualTo(DayOfWeek.SUNDAY);
      assertThat(calculatedHoliday.get(0).getObservedDate()).map(LocalDate::getDayOfWeek).hasValue(DayOfWeek.MONDAY);
    }
  }

  @Nested
  class OffsetTests {

    @Test
    void ensureThatAnOffsetOfZeroKeepsTheCalculatedDate() {
      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(getIslamicHoliday(ASCHURA, 0)));

      assertThat(sut.parse(Year.of(2025), holidays))
        .extracting(Holiday::getDate)
        .containsExactly(LocalDate.of(2025, Month.JULY, 5));
    }

    @Test
    void ensureThatAPositiveOffsetMovesTheHolidayLater() {
      // India and Pakistan observed Muharram/Ashura 2025 on 6 July
      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(getIslamicHoliday(ASCHURA, 1)));

      assertThat(sut.parse(Year.of(2025), holidays))
        .extracting(Holiday::getDate)
        .containsExactly(LocalDate.of(2025, Month.JULY, 6));
    }

    @Test
    void ensureThatANegativeOffsetMovesTheHolidayEarlier() {
      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(getIslamicHoliday(MAWLID_AN_NABI, -1)));

      assertThat(sut.parse(Year.of(2026), holidays))
        .extracting(Holiday::getDate)
        .containsExactly(LocalDate.of(2026, Month.AUGUST, 24));
    }

    @Test
    void ensureThatAnOffsetCanMoveTheHolidayIntoTheNextYear() {
      // 1 Muharram 1430 is 29 December 2008, three days later is 1 January 2009
      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(getIslamicHoliday(NEWYEAR, 3)));

      assertThat(sut.parse(Year.of(2008), holidays))
        .extracting(Holiday::getDate)
        .containsExactly(LocalDate.of(2008, Month.JANUARY, 13));
      assertThat(sut.parse(Year.of(2009), holidays))
        .extracting(Holiday::getDate)
        .contains(LocalDate.of(2009, Month.JANUARY, 1));
    }

    @Test
    void ensureThatTheOffsetMovesJumuatulWidaWithTheEndOfRamadan() {
      // Ramadan 1454 ends on 2033-01-02 (Sunday); one day later its last Friday is still 2032-12-31
      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(getIslamicHoliday(JUMUATUL_WIDA, 1)));

      assertThat(sut.parse(Year.of(2032), holidays))
        .extracting(Holiday::getDate)
        .contains(LocalDate.of(2032, Month.DECEMBER, 31));
    }
  }

  @Nested
  class JuumatulWidaTests {

    @Test
    void ensureThatJumatulWidaIsAdjustedToPreviousFriday() {
      // JUMUATUL_WIDA is calculated from Ramadan end (10/1 Hijrah) minus 1 day
      // then adjusted to the previous or same Friday
      // In 2022, Ramadan ends on May 1st (Sunday), so JUMUATUL_WIDA should be April 29th (Friday)

      final IslamicHolidayConfiguration islamicHoliday = getIslamicHoliday(JUMUATUL_WIDA);

      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(islamicHoliday));

      final List<Holiday> calculatedHoliday = sut.parse(Year.of(2022), holidays);
      assertThat(calculatedHoliday).isNotEmpty();
      assertThat(calculatedHoliday.get(0).getPropertiesKey()).isEqualTo("JUMUATUL_WIDA");
      assertThat(calculatedHoliday.get(0).getDate()).isEqualTo(LocalDate.of(2022, Month.APRIL, 29));
      assertThat(calculatedHoliday.get(0).getDate().getDayOfWeek()).isEqualTo(FRIDAY);
    }

    @Test
    void ensureThatJumuatulWidaStaysOnFridayIfAlreadyFriday() {
      // In 2028, Ramadan ends is on a Friday and therefore jumuatul wida stays on that day

      final IslamicHolidayConfiguration ramadanEnd = getIslamicHoliday(RAMADAN_END);
      final IslamicHolidayConfiguration jumuatulWida = getIslamicHoliday(JUMUATUL_WIDA);

      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(jumuatulWida, ramadanEnd));

      final List<Holiday> calculatedHoliday = sut.parse(Year.of(2028), holidays);
      assertThat(calculatedHoliday).isNotEmpty();
      assertThat(calculatedHoliday.get(0).getPropertiesKey()).isEqualTo("JUMUATUL_WIDA");
      assertThat(calculatedHoliday.get(0).getDate().getDayOfWeek()).isEqualTo(FRIDAY);
      assertThat(calculatedHoliday.get(1).getPropertiesKey()).isEqualTo("RAMADAN_END");
      assertThat(calculatedHoliday.get(1).getDate().getDayOfWeek()).isEqualTo(FRIDAY);
      assertThat(calculatedHoliday.get(0).getDate()).isEqualTo(calculatedHoliday.get(1).getDate());

    }

    @Test
    void ensureThatJumuatulWidaBelongsToThePreviousYearWhenTheFridayIsInDecember() {
      // Ramadan 1454 ends on 2033-01-02 (Sunday), so its last Friday is 2032-12-31

      final IslamicHolidayParser sut = new IslamicHolidayParser();
      when(holidays.islamicHolidays()).thenReturn(List.of(getIslamicHoliday(JUMUATUL_WIDA)));

      assertThat(sut.parse(Year.of(2032), holidays))
        .extracting(Holiday::getDate)
        .contains(LocalDate.of(2032, Month.DECEMBER, 31));
      assertThat(sut.parse(Year.of(2033), holidays))
        .extracting(Holiday::getDate)
        .allMatch(date -> date.getYear() == 2033);
    }
  }

  private static IslamicHolidayConfiguration getIslamicHoliday(final IslamicHolidayType type) {
    return getIslamicHoliday(type, null, null, null);
  }

  private static IslamicHolidayConfiguration getIslamicHoliday(final IslamicHolidayType type, final Movable.MovingCondition movingCondition) {
    return getIslamicHoliday(type, movingCondition, null, null);
  }

  private static IslamicHolidayConfiguration getIslamicHoliday(final IslamicHolidayType type, final Year validFrom, final Year validTo) {
    return getIslamicHoliday(type, null, validFrom, validTo);
  }

  private static IslamicHolidayConfiguration getIslamicHoliday(
    final IslamicHolidayType type,
    final Movable.MovingCondition movingCondition,
    final Year validFrom,
    final Year validTo
  ) {
    return getIslamicHoliday(type, movingCondition, validFrom, validTo, 0);
  }

  private static IslamicHolidayConfiguration getIslamicHoliday(final IslamicHolidayType type, final int offset) {
    return getIslamicHoliday(type, null, null, null, offset);
  }

  private static IslamicHolidayConfiguration getIslamicHoliday(
    final IslamicHolidayType type,
    final Movable.MovingCondition movingCondition,
    final Year validFrom,
    final Year validTo,
    final int offset
  ) {
    return new IslamicHolidayConfiguration() {

      @Override
      public int offset() {
        return offset;
      }

      @Override
      public @NonNull List<MovingCondition> conditions() {
        return movingCondition == null ? List.of() : List.of(movingCondition);
      }

      @Override
      public @NonNull String descriptionPropertiesKey() {
        return type.name();
      }

      @Override
      public @NonNull HolidayType holidayType() {
        return null;
      }

      @Override
      public @NonNull IslamicHolidayType type() {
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
