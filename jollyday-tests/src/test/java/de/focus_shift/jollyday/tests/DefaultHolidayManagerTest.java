package de.focus_shift.jollyday.tests;

import de.focus_shift.jollyday.core.CalendarHierarchy;
import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayCalendar;
import de.focus_shift.jollyday.core.HolidayManager;
import de.focus_shift.jollyday.core.ManagerParameter;
import de.focus_shift.jollyday.core.ManagerParameters;
import de.focus_shift.jollyday.core.impl.DefaultHolidayManager;
import de.focus_shift.jollyday.core.impl.JapaneseBridgingHolidayManager;
import de.focus_shift.jollyday.core.util.CalendarUtil;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Stream;

import static de.focus_shift.jollyday.core.HolidayCalendar.GERMANY;
import static de.focus_shift.jollyday.core.HolidayCalendar.UNITED_STATES;
import static de.focus_shift.jollyday.core.HolidayType.OBSERVANCE;
import static de.focus_shift.jollyday.core.HolidayType.PUBLIC_HOLIDAY;
import static de.focus_shift.jollyday.core.ManagerParameters.create;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.NOVEMBER;
import static java.time.Month.SEPTEMBER;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Locale.FRANCE;
import static java.util.Locale.US;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.fail;

class DefaultHolidayManagerTest {

  private static final Set<LocalDate> test_days_base = new HashSet<>();
  private static final Set<LocalDate> test_days_l1_1 = new HashSet<>();
  private static final Set<LocalDate> test_days_l1_1_l2 = new HashSet<>();
  private static final Set<LocalDate> test_days_l1_2 = new HashSet<>();

  static {
    test_days_base.add(LocalDate.of(2010, FEBRUARY, 17));
    test_days_base.add(LocalDate.of(2010, AUGUST, 30));
    test_days_base.add(LocalDate.of(2010, APRIL, 2));
    test_days_base.add(LocalDate.of(2010, APRIL, 5));
    test_days_base.add(LocalDate.of(2010, NOVEMBER, 17));
    test_days_base.add(LocalDate.of(2010, NOVEMBER, 28));
    test_days_base.add(LocalDate.of(2010, JANUARY, 1));
    test_days_base.add(LocalDate.of(2010, JANUARY, 4));
    test_days_base.add(LocalDate.of(2010, JANUARY, 18));
    test_days_base.add(LocalDate.of(2010, NOVEMBER, 26));

    test_days_l1_1.addAll(test_days_base);
    test_days_l1_1.add(LocalDate.of(2010, JANUARY, 2));

    test_days_l1_1_l2.addAll(test_days_l1_1);
    test_days_l1_1_l2.add(LocalDate.of(2010, JANUARY, 3));

    test_days_l1_2.addAll(test_days_base);
    test_days_l1_2.add(LocalDate.of(2010, JULY, 27));
    test_days_l1_2.add(LocalDate.of(2010, JULY, 9));
    test_days_l1_2.add(LocalDate.of(2010, FEBRUARY, 26));
    test_days_l1_2.add(LocalDate.of(2010, AUGUST, 11));
    test_days_l1_2.add(LocalDate.of(2010, SEPTEMBER, 6));
    test_days_l1_2.add(LocalDate.of(2010, SEPTEMBER, 10));
    test_days_l1_2.add(LocalDate.of(2010, NOVEMBER, 17));
    test_days_l1_2.add(LocalDate.of(2010, DECEMBER, 7));
    test_days_l1_2.add(LocalDate.of(2010, DECEMBER, 16));
  }

  @Test
  void ensureIsHolidayMethodReturnsTrueFalseForCalendarChronology() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));

    final Calendar calendar = Calendar.getInstance();
    calendar.set(YEAR, 2010);
    calendar.set(MONTH, Calendar.FEBRUARY);
    calendar.set(DAY_OF_MONTH, 16);
    assertThat(sut.isHoliday(calendar)).isFalse();

    final Calendar calendar2 = Calendar.getInstance();
    calendar2.set(YEAR, 2010);
    calendar2.set(MONTH, Calendar.FEBRUARY);
    calendar2.set(DAY_OF_MONTH, 17);
    assertThat(sut.isHoliday(calendar2)).isTrue();
  }

  @Test
  void ensureIsHolidayMethodReturnsTrueFalseForCalendarChronologyAndHolidayType() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));

    final Calendar calendar = Calendar.getInstance();
    calendar.set(YEAR, 2010);
    calendar.set(MONTH, Calendar.JANUARY);
    calendar.set(DAY_OF_MONTH, 4);
    assertThat(sut.isHoliday(calendar, OBSERVANCE)).isTrue();
    assertThat(sut.isHoliday(calendar, PUBLIC_HOLIDAY)).isFalse();
  }

  @Test
  void ensureManagersWithDifferentPropertiesAreCachedSeparately() {
    final Properties properties = new Properties();
    properties.setProperty("manager.impl", JapaneseBridgingHolidayManager.class.getName());

    final HolidayManager defaultManager = HolidayManager.getInstance(create("test"));
    final HolidayManager japaneseManager = HolidayManager.getInstance(create("test", properties));

    assertThat(defaultManager).isExactlyInstanceOf(DefaultHolidayManager.class);
    assertThat(japaneseManager).isExactlyInstanceOf(JapaneseBridgingHolidayManager.class);
    assertThat(HolidayManager.getInstance(create("test", properties))).isSameAs(japaneseManager);
  }

  @Test
  void ensureIsHolidayMethodReturnsTrueFalseForLocalDate() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    assertThat(sut.isHoliday(LocalDate.of(2010, Month.FEBRUARY, 16))).isFalse();
    assertThat(sut.isHoliday(LocalDate.of(2010, Month.FEBRUARY, 17))).isTrue();
  }

  @Test
  void ensureIsHolidayMethodReturnsTrueFalseForLocalDateWithHolidayType() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    assertThat(sut.isHoliday(LocalDate.of(2010, Month.JANUARY, 4), PUBLIC_HOLIDAY)).isFalse();
    assertThat(sut.isHoliday(LocalDate.of(2010, Month.JANUARY, 4), OBSERVANCE)).isTrue();
  }

  @Test
  void ensureToThrowIllegalStateExceptionIfCountryIsMissing() {
    final ManagerParameter parameter = create("NoCountry");
    assertThatThrownBy(() -> HolidayManager.getInstance(parameter))
      .isInstanceOf(IllegalStateException.class);
  }

  @Test
  void ensureBaseStructureCanBeTraversed() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final CalendarHierarchy calendarHierarchy = sut.getCalendarHierarchy();
    assertThat(calendarHierarchy.getId()).isEqualTo("test");
    assertThat(calendarHierarchy.getChildren()).hasSize(2);

    for (CalendarHierarchy calendarHierarchyChild : calendarHierarchy.getChildren().values()) {
      if ("level1_1".equalsIgnoreCase(calendarHierarchyChild.getId())) {
        assertThat(calendarHierarchyChild.getChildren()).hasSize(1);
      } else if ("level1_2".equalsIgnoreCase(calendarHierarchyChild.getId())) {
        assertThat(calendarHierarchyChild.getChildren()).isEmpty();
      }
    }
  }

  @Test
  void ensureHierarchyDescriptionsIsDefinedForAllHolidayCalendars() {
    for (HolidayCalendar holidayCalendar : HolidayCalendar.values()) {
      final HolidayManager sut = HolidayManager.getInstance(create(holidayCalendar));
      assertNotUndefined(holidayCalendar, sut.getCalendarHierarchy());
    }
  }

  private void assertNotUndefined(HolidayCalendar holidayCalendar, CalendarHierarchy calendarHierarchy) {
    assertThat(calendarHierarchy.getDescription()).isNotEqualTo("undefined");
    for (CalendarHierarchy calendarHierarchyChild : calendarHierarchy.getChildren().values()) {
      assertNotUndefined(holidayCalendar, calendarHierarchyChild);
    }
  }

  @Test
  void ensureToRetrieveHolidaysFromBaseLevelHierarchy() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final Set<Holiday> holidays = sut.getHolidays(Year.of(2010));
    assertThat(holidays).isNotNull();
    assertDates(test_days_base, holidays);
  }

  @Test
  void ensureToRetrieveHolidaysByType() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final Set<Holiday> holidays = sut.getHolidays(Year.of(2010), OBSERVANCE);
    assertThat(holidays)
      .containsOnly(new Holiday(LocalDate.of(2010, Month.JANUARY, 4), "", OBSERVANCE));
  }

  @Test
  void ensureHierarchyArgumentsThatJoinToTheSameTextDoNotShareCachedHolidays() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final Year year = Year.of(2031);

    assertThat(sut.getHolidays(year, "level1", "1")).noneMatch(holiday -> holiday.getDate().equals(LocalDate.of(2031, JANUARY, 2)));
    assertThat(sut.getHolidays(year, "level1_1")).anyMatch(holiday -> holiday.getDate().equals(LocalDate.of(2031, JANUARY, 2)));
  }

  @Test
  void ensureUnknownAndDifferentlyCasedHierarchyArgumentsShareTheCachedHolidays() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final Year year = Year.of(2032);

    assertThat(sut.getHolidays(year, "unknown")).isSameAs(sut.getHolidays(year));
    assertThat(sut.getHolidays(year, "LEVEL1_1", "unknown")).isSameAs(sut.getHolidays(year, "level1_1"));
  }

  private static Stream<Arguments> firstLevel() {
    return Stream.of(
      Arguments.of("level1_1", test_days_l1_1),
      Arguments.of("level1_2", test_days_l1_2)
    );
  }

  @ParameterizedTest
  @MethodSource("firstLevel")
  void ensureToRetrieveHolidaysFromFirstLevelHierarchies(final String firstLevelName, final Set<LocalDate> expectedHolidays) {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final Set<Holiday> actualHolidays = sut.getHolidays(Year.of(2010), firstLevelName);
    assertThat(actualHolidays).isNotNull();
    assertDates(expectedHolidays, actualHolidays);
  }

  @Test
  void ensureToRetrieveHolidaysFromSecondLevelHierarchy() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final Set<Holiday> holidays = sut.getHolidays(Year.of(2010), "level1_1", "level1_1_l2");
    assertThat(holidays).isNotNull();
    assertDates(test_days_l1_1_l2, holidays);
  }

  @Test
  void testlevel1_2() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final Set<Holiday> holidays = sut.getHolidays(Year.of(2010), "level1_2");
    assertThat(holidays).isNotNull();
    assertDates(test_days_l1_2, holidays);
  }

  @Test
  void ensureToTestIntervalToRetrieveHolidays() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final Set<Holiday> holidays = sut.getHolidays(LocalDate.of(2010, Month.JANUARY, 1), LocalDate.of(2010, Month.JANUARY, 31), "level1_2");
    assertThat(holidays).isNotNull();
    assertDates(Set.of(LocalDate.of(2010, Month.JANUARY, 4), LocalDate.of(2010, Month.JANUARY, 1), LocalDate.of(2010, Month.JANUARY, 18)), holidays);
  }

  @Test
  void ensureToTestIntervalToRetrieveHolidaysByType() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    final Set<Holiday> holidays = sut.getHolidays(LocalDate.of(2010, Month.JANUARY, 1), LocalDate.of(2010, Month.JANUARY, 31), OBSERVANCE);
    assertThat(holidays)
      .containsOnly(new Holiday(LocalDate.of(2010, Month.JANUARY, 4), "", OBSERVANCE));
  }

  @Test
  void ensureToTestIntervalToRetrieveEmptyHolidaysIfStartYearIsGreaterThenEndYear() {
    final LocalDate startDate = LocalDate.of(2023, Month.JANUARY, 1);
    final LocalDate endDate = LocalDate.of(2022, Month.JANUARY, 1);

    final Set<Holiday> holidays = HolidayManager.getInstance(create("test")).getHolidays(startDate, endDate);
    assertThat(holidays).isEmpty();
  }

  @Test
  void ensureThatExceptionIsThrownOnSubConfigurationWithSameId() {
    final ManagerParameter parameter = create("test_fail");
    assertThatThrownBy(() -> HolidayManager.getInstance(parameter))
      .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void ensureThatHolidayManagerCanBeInstantiatedWithValuesFromHolidayCalendar() {
    final Set<String> supportedCalendarCodes = HolidayManager.getSupportedCalendarCodes();
    for (String calendar : supportedCalendarCodes) {
      final HolidayManager sut = HolidayManager.getInstance(create(calendar));
      assertThat(sut).isNotNull();
    }
  }

  @Test
  void ensureToRetrieveWeekendDaysFromBaseLevelHierarchy() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    assertThat(sut.getWeekendDays(Year.of(2024))).containsExactlyInAnyOrder(DayOfWeek.FRIDAY, DayOfWeek.SATURDAY);
  }

  @Test
  void ensureSubdivisionCanOverrideWeekendDays() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    assertThat(sut.getWeekendDays(Year.of(2024), "level1_1")).containsExactlyInAnyOrder(DayOfWeek.SUNDAY);
  }

  @Test
  void ensureSubdivisionInheritsWeekendDaysWhenItDefinesNoneOfItsOwn() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));
    assertThat(sut.getWeekendDays(Year.of(2024), "level1_2")).containsExactlyInAnyOrder(DayOfWeek.FRIDAY, DayOfWeek.SATURDAY);
    assertThat(sut.getWeekendDays(Year.of(2024), "level1_1", "level1_1_l2")).containsExactlyInAnyOrder(DayOfWeek.SUNDAY);
  }

  @Test
  void ensureCalendarsWithoutOwnWeekendConfigurationDefaultToSaturdayAndSunday() {
    final HolidayManager sut = HolidayManager.getInstance(create(GERMANY));
    assertThat(sut.getWeekendDays(Year.of(2024))).containsExactlyInAnyOrder(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY);
  }

  @Test
  void ensureIsNonWorkingDayIsTrueOnWeekendDayAndOnHoliday() {
    final HolidayManager sut = HolidayManager.getInstance(create("test"));

    assertThat(sut.isNonWorkingDay(LocalDate.of(2024, Month.JANUARY, 5))).isTrue(); // a Friday, weekend day
    assertThat(sut.isNonWorkingDay(LocalDate.of(2010, Month.FEBRUARY, 17))).isTrue(); // a holiday, not a weekend day
    assertThat(sut.isNonWorkingDay(LocalDate.of(2024, Month.JANUARY, 9))).isFalse(); // a Tuesday, no holiday
  }

  private void assertDates(final Set<LocalDate> expectedHolidays, final Set<Holiday> holidays) {
    for (final LocalDate localDate : expectedHolidays) {
      if (!CalendarUtil.contains(holidays, localDate)) {
        fail("Missing " + localDate + " in " + holidays);
      }
    }
    assertThat(holidays).hasSameSizeAs(expectedHolidays);
  }

  @Nested
  class Caching {
    @Test
    void ensureThatCachingIsEnabledByDefault() {
      assertThat(HolidayManager.isManagerCachingEnabled()).isTrue();
    }

    @Test
    void ensureThatTheCachedHolidayManagerWillReturnedOnSecondCall() {
      final HolidayManager first = HolidayManager.getInstance(create("test"));
      final HolidayManager second = HolidayManager.getInstance(create("test"));
      assertThat(second).isSameAs(first);
    }

    @Test
    void ensureThatDisablingTheCacheDoesNotReturnCachedHolidayManager() {

      final HolidayManager holidayManagerCached = HolidayManager.getInstance(create("test"));

      HolidayManager.setManagerCachingEnabled(false);
      assertThat(HolidayManager.getInstance(create("test"))).isNotSameAs(holidayManagerCached);
      HolidayManager.setManagerCachingEnabled(true);
    }

    @Test
    void ensureThatTheCachedHolidayManagerWillBeCleared() {
      final HolidayManager first = HolidayManager.getInstance(create("test"));
      final HolidayManager second = HolidayManager.getInstance(create("test"));
      assertThat(first).isSameAs(second);
      HolidayManager.clearManagerCache();
      final HolidayManager third = HolidayManager.getInstance(create("test"));
      assertThat(third).isNotSameAs(first).isNotSameAs(second);
    }
  }

  @TestInstance(TestInstance.Lifecycle.PER_CLASS)
  @Nested
  class Instantiation {

    @Test
    void ensureToGetHolidayManagerWithDefaultLocale() {
      final Locale defaultLocale = Locale.getDefault();
      Locale.setDefault(Locale.CANADA);
      final HolidayManager sut = HolidayManager.getInstance();
      assertThat(sut.getManagerParameter().getDisplayName()).isEqualTo("ca");
      Locale.setDefault(defaultLocale);
    }

    private Stream<Arguments> provideLocaleAndHolidayCalendar() {
      return Stream.of(
        Arguments.of(Locale.GERMANY, HolidayCalendar.GERMANY),
        Arguments.of(Locale.FRANCE, HolidayCalendar.FRANCE)
      );
    }

    @ParameterizedTest
    @MethodSource("provideLocaleAndHolidayCalendar")
    void ensureManagerAreEqualWithLocaleAndHolidayCalendarInstance(final Locale locale, final HolidayCalendar holidayCalendar) {
      final Locale defaultLocale = Locale.getDefault();
      Locale.setDefault(locale);
      final HolidayManager defaultManager = HolidayManager.getInstance();
      final HolidayManager countryManager = HolidayManager.getInstance(ManagerParameters.create(holidayCalendar));
      assertThat(countryManager).isEqualTo(defaultManager);
      Locale.setDefault(defaultLocale);
    }

    @ParameterizedTest
    @EnumSource(HolidayCalendar.class)
    void ensuresManagerIsDifferentWithDifferentDefaultLocales(final HolidayCalendar countryCalendar) {
      final Locale defaultLocale = Locale.getDefault();
      if (countryCalendar == UNITED_STATES) {
        Locale.setDefault(FRANCE);
      } else {
        Locale.setDefault(US);
      }
      final HolidayManager defaultManager = HolidayManager.getInstance();
      final HolidayManager countryManager = HolidayManager.getInstance(ManagerParameters.create(countryCalendar, null));
      assertThat(countryManager).isNotEqualTo(defaultManager);
      Locale.setDefault(defaultLocale);
    }

    @Test
    void ensureToGetHolidayManagerWithProperties() {
      HolidayManager.clearManagerCache();
      Locale.setDefault(Locale.GERMANY);
      final Properties properties = new Properties();
      properties.setProperty("prop", "test");
      final HolidayManager sut = HolidayManager.getInstance(properties);
      assertThat(sut.getManagerParameter().getProperty("prop")).hasValue("test");
    }

    @Test
    void ensureToGetHolidayManagerWithManagerParameter() {
      final HolidayManager sut = HolidayManager.getInstance(ManagerParameters.create(GERMANY));
      assertThat(sut.getManagerParameter().getDisplayName()).isEqualTo("de");
    }
  }
}
