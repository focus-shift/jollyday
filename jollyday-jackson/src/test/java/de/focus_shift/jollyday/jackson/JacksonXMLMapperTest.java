package de.focus_shift.jollyday.jackson;

import de.focus_shift.jollyday.jackson.mapping.Configuration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class JacksonXMLMapperTest {

  @ParameterizedTest
  @ValueSource(strings = {"Holidays_at.xml", "Holidays_de.xml", "Holidays_gb.xml", "Holidays_ua.xml", "Holidays_tr.xml", "Holidays_za.xml"})
  void unmarshalRealResource(String holidayFileName) {
    final JacksonXMLMapper sut = new JacksonXMLMapper();
    final InputStream inputStream = getClass().getClassLoader().getResourceAsStream("holidays/" + holidayFileName);
    final Configuration configuration = sut.unmarshallConfiguration(inputStream);
    assertThat(configuration.getHolidays()).isNotNull();
  }

  @Test
  void rejectsXmlWithDoctypeToPreventXxe() {
    final JacksonXMLMapper sut = new JacksonXMLMapper();
    final String maliciousXml = """
      <?xml version="1.0" encoding="UTF-8"?>
      <!DOCTYPE Configuration [<!ENTITY xxe SYSTEM "file:///etc/passwd">]>
      <Configuration hierarchy="test" description="&xxe;"></Configuration>
      """;
    final InputStream inputStream = new ByteArrayInputStream(maliciousXml.getBytes(StandardCharsets.UTF_8));

    assertThatThrownBy(() -> sut.unmarshallConfiguration(inputStream))
      .isInstanceOf(IllegalStateException.class);
  }

  @ParameterizedTest
  @ValueSource(strings = {
    "<Fixed month=\"JANUARY\" day=\"1\" validfrom=\"2020\" descriptionPropertiesKey=\"NEW_YEAR\"/>",
    "<Fixd month=\"JANUARY\" day=\"1\" descriptionPropertiesKey=\"NEW_YEAR\"/>",
    "<ChristianHoliday type=\"GOOD_FRIDAY\"/><Fixed month=\"JANUARY\" day=\"1\" descriptionPropertiesKey=\"NEW_YEAR\"/>",
    "<RelativeToEasterSunday descriptionPropertiesKey=\"ASCENSION_DAY\"><chronology>GREGORIAN</chronology></RelativeToEasterSunday>",
  })
  void rejectsHolidaysThatViolateTheSchema(final String holidays) {
    final JacksonXMLMapper sut = new JacksonXMLMapper();
    final String xml = """
      <?xml version="1.0" encoding="UTF-8"?>
      <Configuration hierarchy="xx" description="Test" xmlns="https://focus_shift.de/jollyday/schema/holiday">
        <Holidays>%s</Holidays>
      </Configuration>
      """.formatted(holidays);
    final InputStream inputStream = new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8));

    assertThatThrownBy(() -> sut.unmarshallConfiguration(inputStream))
      .isInstanceOf(IllegalStateException.class);
  }
}
