package de.focus_shift.jollyday.core;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

import static de.focus_shift.jollyday.core.util.ResourceUtil.getHolidayDescription;

/**
 * Represents the holiday and contains the actual date and an localized
 * description.
 */
public final class Holiday implements Comparable<Holiday> {
  /**
   * Total order consistent with {@link #equals(Object)}: date, then properties key, then type.
   */
  private static final Comparator<Holiday> BY_DATE_PROPERTIES_KEY_AND_TYPE = Comparator
    .comparing(Holiday::getDate)
    .thenComparing(Holiday::getPropertiesKey)
    .thenComparing(Holiday::getType);

  /**
   * The calculated hashcode cached for performance.
   */
  private int hashCode;
  /**
   * The date the holiday occurs.
   */
  private final LocalDate actualDate;
  /**
   * The observed date of the holiday.
   */
  private final LocalDate observedDate;
  /**
   * The properties key to retrieve the description with.
   */
  private final String propertiesKey;
  /**
   * The type of holiday. e.g. official holiday or not.
   */
  private final HolidayType type;

  /**
   * Constructs a holiday for a date using the provided properties key to
   * retrieve the description with.
   *
   * @param actualDate    a {@link LocalDate} object.
   * @param propertiesKey a {@link java.lang.String} object.
   * @param type          a {@link HolidayType} object.
   */
  public Holiday(@NonNull final LocalDate actualDate, @Nullable final String propertiesKey, @NonNull final HolidayType type) {
    this(actualDate, null, propertiesKey, type);
  }

  /**
   * Constructs a holiday for a date using the provided properties key to
   * retrieve the description with.
   *
   * @param actualDate    a {@link LocalDate} object.
   * @param observedDate  a {@link LocalDate} object.
   * @param propertiesKey a {@link java.lang.String} object.
   * @param type          a {@link HolidayType} object.
   */
  public Holiday(@NonNull final LocalDate actualDate, @Nullable final LocalDate observedDate, @Nullable final String propertiesKey, @NonNull final HolidayType type) {
    super();
    this.type = type;
    this.actualDate = actualDate;
    this.observedDate = observedDate;
    this.propertiesKey = propertiesKey == null ? "" : propertiesKey;
  }

  /**
   * Returns the calculated holiday date.
   * <p>
   * If the holiday is {@link de.focus_shift.jollyday.core.spi.Movable} and the holiday was moved, then:
   * <ul>
   *  <li>the observed holiday date is given</li>
   *  <li>otherwise, the actual holiday date</li>
   * </ul>
   *  @return if holiday was moved the observed date, otherwise the actual date
   */
  public @NonNull LocalDate getDate() {
    return Optional.ofNullable(observedDate).orElse(actualDate);
  }

  /**
   * <p>
   * Returns the actual date.
   * <p>
   * If you want the observed holiday date then use {@link #getObservedDate()}
   * </p>
   *
   * @return the actual holiday date
   */
  public @NonNull LocalDate getActualDate() {
    return actualDate;
  }

  /**
   * <p>
   * Getter for the field <code>observedDate</code>.
   * </p>
   *
   * @return the observed holiday date as optional
   */
  public @NonNull Optional<LocalDate> getObservedDate() {
    return Optional.ofNullable(observedDate);
  }

  /**
   * <p>
   * Getter for the field <code>propertiesKey</code>.
   * </p>
   *
   * @return the holidays properties key
   */
  public @NonNull String getPropertiesKey() {
    return propertiesKey;
  }

  /**
   * The description read with the default locale.
   *
   * @return Description for this holiday
   */
  public @NonNull String getDescription() {
    return getHolidayDescription(getPropertiesKey());
  }

  /**
   * The description read with the provided locale.
   *
   * @param locale a {@link java.util.Locale} object.
   * @return Description for this holiday
   */
  public @NonNull String getDescription(Locale locale) {
    return getHolidayDescription(locale, getPropertiesKey());
  }

  @Override
  public boolean equals(final Object obj) {
    if (obj == null || getClass() != obj.getClass()) {
      return false;
    }

    final Holiday holiday = (Holiday) obj;
    return Objects.equals(getDate(), holiday.getDate()) &&
      Objects.equals(propertiesKey, holiday.propertiesKey) &&
      type == holiday.type;
  }

  @Override
  public int hashCode() {
    if (hashCode == 0) {
      hashCode = Objects.hash(getDate(), propertiesKey, type);
    }
    return hashCode;
  }

  @Override
  public String toString() {
    return getDate() + " (" + getDescription() + ")";
  }

  /**
   * Gets the type holiday.
   *
   * @return the type holiday
   */
  public @NonNull HolidayType getType() {
    return type;
  }

  /**
   * Compares this holiday to another holiday.
   * <p>
   * The comparison is primarily based on the date, from earliest to latest by using the LocalDate comparator.
   * Holidays on the same date are ordered by their properties key and then by their type,
   * so that the ordering is consistent with {@link #equals(Object)}.
   *
   * @param other the other holiday to compare to, not null
   * @return the comparator value, negative if less, positive if greater
   */
  @Override
  public int compareTo(final Holiday other) {
    return BY_DATE_PROPERTIES_KEY_AND_TYPE.compare(this, other);
  }
}
