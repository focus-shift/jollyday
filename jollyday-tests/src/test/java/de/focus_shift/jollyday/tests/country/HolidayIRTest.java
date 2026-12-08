package de.focus_shift.jollyday.tests.country;

import org.junit.jupiter.api.Test;


import static de.focus_shift.jollyday.core.HolidayCalendar.IRAN;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.*;

class HolidayIRTest {

  @Test
  void ensuresHolidays() {
    assertFor(IRAN)
      // Bahman 22: Anniversary of the victory of the Islamic Revolution (1979)
      .hasFixedHoliday("VICTORY_OF_ISLAMIC_REVOLUTION", FEBRUARY, 11).and()
      // Esfand 29: Nationalization of the Iranian oil industry (1951)
      .hasFixedHoliday("OIL_INDUSTRY_NATIONALIZATION_DAY", MARCH, 20).and()
      // Farvardin 1-4: Nowruz
      .hasFixedHoliday("NOWRUZ", MARCH, 21).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 22).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 23).and()
      .hasFixedHoliday("NOWRUZ", MARCH, 24).and()
      // Farvardin 12: Islamic Republic Day
      .hasFixedHoliday("ISLAMIC_REPUBLIC_DAY", APRIL, 1).and()
      // Farvardin 13: Sizdah Bedar (Nature Day)
      .hasFixedHoliday("SIZDAH_BEDAR", APRIL, 2).and()
      // Khordad 14: Demise of Imam Khomeini
      .hasFixedHoliday("DEMISE_OF_IMAM_KHOMEINI", JUNE, 4).and()
      // Khordad 15: Uprising of 15 Khordad
      .hasFixedHoliday("FIFTEENTH_OF_KHORDAD_UPRISING", JUNE, 5).and()
      // Islamic (lunar Hijri) holidays
      .hasIslamicHoliday("TASUA").and()
      .hasIslamicHoliday("ASCHURA").and()
      .hasIslamicHoliday("ARBAEEN").and()
      .hasIslamicHoliday("DEATH_OF_MUHAMMAD_AND_HASAN_MOJTABA").and()
      .hasIslamicHoliday("DEATH_OF_IMAM_REZA").and()
      .hasIslamicHoliday("DEATH_OF_IMAM_HASAN_ASKARI").and()
      .hasIslamicHoliday("BIRTH_OF_MUHAMMAD_AND_IMAM_SADIQ").and()
      .hasIslamicHoliday("DEATH_OF_FATIMA").and()
      .hasIslamicHoliday("BIRTH_OF_IMAM_ALI").and()
      .hasIslamicHoliday("EID_E_MABATH", true).and()
      .hasIslamicHoliday("BIRTH_OF_IMAM_MAHDI", true).and()
      .hasIslamicHoliday("DEATH_OF_IMAM_ALI").and()
      .hasIslamicHoliday("ID_AL_FITR").and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasIslamicHoliday("DEATH_OF_IMAM_SADIQ").and()
      .hasIslamicHoliday("ID_UL_ADHA").and()
      .hasIslamicHoliday("ID_AL_GHADIR")
      .check();
  }
}
