package de.focus_shift.jollyday.jackson.mapping;

import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public class IslamicHoliday extends MoveableHoliday {

  @JacksonXmlProperty(localName = "type", isAttribute = true)
  protected IslamicHolidayType type;

  @JacksonXmlProperty(localName = "offset", isAttribute = true)
  protected int offset;

  /**
   * Gets the value of the type property.
   *
   * @return possible object is
   * {@link IslamicHolidayType }
   */
  public IslamicHolidayType getType() {
    return type;
  }

  /**
   * Sets the value of the type property.
   *
   * @param value allowed object is
   *              {@link IslamicHolidayType }
   */
  public void setType(IslamicHolidayType value) {
    this.type = value;
  }

  /**
   * Gets the value of the offset property.
   *
   * @return the offset in days
   */
  public int getOffset() {
    return offset;
  }

  /**
   * Sets the value of the offset property.
   *
   * @param value the offset in days
   */
  public void setOffset(int value) {
    this.offset = value;
  }

}
