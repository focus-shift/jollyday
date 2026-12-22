package de.focus_shift.jollyday.tests.country;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayManager;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.INDONESIA;
import static de.focus_shift.jollyday.core.ManagerParameters.create;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.JUNE;
import static java.time.Month.MARCH;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;
import static java.time.Month.OCTOBER;
import static java.time.Month.SEPTEMBER;
import static org.assertj.core.api.Assertions.assertThat;

class HolidayIDTest {

  @Test
  void ensuresHolidays() {
    assertFor(INDONESIA)
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).validFrom(Year.of(2014)).notValidBetween(Year.of(1900), Year.of(2013)).and()
      .hasFixedHoliday("PANCASILA_DAY", JUNE, 1).validFrom(Year.of(2017)).notValidBetween(Year.of(1900), Year.of(2016)).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", AUGUST, 17).and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).and()
      .hasChristianHoliday("GOOD_FRIDAY").validFrom(Year.of(1971)).notValidBetween(Year.of(1900), Year.of(1970)).and()
      .hasChristianHoliday("EASTER").validFrom(Year.of(2024)).notValidBetween(Year.of(1900), Year.of(2023)).and()
      .hasChristianHoliday("ASCENSION_DAY").validFrom(Year.of(1968)).notValidBetween(Year.of(1900), Year.of(1967))
      .check();
  }

  @Test
  void ensuresHolidaysSetPerYear() {
    assertFor(INDONESIA)
      .hasFixedHoliday("CHINESE_NEW_YEAR", FEBRUARY, 18).validBetween(Year.of(2007), Year.of(2007)).and()
      .hasFixedHoliday("NYEPI", MARCH, 19).validBetween(Year.of(2007), Year.of(2007)).and()
      .hasFixedHoliday("VESAK_DAY", JUNE, 1).validBetween(Year.of(2007), Year.of(2007)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", AUGUST, 11).validBetween(Year.of(2007), Year.of(2007)).and()
      .hasFixedHoliday("islamic.NEWYEAR", JANUARY, 10).validBetween(Year.of(2008), Year.of(2008)).and()
      .hasFixedHoliday("islamic.NEWYEAR", DECEMBER, 29).validBetween(Year.of(2008), Year.of(2008)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", SEPTEMBER, 21).validBetween(Year.of(2009), Year.of(2009)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", SEPTEMBER, 22).validBetween(Year.of(2009), Year.of(2009)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", NOVEMBER, 17).validBetween(Year.of(2010), Year.of(2010)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", FEBRUARY, 5).validBetween(Year.of(2012), Year.of(2012)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", OCTOBER, 5).validBetween(Year.of(2014), Year.of(2014)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", JANUARY, 3).validBetween(Year.of(2015), Year.of(2015)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", DECEMBER, 24).validBetween(Year.of(2015), Year.of(2015)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", MAY, 6).validBetween(Year.of(2016), Year.of(2016)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", DECEMBER, 1).validBetween(Year.of(2017), Year.of(2017)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", FEBRUARY, 5).validBetween(Year.of(2019), Year.of(2019)).and()
      .hasFixedHoliday("NYEPI", MARCH, 7).validBetween(Year.of(2019), Year.of(2019)).and()
      .hasFixedHoliday("VESAK_DAY", MAY, 19).validBetween(Year.of(2019), Year.of(2019)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", JUNE, 5).validBetween(Year.of(2019), Year.of(2019)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", JUNE, 6).validBetween(Year.of(2019), Year.of(2019)).and()
      .hasFixedHoliday("islamic.NEWYEAR", SEPTEMBER, 1).validBetween(Year.of(2019), Year.of(2019)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", JANUARY, 25).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", MARCH, 22).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("NYEPI", MARCH, 25).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("VESAK_DAY", MAY, 7).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", MAY, 24).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", MAY, 25).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", JULY, 31).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("islamic.NEWYEAR", AUGUST, 20).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", OCTOBER, 29).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("ELECTION_DAY", DECEMBER, 9).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", FEBRUARY, 12).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", MARCH, 11).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("NYEPI", MARCH, 14).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", MAY, 13).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", MAY, 14).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("VESAK_DAY", MAY, 26).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", JULY, 20).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("islamic.NEWYEAR", AUGUST, 11).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", OCTOBER, 20).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", FEBRUARY, 1).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", FEBRUARY, 28).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("NYEPI", MARCH, 3).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", MAY, 2).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", MAY, 3).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("VESAK_DAY", MAY, 16).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", JULY, 10).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("islamic.NEWYEAR", JULY, 30).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", OCTOBER, 8).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", JANUARY, 22).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", FEBRUARY, 18).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("NYEPI", MARCH, 22).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", APRIL, 22).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", APRIL, 23).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("VESAK_DAY", JUNE, 4).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", JUNE, 29).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("islamic.NEWYEAR", JULY, 19).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", SEPTEMBER, 28).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", FEBRUARY, 8).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", FEBRUARY, 10).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("ELECTION_DAY", FEBRUARY, 14).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("NYEPI", MARCH, 11).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", APRIL, 10).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", APRIL, 11).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("VESAK_DAY", MAY, 23).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", JUNE, 17).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("islamic.NEWYEAR", JULY, 7).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", SEPTEMBER, 16).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("ELECTION_DAY", NOVEMBER, 27).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", JANUARY, 27).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", JANUARY, 29).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("NYEPI", MARCH, 29).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", MARCH, 31).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", APRIL, 1).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("VESAK_DAY", MAY, 12).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", JUNE, 6).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("islamic.NEWYEAR", JUNE, 27).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", SEPTEMBER, 5).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", JANUARY, 16).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", FEBRUARY, 17).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("NYEPI", MARCH, 19).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", MARCH, 21).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", MARCH, 22).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", MAY, 27).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("VESAK_DAY", MAY, 31).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("islamic.NEWYEAR", JUNE, 16).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", AUGUST, 25).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", JANUARY, 5).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", FEBRUARY, 6).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("NYEPI", MARCH, 8).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR", MARCH, 10).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("islamic.ID_AL_FITR_2", MARCH, 11).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("islamic.ID_UL_ADHA", MAY, 17).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("VESAK_DAY", MAY, 20).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("islamic.NEWYEAR", JUNE, 6).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("islamic.MAWLID_AN_NABI", AUGUST, 15).validBetween(Year.of(2027), Year.of(2027)).and()
      .hasFixedHoliday("islamic.LAILAT_AL_MIRAJ", DECEMBER, 26).validBetween(Year.of(2027), Year.of(2027))
      .check();
  }

  /**
   * Chinese New Year is a national holiday since 2003 (Keppres No. 19 of 2002).
   */
  @Test
  void ensuresChineseNewYearBefore2007() {
    assertFor(INDONESIA)
      .hasFixedHoliday("CHINESE_NEW_YEAR", FEBRUARY, 1).validBetween(Year.of(2003), Year.of(2003)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", JANUARY, 22).validBetween(Year.of(2004), Year.of(2004)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", FEBRUARY, 9).validBetween(Year.of(2005), Year.of(2005)).and()
      .hasFixedHoliday("CHINESE_NEW_YEAR", JANUARY, 29).validBetween(Year.of(2006), Year.of(2006))
      .check();
  }

  /**
   * Each voting day is declared a national holiday by its own presidential decree (Keppres).
   */
  @Test
  void ensuresElectionDays() {
    assertFor(INDONESIA)
      .hasFixedHoliday("ELECTION_DAY", APRIL, 9).validBetween(Year.of(2009), Year.of(2009)).and()
      .hasFixedHoliday("ELECTION_DAY", JULY, 8).validBetween(Year.of(2009), Year.of(2009)).and()
      .hasFixedHoliday("ELECTION_DAY", APRIL, 9).validBetween(Year.of(2014), Year.of(2014)).and()
      .hasFixedHoliday("ELECTION_DAY", JULY, 9).validBetween(Year.of(2014), Year.of(2014)).and()
      .hasFixedHoliday("ELECTION_DAY", DECEMBER, 9).validBetween(Year.of(2015), Year.of(2015)).and()
      .hasFixedHoliday("ELECTION_DAY", FEBRUARY, 15).validBetween(Year.of(2017), Year.of(2017)).and()
      .hasFixedHoliday("ELECTION_DAY", JUNE, 27).validBetween(Year.of(2018), Year.of(2018)).and()
      .hasFixedHoliday("ELECTION_DAY", APRIL, 17).validBetween(Year.of(2019), Year.of(2019))
      .check();
  }

  /**
   * Outside the years set per year, the Islamic holidays are calculated.
   */
  @Test
  void ensuresIslamicHolidaysInEveryYear() {
    assertFor(INDONESIA)
      .hasIslamicHoliday("LAILAT_AL_MIRAJ").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("MAWLID_AN_NABI")
      .check();
  }

  /**
   * In 2019 and 2021 the government set Islamic New Year a day past the calculated date, so only its date may appear.
   */
  @Test
  void ensuresCalculatedIslamicHolidaysDoNotDuplicateTheYearsSetPerYear() {
    final HolidayManager holidayManager = HolidayManager.getInstance(create(INDONESIA));
    assertThat(holidayManager.getHolidays(Year.of(2019)))
      .filteredOn(holiday -> holiday.getPropertiesKey().equals("islamic.NEWYEAR"))
      .extracting(Holiday::getDate)
      .containsExactly(LocalDate.of(2019, SEPTEMBER, 1));
    assertThat(holidayManager.getHolidays(Year.of(2021)))
      .filteredOn(holiday -> holiday.getPropertiesKey().equals("islamic.NEWYEAR"))
      .extracting(Holiday::getDate)
      .containsExactly(LocalDate.of(2021, AUGUST, 11));
  }

  /**
   * All national holidays of 2013 as listed in the SKB 3 Menteri, without any calculated date next to them.
   */
  @Test
  void ensuresHolidaysIn2013() {
    assertThat(HolidayManager.getInstance(create(INDONESIA)).getHolidays(Year.of(2013)))
      .extracting(Holiday::getDate)
      .containsExactlyInAnyOrder(
        LocalDate.of(2013, JANUARY, 1),
        LocalDate.of(2013, JANUARY, 24),
        LocalDate.of(2013, FEBRUARY, 10),
        LocalDate.of(2013, MARCH, 12),
        LocalDate.of(2013, MARCH, 29),
        LocalDate.of(2013, MAY, 9),
        LocalDate.of(2013, MAY, 25),
        LocalDate.of(2013, JUNE, 6),
        LocalDate.of(2013, AUGUST, 8),
        LocalDate.of(2013, AUGUST, 9),
        LocalDate.of(2013, AUGUST, 17),
        LocalDate.of(2013, OCTOBER, 15),
        LocalDate.of(2013, NOVEMBER, 5),
        LocalDate.of(2013, DECEMBER, 25)
      );
  }
}
