package de.focus_shift.jollyday.core.parser.impl;

import de.focus_shift.jollyday.core.Holiday;
import de.focus_shift.jollyday.core.parser.HolidayParser;
import de.focus_shift.jollyday.core.parser.functions.CalculateRelativeDatesFromChronologyWithinGregorianYear;
import de.focus_shift.jollyday.core.parser.functions.CreateHoliday;
import de.focus_shift.jollyday.core.parser.functions.MoveDateRelative;
import de.focus_shift.jollyday.core.parser.predicates.ValidLimitation;
import de.focus_shift.jollyday.core.spi.HolidayConfigurations;
import org.jspecify.annotations.NonNull;

import java.time.LocalDate;
import java.time.Year;
import java.time.chrono.HijrahChronology;
import java.util.List;
import java.util.stream.Stream;

import static java.time.DayOfWeek.FRIDAY;
import static java.time.temporal.TemporalAdjusters.nextOrSame;
import static java.time.temporal.TemporalAdjusters.previousOrSame;

/**
 * This parser calculates gregorian dates for the different islamic holidays.
 */
public class IslamicHolidayParser implements HolidayParser {

  public static final HijrahChronology HIJRAH = HijrahChronology.INSTANCE;

  @Override
  public @NonNull List<Holiday> parse(@NonNull final Year year, @NonNull final HolidayConfigurations holidays) {
    return holidays.islamicHolidays().stream()
      .filter(new ValidLimitation(year))
      .flatMap(islamicHoliday -> {

        final int offset = islamicHoliday.offset();

        final Stream<LocalDate> islamicHolidays = switch (islamicHoliday.type()) {
          case NEWYEAR ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(1, 1, HIJRAH, offset).apply(year);
          case TASUA ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(1, 9, HIJRAH, offset).apply(year);
          case ASCHURA ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(1, 10, HIJRAH, offset).apply(year);
          case GRAND_MAGAL_OF_TOUBA ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(2, 18, HIJRAH, offset).apply(year);
          case MAWLID_AN_NABI ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(3, 12, HIJRAH, offset).apply(year);
          case LAILAT_AL_MIRAJ ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(7, 27, HIJRAH, offset).apply(year);
          case LAILAT_AL_BARAT ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(8, 15, HIJRAH, offset).apply(year);
          case RAMADAN ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(9, 1, HIJRAH, offset).apply(year);
          case NUZUL_AL_QURAN ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(9, 17, HIJRAH, offset).apply(year);
          case LAILAT_AL_QADR ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(9, 27, HIJRAH, offset).apply(year);
          // The Friday lies in the week before 1 Shawwal. That week can span New Year, so it is searched
          // from its last day backwards and from its first day forwards, keeping Fridays within the year.
          case JUMUATUL_WIDA -> Stream.concat(
              new CalculateRelativeDatesFromChronologyWithinGregorianYear(10, 1, HIJRAH, offset - 1).apply(year)
                .map(localDate -> localDate.with(previousOrSame(FRIDAY))),
              new CalculateRelativeDatesFromChronologyWithinGregorianYear(10, 1, HIJRAH, offset - 7).apply(year)
                .map(localDate -> localDate.with(nextOrSame(FRIDAY))))
            .filter(localDate -> localDate.getYear() == year.getValue())
            .distinct();
          case RAMADAN_END ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(10, 1, HIJRAH, offset - 1).apply(year);
          case ID_AL_FITR ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(10, 1, HIJRAH, offset).apply(year);
          case ID_AL_FITR_2 ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(10, 2, HIJRAH, offset).apply(year);
          case ID_AL_FITR_3 ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(10, 3, HIJRAH, offset).apply(year);
          case ARAFAAT ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(12, 9, HIJRAH, offset).apply(year);
          case ID_UL_ADHA ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(12, 10, HIJRAH, offset).apply(year);
          case ID_UL_ADHA_2 ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(12, 11, HIJRAH, offset).apply(year);
          case ID_UL_ADHA_3 ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(12, 12, HIJRAH, offset).apply(year);
          case ID_AL_GHADIR ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(12, 18, HIJRAH, offset).apply(year);
          case QAUMEE_DHUVAS ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(3, 1, HIJRAH, offset).apply(year);
          case EMBRACING_OF_ISLAM_DAY ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(4, 1, HIJRAH, offset).apply(year);
          case ARBAEEN ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(2, 20, HIJRAH, offset).apply(year);
          case DEATH_OF_MUHAMMAD_AND_HASAN_MOJTABA ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(2, 28, HIJRAH, offset).apply(year);
          case DEATH_OF_IMAM_REZA ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(2, 29, HIJRAH, offset).apply(year);
          case DEATH_OF_IMAM_HASAN_ASKARI ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(3, 8, HIJRAH, offset).apply(year);
          case BIRTH_OF_MUHAMMAD_AND_IMAM_SADIQ ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(3, 17, HIJRAH, offset).apply(year);
          case DEATH_OF_FATIMA ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(6, 3, HIJRAH, offset).apply(year);
          case BIRTH_OF_IMAM_ALI ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(7, 13, HIJRAH, offset).apply(year);
          case DEATH_OF_IMAM_ALI ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(9, 21, HIJRAH, offset).apply(year);
          case DEATH_OF_IMAM_SADIQ ->
            new CalculateRelativeDatesFromChronologyWithinGregorianYear(10, 25, HIJRAH, offset).apply(year);
        };

        return islamicHolidays
          .map(date -> new DescribedDateHolder(islamicHoliday, date, new MoveDateRelative(date).apply(islamicHoliday).orElse(null)))
          .map(describedDateHolder -> new CreateHoliday(describedDateHolder.getActualDate(), describedDateHolder.getObservedDate()).apply(islamicHoliday));

      })
      .toList();
  }
}
