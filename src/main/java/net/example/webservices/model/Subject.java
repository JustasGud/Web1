package net.example.webservices.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

/**
 * Represents a dependent object assigned to a student.
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"code", "title", "credits", "grade", "mandatory"})
public class Subject {

    @XmlElement(required = true)
    private String code;

    @XmlElement(required = true)
    private String title;

    private int credits;

    private float grade;

    private boolean mandatory;

    /**
     * Required by JAXB.
     */
    public Subject() {
    }

    /**
     * Creates a subject.
     *
     * @param code      subject code
     * @param title     subject title
     * @param credits   number of credits
     * @param grade     final grade
     * @param mandatory whether the subject is mandatory
     */
    public Subject(String code, String title, int credits, float grade, boolean mandatory) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.grade = grade;
        this.mandatory = mandatory;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public float getGrade() {
        return grade;
    }

    public void setGrade(float grade) {
        this.grade = grade;
    }

    public boolean isMandatory() {
        return mandatory;
    }

    public void setMandatory(boolean mandatory) {
        this.mandatory = mandatory;
    }

    @Override
    public String toString() {
        return "Subject{" +
                "code='" + code + '\'' +
                ", title='" + title + '\'' +
                ", credits=" + credits +
                ", grade=" + grade +
                ", mandatory=" + mandatory +
                '}';
    }
}
