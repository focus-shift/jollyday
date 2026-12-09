package de.focus_shift.jollyday.core.util;

import org.jspecify.annotations.NonNull;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.stream.XMLInputFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import java.io.IOException;
import java.io.InputStream;

/**
 * Hardened XML parsing and the holiday schema, shared by the XML binding modules.
 */
public final class XmlUtil {

  private static final String SCHEMA_RESOURCE = "focus_shift.de/jollyday/schema/holiday/holiday.xsd";

  private XmlUtil() {
    // ok
  }

  /**
   * Loads the holiday schema. A {@link Schema} is thread-safe and can be shared, its validators can not.
   *
   * @return the holiday schema
   */
  public static @NonNull Schema loadHolidaySchema() {
    return loadSchema(ClassLoadingUtil.getClassloader());
  }

  static @NonNull Schema loadSchema(@NonNull final ClassLoader classLoader) {
    try (InputStream schemaStream = classLoader.getResourceAsStream(SCHEMA_RESOURCE)) {
      if (schemaStream == null) {
        throw new IllegalStateException("Cannot find holiday schema on the classpath: " + SCHEMA_RESOURCE);
      }
      return createHardenedSchemaFactory().newSchema(new StreamSource(schemaStream));
    } catch (IOException | SAXException exception) {
      throw new IllegalStateException("Cannot load holiday schema: " + SCHEMA_RESOURCE, exception);
    }
  }

  /**
   * Creates an {@link XMLInputFactory} hardened against XXE. DTD processing and external entity
   * resolution are disabled, so a {@code <!DOCTYPE ...>} declaration is rejected rather than resolved.
   * This is set explicitly instead of relying on the defaults of whichever StAX provider is on the
   * classpath, which could change if a consumer swaps or downgrades that provider.
   *
   * @return the hardened factory
   */
  public static @NonNull XMLInputFactory createHardenedXmlInputFactory() {
    final XMLInputFactory factory = XMLInputFactory.newFactory();
    factory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
    factory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
    return factory;
  }

  /**
   * Schema factory hardened against XXE. External DTDs and external schema documents are not
   * accessed while the holiday XSD is compiled, so neither the bundled schema nor a replacement on a
   * consumer's classpath can pull in a document from the file system or the network.
   */
  private static @NonNull SchemaFactory createHardenedSchemaFactory() throws SAXException {
    final SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
    factory.setProperty(XMLConstants.ACCESS_EXTERNAL_DTD, "");
    factory.setProperty(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
    return factory;
  }
}
