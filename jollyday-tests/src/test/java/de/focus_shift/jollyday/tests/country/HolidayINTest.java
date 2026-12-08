package de.focus_shift.jollyday.tests.country;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.HolidayManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;

import static de.focus_shift.jollyday.core.HolidayCalendar.INDIA;
import static de.focus_shift.jollyday.core.ManagerParameters.create;
import static de.focus_shift.jollyday.tests.CalendarCheckerApi.assertFor;
import static java.time.Month.APRIL;
import static java.time.Month.AUGUST;
import static java.time.Month.DECEMBER;
import static java.time.Month.FEBRUARY;
import static java.time.Month.JANUARY;
import static java.time.Month.MAY;
import static java.time.Month.NOVEMBER;
import static java.time.Month.OCTOBER;
import static org.assertj.core.api.Assertions.assertThat;

class HolidayINTest {

  private static final List<String> MUHARRAM_SUBDIVISIONS = List.of(
    "an", "ap", "br", "ch", "cg", "dl", "hp", "jk", "ka", "kl", "ld", "mp", "mh", "mz", "od", "rj", "tn", "ts", "up", "uk", "wb"
  );
  private static final List<String> MILAD_UN_NABI_SUBDIVISIONS = List.of(
    "an", "ap", "cg", "dl", "dh", "jk", "jh", "ka", "kl", "ld", "mp", "mh", "mn", "mz", "nl", "od", "py", "rj", "tn", "ts", "up", "uk"
  );

  @Test
  void ensuresHolidays() {
    assertFor(INDIA)
      .hasFixedHoliday("REPUBLIC_DAY", JANUARY, 26).and()
      .hasFixedHoliday("INDEPENDENCE_DAY", AUGUST, 15).and()
      .hasFixedHoliday("GHANDIS_BIRTHDAY", OCTOBER, 2).and()
      .hasIslamicHoliday("ID_AL_FITR_2").and()
      .hasFixedHoliday("BUDDHA_PURNIMA", MAY, 7).validBetween(Year.of(2020), Year.of(2020)).and()
      .hasFixedHoliday("BUDDHA_PURNIMA", MAY, 26).validBetween(Year.of(2021), Year.of(2021)).and()
      .hasFixedHoliday("BUDDHA_PURNIMA", MAY, 16).validBetween(Year.of(2022), Year.of(2022)).and()
      .hasFixedHoliday("BUDDHA_PURNIMA", MAY, 5).validBetween(Year.of(2023), Year.of(2023)).and()
      .hasFixedHoliday("BUDDHA_PURNIMA", MAY, 23).validBetween(Year.of(2024), Year.of(2024)).and()
      .hasFixedHoliday("BUDDHA_PURNIMA", MAY, 12).validBetween(Year.of(2025), Year.of(2025)).and()
      .hasFixedHoliday("BUDDHA_PURNIMA", MAY, 1).validBetween(Year.of(2026), Year.of(2026)).and()
      .hasFixedHoliday("BUDDHA_PURNIMA", MAY, 20).validBetween(Year.of(2027), Year.of(2027)).and()

      // Andaman and Nicobar Islands
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("an").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("an").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("an").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("an").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("an").and()

      // Andhra Pradesh
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("ap").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("ap").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("ap").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("ap").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("ap").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("ap").and()

      // Arunāchal Pradesh
      .hasFixedHoliday("STATEHOOD", FEBRUARY, 20).inSubdivision("ar").and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).inSubdivision("ar").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("ar").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("ar").and()

      // Assam
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("as").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("as").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("as").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("as").and()

      // Bihār
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("br").and()
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("br").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("br").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("br").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("br").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("br").and()

      // Chandīgarh
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("ch").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("ch").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("ch").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("ch").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("ch").and()

      // Chhattīsgarh
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("cg").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("cg").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("cg").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("cg").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("cg").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("cg").and()

      // Delhi
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("dl").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("dl").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("dl").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("dl").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("dl").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("dl").and()

      // Dādra and Nagar Haveli and Damān and Diu
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("dh").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("dh").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("dh").and()

      // Goa
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("ga").and()
      .hasFixedHoliday("ST_FRANCIS_XAVIER", DECEMBER, 3).inSubdivision("ga").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("ga").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("ga").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("ga").and()

      // Gujarāt
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("gj").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("gj").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("gj").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("gj").and()

      // Haryāna
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("hr").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("hr").and()

      // Himāchal Pradesh
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("hp").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("hp").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("hp").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("hp").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("hp").and()

      // Jammu and Kashmīr
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("jk").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("jk").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("jk").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("jk").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("jk").and()

      // Jhārkhand
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("jh").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("jh").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("jh").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("jh").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("jh").and()

      // Karnātaka
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("ka").and()
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("ka").and()
      .hasFixedHoliday("KARNATAKA_RAJYOTSAVA", NOVEMBER, 1).inSubdivision("ka").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("ka").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("ka").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("ka").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("ka").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("ka").and()

      // Kerala
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("kl").and()
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("kl").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("kl").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("kl").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("kl").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("kl").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("kl").and()

      // Lakshadweep
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("ld").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("ld").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("ld").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("ld").and()

      // Madhya Pradesh
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("mp").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("mp").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("mp").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("mp").and()

      // Mahārāshtra
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("mh").and()
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("mh").and()
      .hasFixedHoliday("SHIVAJI_JAYANTI", FEBRUARY, 19).inSubdivision("mh").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("mh").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("mh").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("mh").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("mh").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("mh").and()

      // Manipur
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("mn").and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).inSubdivision("mn").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("mn").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("mn").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("mn").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("mn").and()

      // Meghālaya
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).inSubdivision("ml").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("ml").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("ml").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("ml").and()

      // Mizoram
      .hasFixedHoliday("STATEHOOD", FEBRUARY, 20).inSubdivision("mz").and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).inSubdivision("mz").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("mz").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("mz").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("mz").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("mz").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("mz").and()

      // Nāgāland
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).inSubdivision("nl").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("nl").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("nl").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("nl").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("nl").and()

      // Odisha
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("od").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("od").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("od").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("od").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("od").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("od").and()

      // Puducherry
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("py").and()
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("py").and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).inSubdivision("py").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("py").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("py").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("py").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("py").and()

      // Punjab
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("pb").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("pb").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("pb").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("pb").and()

      // Rājasthān
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("rj").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("rj").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("rj").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("rj").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("rj").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("rj").and()

      // Sikkim
      .hasFixedHoliday("STATEHOOD", MAY, 16).inSubdivision("sk").and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).inSubdivision("sk").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("sk").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("sk").and()

      // Tamil Nādu
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("tn").and()
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("tn").and()
      .hasFixedHoliday("NEW_YEAR", JANUARY, 1).inSubdivision("tn").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("tn").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("tn").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("tn").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("tn").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("tn").and()

      // Telangāna
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("ts").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("ts").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("ts").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("ts").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("ts").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("ts").and()

      // Tripura
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("tr").and()
      .hasFixedHoliday("SUBHAS_CHANDRA_BOSE_JAYANTI", JANUARY, 23).inSubdivision("tr").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("tr").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("tr").and()

      // Uttar Pradesh
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("up").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("up").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("up").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("up").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("up").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("up").and()

      // Uttarākhand
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("uk").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("uk").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("uk").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("uk").and()
      .hasIslamicHoliday("MAWLID_AN_NABI").inSubdivision("uk").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("uk").and()

      // West Bengal
      .hasFixedHoliday("LABOUR_DAY", MAY, 1).inSubdivision("wb").and()
      .hasFixedHoliday("AMBEDKAR_JAYANTI", APRIL, 14).inSubdivision("wb").and()
      .hasFixedHoliday("SUBHAS_CHANDRA_BOSE_JAYANTI", JANUARY, 23).inSubdivision("wb").and()
      .hasFixedHoliday("CHRISTMAS", DECEMBER, 25).inSubdivision("wb").and()
      .hasChristianHoliday("GOOD_FRIDAY").inSubdivision("wb").and()
      .hasIslamicHoliday("ASCHURA").inSubdivision("wb").and()
      .hasIslamicHoliday("ID_UL_ADHA_2").inSubdivision("wb")
      .check();
  }

  @ParameterizedTest
  @CsvSource({
    "2020-08-30",
    "2021-08-19",
    "2022-08-09",
    "2023-07-29",
    "2024-07-17",
    "2025-07-06",
    "2026-06-26",
    "2027-06-16"
  })
  void ensuresMuharramOnTheDateOfTheDoPTHolidayList(final LocalDate muharram) {
    final HolidayManager holidayManager = HolidayManager.getInstance(create(INDIA));

    for (final String subdivision : MUHARRAM_SUBDIVISIONS) {
      assertThat(holidayManager.getHolidays(Year.of(muharram.getYear()), subdivision))
        .filteredOn(holiday -> holiday.getPropertiesKey().equals("islamic.ASCHURA"))
        .extracting(Holiday::getDate)
        .as("Muharram in subdivision '%s'", subdivision)
        .containsExactly(muharram);
    }
  }

  @ParameterizedTest
  @CsvSource({
    "2020-10-30",
    "2021-10-19",
    "2022-10-09",
    "2023-09-28",
    "2024-09-16",
    "2025-09-05",
    "2026-08-26",
    "2027-08-15"
  })
  void ensuresMiladUnNabiOnTheDateOfTheDoPTHolidayList(final LocalDate miladUnNabi) {
    final HolidayManager holidayManager = HolidayManager.getInstance(create(INDIA));

    for (final String subdivision : MILAD_UN_NABI_SUBDIVISIONS) {
      assertThat(holidayManager.getHolidays(Year.of(miladUnNabi.getYear()), subdivision))
        .filteredOn(holiday -> holiday.getPropertiesKey().equals("islamic.MAWLID_AN_NABI"))
        .extracting(Holiday::getDate)
        .as("Milad-un-Nabi in subdivision '%s'", subdivision)
        .containsExactly(miladUnNabi);
    }
  }

  @ParameterizedTest
  @CsvSource({
    "2025-04-18",
    "2026-04-03"
  })
  void ensuresGoodFridayInGujaratAndMaharashtra(final LocalDate goodFriday) {
    final HolidayManager holidayManager = HolidayManager.getInstance(create(INDIA));

    for (final String subdivision : List.of("gj", "mh")) {
      assertThat(holidayManager.getHolidays(Year.of(goodFriday.getYear()), subdivision))
        .filteredOn(holiday -> holiday.getPropertiesKey().equals("christian.GOOD_FRIDAY"))
        .extracting(Holiday::getDate)
        .as("Good Friday in subdivision '%s'", subdivision)
        .containsExactly(goodFriday);
    }
  }
}
