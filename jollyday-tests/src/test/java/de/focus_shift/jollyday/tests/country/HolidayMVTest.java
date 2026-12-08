package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.MALDIVES;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.JANUARY;
import static java.time.Month.JULY;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;

class HolidayMVTest {

  @Test
  void ensuresHolidays() {
    assertFor(MALDIVES)
      // Not in Employment Act s.97, but universally observed as a government/bank closure
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).and()
      // Added to Employment Act s.97 by the 9th Amendment (2026); observed in practice earlier
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", JULY, 26).and()
      .hasFixedHoliday("INDEPENDENCE_DAY_2", JULY, 27).and()
      // Commemorates the failure of the 3 November 1988 coup attempt
      .hasFixedHoliday("VICTORY_DAY", NOVEMBER, 3).and()
      // Commemorates the founding of the Second Republic on 11 November 1968
      .hasFixedHoliday("REPUBLIC_DAY", NOVEMBER, 11).and()
      // Not in Employment Act s.97, but observed as a government/bank closure in practice
      .hasIslamicHoliday("NEWYEAR").and()
      // National Day (Qaumee Dhuvas), 1 Rabi al-Awwal
      .hasIslamicHoliday("QAUMEE_DHUVAS").and()
      // Mawlid, 12 Rabi al-Awwal
      .hasIslamicHoliday("MAWLID_AN_NABI").and()
      // The Day Maldives Embraced Islam, 1 Rabi al-Thani
      .hasIslamicHoliday("EMBRACING_OF_ISLAM_DAY").and()
      // First Day of Ramadan
      .hasIslamicHoliday("RAMADAN").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("ID_AL_FITR_3").and()
      // Hajj Day / Day of Arafat
      .hasIslamicHoliday("ARAFAAT").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").and()
      .hasIslamicHoliday("ID_UL_ADHA_3")
      .check();
  }
}
