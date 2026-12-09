package de.focus_shift.jollyday.jackson;

import de.focus_shift.jollyday.core.util.XmlUtil;
import de.focus_shift.jollyday.jackson.mapping.Configuration;
import org.jspecify.annotations.NonNull;
import tools.jackson.dataformat.xml.XmlFactory;
import tools.jackson.dataformat.xml.XmlMapper;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamReader;
import javax.xml.transform.stax.StAXSource;
import javax.xml.validation.Schema;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static tools.jackson.databind.PropertyNamingStrategies.UPPER_CAMEL_CASE;

public class JacksonXMLMapper {

  private static final XMLInputFactory XML_INPUT_FACTORY = XmlUtil.createHardenedXmlInputFactory();

  private static final XmlMapper mapper = XmlMapper.builder(XmlFactory.builder().xmlInputFactory(XML_INPUT_FACTORY).build())
    .propertyNamingStrategy(UPPER_CAMEL_CASE)
    .build();

  /**
   * Jackson does not validate, and silently skips unknown or misspelled elements and attributes.
   * Every configuration is therefore checked against the holiday XSD before it is read.
   */
  private static final Schema HOLIDAY_SCHEMA = XmlUtil.loadHolidaySchema();

  /**
   * Validates the configuration from the stream against the holiday schema and unmarshalls it.
   * Uses <code>jackson</code> for this.
   *
   * @param stream a {@link InputStream} object.
   * @return The unmarshalled configuration.
   */
  public @NonNull Configuration unmarshallConfiguration(@NonNull final InputStream stream) {
    try {
      final byte[] xml = stream.readAllBytes();
      final XMLStreamReader xmlStreamReader = XML_INPUT_FACTORY.createXMLStreamReader(new ByteArrayInputStream(xml));
      try {
        HOLIDAY_SCHEMA.newValidator().validate(new StAXSource(xmlStreamReader));
      } finally {
        xmlStreamReader.close();
      }
      return mapper.readValue(xml, Configuration.class);
    } catch (Exception e) {
      throw new IllegalStateException("Cannot parse holidays XML file.", e);
    }
  }
}
