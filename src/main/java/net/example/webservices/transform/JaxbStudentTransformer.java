package net.example.webservices.transform;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import net.example.webservices.model.Student;
import net.example.webservices.util.XmlSchemaValidator;

import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;

/**
 * JAXB-based implementation that encapsulates all XML transformation logic.
 */
public class JaxbStudentTransformer implements XmlTransformer {

    private final JAXBContext jaxbContext;
    private final XmlSchemaValidator validator;

    /**
     * Creates a transformer using the default student JAXB context.
     */
    public JaxbStudentTransformer() {
        this(new XmlSchemaValidator("student.xsd"));
    }

    /**
     * Creates a transformer with a specific validator.
     *
     * @param validator schema validator
     */
    public JaxbStudentTransformer(XmlSchemaValidator validator) {
        try {
            this.jaxbContext = JAXBContext.newInstance(Student.class);
            this.validator = validator;
        } catch (JAXBException exception) {
            throw new IllegalStateException("Failed to create JAXB context.", exception);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String transformToXML(Student student) {
        try {
            Marshaller marshaller = jaxbContext.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            StringWriter writer = new StringWriter();
            marshaller.marshal(student, writer);
            return writer.toString();
        } catch (JAXBException exception) {
            throw new IllegalArgumentException("Failed to transform POJO to XML.", exception);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Student transformToPOJO(String xml) {
        validator.validate(xml);

        try (Reader reader = new StringReader(xml)) {
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            return (Student) unmarshaller.unmarshal(reader);
        } catch (Exception exception) {
            throw new IllegalArgumentException("Failed to transform XML to POJO.", exception);
        }
    }
}
