package de.focus_shift.jollyday.core.calendar;

/**
 * The months of the Hebrew calendar, in the order they occur in a year that starts with {@link #TISHREI}.
 * <p>
 * A leap year has thirteen months: {@link #ADAR} then stands for Adar I and {@link #ADAR_II} follows it.
 * In a common year there is a single Adar, and {@link #ADAR_II} does not exist.
 * <p>
 * The months are named rather than numbered because the two numbering conventions in use (counting from
 * Nisan or from Tishrei) both shift by one month in leap years.
 */
public enum HebrewMonth {
  TISHREI,
  CHESHVAN,
  KISLEV,
  TEVET,
  SHEVAT,
  /**
   * Adar in a common year, Adar I in a leap year.
   */
  ADAR,
  /**
   * Adar II, only in leap years.
   */
  ADAR_II,
  NISAN,
  IYAR,
  SIVAN,
  TAMMUZ,
  AV,
  ELUL
}
