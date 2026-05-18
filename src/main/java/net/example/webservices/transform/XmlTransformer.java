package net.example.webservices.transform;

import net.example.webservices.model.Student;

/**
 * Defines transformation operations between POJO and XML.
 */
public interface XmlTransformer {

    /**
     * Transforms a POJO into XML.
     *
     * @param student source POJO
     * @return XML text
     */
    String transformToXML(Student student);

    /**
     * Transforms XML into a POJO.
     *
     * @param xml XML text
     * @return resulting POJO
     */
    Student transformToPOJO(String xml);
}
