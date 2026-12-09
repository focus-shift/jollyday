package de.focus_shift.jollyday.core.util;

import org.junit.jupiter.api.Test;
import org.xml.sax.SAXException;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class XmlUtilTest {

  @Test
  void loadsTheHolidaySchema() {
    assertThat(XmlUtil.loadHolidaySchema()).isNotNull();
  }

  @Test
  void failsWhenTheHolidaySchemaIsNotOnTheClassPath() {
    final ClassLoader withoutSchema = classLoaderProviding(null);

    assertThatThrownBy(() -> XmlUtil.loadSchema(withoutSchema))
      .isInstanceOf(IllegalStateException.class)
      .hasMessage("Cannot find holiday schema on the classpath: focus_shift.de/jollyday/schema/holiday/holiday.xsd")
      .hasNoCause();
  }

  @Test
  void failsWhenTheHolidaySchemaResourceIsNotASchema() {
    final ClassLoader withBrokenSchema = classLoaderProviding(new ByteArrayInputStream("<not-a-schema/>".getBytes(StandardCharsets.UTF_8)));

    assertThatThrownBy(() -> XmlUtil.loadSchema(withBrokenSchema))
      .isInstanceOf(IllegalStateException.class)
      .hasMessage("Cannot load holiday schema: focus_shift.de/jollyday/schema/holiday/holiday.xsd")
      .hasCauseInstanceOf(SAXException.class);
  }

  @Test
  void failsWhenTheHolidaySchemaResourceCannotBeRead() {
    final ClassLoader withUnreadableSchema = classLoaderProviding(new InputStream() {
      @Override
      public int read() throws IOException {
        throw new IOException("schema resource is not readable");
      }
    });

    assertThatThrownBy(() -> XmlUtil.loadSchema(withUnreadableSchema))
      .isInstanceOf(IllegalStateException.class)
      .hasMessage("Cannot load holiday schema: focus_shift.de/jollyday/schema/holiday/holiday.xsd");
  }

  private static ClassLoader classLoaderProviding(final InputStream resource) {
    return new ClassLoader(XmlUtilTest.class.getClassLoader()) {
      @Override
      public InputStream getResourceAsStream(final String name) {
        return resource;
      }
    };
  }
}
