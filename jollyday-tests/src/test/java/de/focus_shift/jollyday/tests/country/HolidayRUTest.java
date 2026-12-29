package de.focus_shift.jollyday.tests.country;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayManager;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.MonthDay;
import java.time.Year;
import java.util.Set;

import static de.focus_shift.jollyday.core.HolidayCalendar.RUSSIA;
import static de.focus_shift.jollyday.core.ManagerParameters.create;
import static de.focus_shift.jollyday.core.spi.Occurrence.FIRST;
import static de.focus_shift.jollyday.core.spi.Relation.BEFORE;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.DayOfWeek.MONDAY;
import static java.time.DayOfWeek.SATURDAY;
import static java.time.DayOfWeek.SUNDAY;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.JUNE;
import static java.time.Month.JULY;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;
import static java.time.Month.OCTOBER;
import static org.assertj.core.api.Assertions.assertThat;

class HolidayRUTest {

  @Test
  void ensuresHolidays() {
    assertFor(RUSSIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1)
        .validTo(Year.of(2012))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 2)
        .validTo(Year.of(2012))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 3)
        .validTo(Year.of(2012))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 4)
        .validTo(Year.of(2012))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 5)
        .validTo(Year.of(2012))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 6)
        .validTo(Year.of(2012))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("CHRISTMAS", JANUARY, 7)
        .validTo(Year.of(2012))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 8)
        .validTo(Year.of(2012))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 9)
        .validTo(Year.of(2012))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("DEFENDER_FATHERLAND", FEBRUARY, 23)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("INTERNATIONAL_WOMAN", MARCH, 8)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("VICTORY", MAY, 9)
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", JUNE, 12)
        .notValidBetween(Year.of(1900), Year.of(1991))
        .validFrom(Year.of(1992))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("CONSOLIDATION", NOVEMBER, 4)
        .notValidBetween(Year.of(1900), Year.of(2004))
        .validFrom(Year.of(2005))
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY)
      .check();
  }

  /**
   * Since 2013 the New Year holidays are 1 to 8 January, and a day off within them no
   * longer moves to the next working day. The government moves two of these days off per
   * year to other dates, which was 9 January in 2015 and 2026.
   */
  @Test
  void ensuresNewYearHolidaysSince2013() {
    assertFor(RUSSIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).validFrom(Year.of(2013)).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 2).validFrom(Year.of(2013)).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 3).validFrom(Year.of(2013)).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 4).validFrom(Year.of(2013)).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 5).validFrom(Year.of(2013)).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 6).validFrom(Year.of(2013)).and()
      .hasFixedHoliday("CHRISTMAS", JANUARY, 7).validFrom(Year.of(2013)).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 8).validFrom(Year.of(2013)).and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 9)
        .notValidBetween(Year.of(2013), Year.of(2014))
        .validBetween(Year.of(2015), Year.of(2015))
        .notValidBetween(Year.of(2016), Year.of(2025))
        .validBetween(Year.of(2026), Year.of(2026))
        .notValidBetween(Year.of(2027), Year.of(2500))
      .check();

    // the first working day of the year, a Monday in both
    final HolidayManager holidayManager = HolidayManager.getInstance(create(RUSSIA));
    assertThat(holidayManager.getHolidays(Year.of(2026))).extracting(Holiday::getDate)
      .doesNotContain(LocalDate.of(2026, JANUARY, 12));
    assertThat(holidayManager.getHolidays(Year.of(2027))).extracting(Holiday::getDate)
      .doesNotContain(LocalDate.of(2027, JANUARY, 11));
  }

  /**
   * Regional non-working days established by the law of the subject itself, on top of
   * the all-Russia list in Article 112 of the Labour Code.
   *
   * <p>Tatarstan is the exception on weekend handling: the 2016 redaction of law
   * 1448-XII dropped the substitute day off that the original text granted, so its four
   * days carry no moving condition while every other region here shifts to the Monday.
   */
  @Test
  void ensuresRegionalHolidays() {
    assertFor(RUSSIA)
      // Tatarstan - law 1448-XII, no substitute day off
      .hasFixedHoliday("REPUBLIC_DAY", AUGUST, 30).inSubdivision("ta").and()
      .hasFixedHoliday("CONSTITUTION_DAY", NOVEMBER, 6).inSubdivision("ta").and()
      // Bashkortostan - law VS-10/21
      .hasFixedHoliday("REPUBLIC_DAY", OCTOBER, 11).inSubdivision("ba")
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      // Chuvashia - law N 4
      .hasFixedHoliday("REPUBLIC_DAY", JUNE, 24).inSubdivision("cu")
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      // Kalmykia - law 156-III-Z
      .hasFixedHoliday("REPUBLIC_DAY", JULY, 5).inSubdivision("kl")
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      .hasFixedHoliday("DEPORTATION_VICTIMS_MEMORIAL_DAY", DECEMBER, 28).inSubdivision("kl")
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      // Belgorod Oblast - law N 462
      .hasFixedHoliday("PROKHOROVKA_FIELD_DAY", JULY, 12).inSubdivision("bel")
        .canBeMovedFrom(SATURDAY, MONDAY)
        .canBeMovedFrom(SUNDAY, MONDAY).and()
      // North Ossetia-Alania - law 61-RZ, Monday of the last full week within November
      .hasFixedWeekdayRelativeToFixedHoliday("DJEORGUYBA", FIRST, MONDAY, BEFORE, MonthDay.of(NOVEMBER, 25))
        .inSubdivision("se").and()
      // Radonitsa, Orthodox Easter + 9 days, fixed by standing law in five regions
      .hasRelativeToEasterSundayHoliday("RADONITSA").inSubdivision("kda").and()
      .hasRelativeToEasterSundayHoliday("RADONITSA").inSubdivision("sta").and()
      .hasRelativeToEasterSundayHoliday("RADONITSA").inSubdivision("sar").and()
      .hasRelativeToEasterSundayHoliday("RADONITSA").inSubdivision("pnz")
      .check();
  }

  /**
   * Eid is non-working by standing law in Tatarstan (1448-XII) and Bashkortostan
   * (VS-10/21 Article 3.1); the annual government resolution only announces the date.
   */
  @Test
  void ensuresRegionalIslamicHolidays() {
    assertFor(RUSSIA)
      .hasIslamicHoliday("ID_AL_FITR").inSubdivision("ta").and()
      .hasIslamicHoliday("ID_UL_ADHA").inSubdivision("ta").and()
      .hasIslamicHoliday("ID_AL_FITR").inSubdivision("ba").and()
      .hasIslamicHoliday("ID_UL_ADHA").inSubdivision("ba")
      .check();
  }

  /**
   * The two computed regional rules produce dates that cannot be read off the
   * declarative assertions above, so they are pinned to concrete days here.
   *
   * <p>Djeorguyba is the Monday of the last Monday-to-Sunday week lying wholly within
   * November, which is the last Monday strictly before 25 November. Radonitsa is the
   * ninth day after Orthodox Easter and therefore always a Tuesday; the appendices to
   * the Krasnodar and Stavropol laws enumerate the dates and agree with these.
   */
  @Test
  void ensuresComputedRegionalDatesMatch() {
    final HolidayManager holidayManager = HolidayManager.getInstance(create(RUSSIA));

    assertThat(holidayManager.getHolidays(Year.of(2024), "se")).extracting(Holiday::getDate)
      .contains(LocalDate.of(2024, NOVEMBER, 18));
    assertThat(holidayManager.getHolidays(Year.of(2025), "se")).extracting(Holiday::getDate)
      .contains(LocalDate.of(2025, NOVEMBER, 24));
    assertThat(holidayManager.getHolidays(Year.of(2026), "se")).extracting(Holiday::getDate)
      .contains(LocalDate.of(2026, NOVEMBER, 23));

    assertThat(holidayManager.getHolidays(Year.of(2024), "kda")).extracting(Holiday::getDate)
      .contains(LocalDate.of(2024, MAY, 14));
    assertThat(holidayManager.getHolidays(Year.of(2025), "kda")).extracting(Holiday::getDate)
      .contains(LocalDate.of(2025, APRIL, 29));
    assertThat(holidayManager.getHolidays(Year.of(2026), "kda")).extracting(Holiday::getDate)
      .contains(LocalDate.of(2026, APRIL, 21));
  }

  /**
   * Tatarstan grants no substitute day off, Bashkortostan does. Pinned to two years
   * where the day actually falls on a weekend, since this is the easiest thing to get
   * wrong and the two regions disagree.
   */
  @Test
  void ensuresWeekendHandlingDiffersBetweenTatarstanAndBashkortostan() {
    final HolidayManager holidayManager = HolidayManager.getInstance(create(RUSSIA));

    // 30 August 2026 is a Sunday and stays put
    final Set<Holiday> tatarstan = holidayManager.getHolidays(Year.of(2026), "ta");
    assertThat(tatarstan).extracting(Holiday::getDate)
      .contains(LocalDate.of(2026, AUGUST, 30))
      .doesNotContain(LocalDate.of(2026, AUGUST, 31));

    // 11 October 2025 is a Saturday and moves to the Monday
    final Set<Holiday> bashkortostan = holidayManager.getHolidays(Year.of(2025), "ba");
    assertThat(bashkortostan).extracting(Holiday::getDate)
      .contains(LocalDate.of(2025, OCTOBER, 13))
      .doesNotContain(LocalDate.of(2025, OCTOBER, 11));
  }

  /**
   * A subdivision without its own regional law inherits the national calendar unchanged.
   */
  @Test
  void ensuresSubdivisionWithoutRegionalLawHasOnlyNationalHolidays() {
    final HolidayManager holidayManager = HolidayManager.getInstance(create(RUSSIA));

    assertThat(holidayManager.getHolidays(Year.of(2026), "ud"))
      .isEqualTo(holidayManager.getHolidays(Year.of(2026)));
  }
}
