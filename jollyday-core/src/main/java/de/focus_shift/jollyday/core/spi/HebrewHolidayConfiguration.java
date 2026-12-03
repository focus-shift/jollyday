package de.focus_shift.jollyday.core.spi;

import org.jspecify.annotations.NonNull;

/**
 * Represents the configuration of a holiday on a fixed date of the Hebrew calendar that can be
 *
 * <ul>
 *   <li>Movable</li>
 *   <li>Limited</li>
 *   <li>Described</li>
 * </ul>
 * <p>
 * and has a special {@link HebrewHolidayType}.
 * <p>
 * The {@link de.focus_shift.jollyday.core.parser.impl.HebrewHolidayParser} is used.
 */
public interface HebrewHolidayConfiguration extends Described, Limited, Movable {

  enum HebrewHolidayType {
    /** 1 Tishrei */
    ROSH_HASHANAH,
    /** 2 Tishrei */
    ROSH_HASHANAH_2,
    /** 10 Tishrei */
    YOM_KIPPUR,
    /** 15 Tishrei */
    SUKKOT,
    /** 22 Tishrei, which is also Simchat Torah in Israel */
    SHEMINI_ATZERET,
    /** 15 Nisan */
    PESACH,
    /** 21 Nisan */
    PESACH_7,
    /** 27 Nisan, Yom HaShoah */
    HOLOCAUST_REMEMBRANCE_DAY,
    /** 4 Iyar, Yom HaZikaron */
    MEMORIAL_DAY,
    /** 5 Iyar, Yom HaAtzmaut */
    INDEPENDENCE_DAY,
    /** 6 Sivan */
    SHAVUOT,
    /** 9 Av */
    TISHA_BAV
  }

  /**
   * Describes the {@link HebrewHolidayType}
   *
   * @return the type of the Hebrew holiday
   */
  @NonNull HebrewHolidayType type();

  @Override
  default @NonNull String descriptionPropertiesKeyPrefix() {
    return "hebrew";
  }
}
