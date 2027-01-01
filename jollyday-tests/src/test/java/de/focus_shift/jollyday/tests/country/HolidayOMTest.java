package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static de.focus_shift.jollyday.core.HolidayCalendar.OMAN;
import static de.focus_shift.jollyday.core.HolidayType.OBSERVANCE;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.NOVEMBER;
import static java.time.Month.OCTOBER;

class HolidayOMTest {

  @Test
  void ensuresHolidays() {
    assertFor(OMAN)
      .hasFixedHoliday("ACCESSION_DAY", JANUARY, 11)
        .notValidBetween(Year.of(1972), Year.of(2022))
        .validFrom(Year.of(2023))
      .and()
      .hasFixedHoliday("RENAISSANCE_DAY", JULY, 23)
        .notValidBetween(Year.of(1972), Year.of(2005))
        .validBetween(Year.of(2006), Year.of(2019))
        .notValidBetween(Year.of(2020), Year.of(2500))
      .and()
      .hasFixedHoliday("WOMENS_DAY", OCTOBER, 17, OBSERVANCE)
        .notValidBetween(Year.of(1972), Year.of(2008))
        .validFrom(Year.of(2009))
      .and()
      .hasFixedHoliday("NATIONAL_DAY", NOVEMBER, 18)
        .validBetween(Year.of(1972), Year.of(2023))
        .notValidBetween(Year.of(2024), Year.of(2500))
      .and()
      .hasFixedHoliday("NATIONAL_DAY", NOVEMBER, 19)
        .validBetween(Year.of(1972), Year.of(2023))
        .notValidBetween(Year.of(2024), Year.of(2500))
      .and()
      .hasFixedHoliday("NATIONAL_DAY", NOVEMBER, 20)
        .notValidBetween(Year.of(1972), Year.of(2023))
        .validFrom(Year.of(2024))
      .and()
      .hasFixedHoliday("NATIONAL_DAY", NOVEMBER, 21)
        .notValidBetween(Year.of(1972), Year.of(2023))
        .validFrom(Year.of(2024))
      .and()
      .hasIslamicHoliday("NEWYEAR").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      .hasIslamicHoliday("LAILAT_AL_MIRAJ").and()
      .hasIslamicHoliday("RAMADAN_END").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ID_AL_FITR_3").and()
      .hasIslamicHoliday("ARAFAAT").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").and()
      .hasIslamicHoliday("ID_UL_ADHA_3")
      .check();
  }
}
