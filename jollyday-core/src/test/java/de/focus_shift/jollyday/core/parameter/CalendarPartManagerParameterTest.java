package de.focus_shift.jollyday.core.parameter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Properties;

import static org.assertj.core.api.Assertions.assertThat;

class CalendarPartManagerParameterTest {

  private CalendarPartManagerParameter sut;

  @BeforeEach
  void setUp() {

    final Properties properties = new Properties();
    properties.setProperty("somebody", "just told me");
    properties.setProperty("manager.impl", "managerImplClassName");

    sut = new CalendarPartManagerParameter("de", properties);
  }

  @Test
  void ensureToGetCalendarPartAsCacheKey() {
    assertThat(sut.createCacheKey()).isEqualTo("de{manager.impl=managerImplClassName, somebody=just told me}");
  }

  @Test
  void ensureToGetCalendarPartAsDisplayName() {
    assertThat(sut.getDisplayName()).isEqualTo("de");
  }

  @Test
  void ensureToCreateResourceUrl() {
    assertThat(sut.createResourceUrl().getFile())
      .endsWith("jollyday-core/target/classes/holidays/Holidays_de.xml");
  }

  @Test
  void ensureToReturnCorrectClassNameWithCalendarPart() {

    final Properties properties = new Properties();
    properties.setProperty("somebody", "just told me");
    properties.setProperty("manager.impl", "managerImplClassName");
    properties.setProperty("manager.impl.de", "managerImplClassNameDE");

    assertThat(new CalendarPartManagerParameter("de", properties).getManagerImplClassName())
      .isEqualTo("managerImplClassNameDE");
  }

  @Test
  void ensureToReturnCorrectClassNameWithoutCalendarPart() {
    assertThat(sut.getManagerImplClassName())
      .isEqualTo("managerImplClassName");
  }

  @Test
  void ensureToConfigurationFileName() {
    assertThat(CalendarPartManagerParameter.getConfigurationFileName("de"))
      .isEqualTo("holidays/Holidays_de.xml");
  }

  @Test
  void ensureToGetCorrectToString() {
    assertThat(sut)
      .hasToString("CalendarPartManagerParameter - de");
  }
}
