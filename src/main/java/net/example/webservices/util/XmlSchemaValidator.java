package net.example.webservices.util;

import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.IOException;
import java.io.StringReader;
import java.net.URL;

/**
 * Validates XML text against the XSD schema.
 */
public class XmlSchemaValidator {

    private final Schema schema;

    /**
     * Creates a validator using an XSD file from resources.
     *
     * @param resourceName XSD file name
     */
    public XmlSchemaValidator(String resourceName) {
        try {
            URL resource = Thread.currentThread().getContextClassLoader().getResource(resourceName);
            if (resource == null) {
                throw new IllegalArgumentException("Schema resource not found: " + resourceName);
            }
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            this.schema = factory.newSchema(resource);
        } catch (SAXException exception) {
            throw new IllegalArgumentException("Failed to load XSD schema.", exception);
        }
    }

    /**
     * Validates XML content.
     *
     * @param xml XML text
     */
    public void validate(String xml) {
        try {
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new StringReader(xml)));
        } catch (SAXException | IOException exception) {
            throw new IllegalArgumentException("XML validation against XSD failed.", exception);
        }
    }
}
