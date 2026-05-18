package net.example.webservices;

import net.example.webservices.model.Student;
import net.example.webservices.transform.JaxbStudentTransformer;
import net.example.webservices.transform.XmlTransformer;
import net.example.webservices.util.SampleDataFactory;
import net.example.webservices.util.XmlDtdValidator;
import net.example.webservices.util.XmlSchemaValidator;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JaxbStudentTransformerTest {

    private final XmlTransformer transformer = new JaxbStudentTransformer();

    @Test
    void shouldTransformPojoToXml() {
        Student student = SampleDataFactory.createStudent();

        String xml = transformer.transformToXML(student);

        assertTrue(xml.contains("<student id=\"1001\">"));
        assertTrue(xml.contains("<subjects>"));
        assertTrue(xml.contains("<subject>"));
    }

    @Test
    void shouldTransformXmlToPojo() throws IOException {
        String xml = readResource("student.xml").replace("<!DOCTYPE student SYSTEM \"student.dtd\">", "");

        Student student = transformer.transformToPOJO(xml);

        assertEquals(1001, student.getId());
        assertEquals("John", student.getFirstName());
        assertEquals(10, student.getSubjects().size());
    }

    @Test
    void shouldValidateXmlAgainstXsd() throws IOException {
        String xml = readResource("student.xml").replace("<!DOCTYPE student SYSTEM \"student.dtd\">", "");

        XmlSchemaValidator validator = new XmlSchemaValidator("student.xsd");

        validator.validate(xml);
    }

    @Test
    void shouldValidateXmlAgainstDtd() throws IOException {
        String xml = readResource("student.xml");

        XmlDtdValidator validator = new XmlDtdValidator();

        validator.validate(xml);
    }

    @Test
    void shouldFailForInvalidXml() {
        String invalidXml = """
                <student id="1001">
                    <firstName>John</firstName>
                    <lastName>Miller</lastName>
                    <age>21</age>
                    <averageGrade>9.2</averageGrade>
                    <active>true</active>
                    <gender>M</gender>
                    <subjects>
                        <subject>
                            <code>SUB001</code>
                            <title>Math</title>
                            <credits>6</credits>
                            <grade>9.5</grade>
                            <mandatory>true</mandatory>
                        </subject>
                    </subjects>
                </student>
                """;

        assertThrows(IllegalArgumentException.class, () -> transformer.transformToPOJO(invalidXml));
    }

    private String readResource(String resourceName) throws IOException {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Resource not found: " + resourceName);
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
