package net.example.webservices.util;

import net.example.webservices.model.Student;
import net.example.webservices.model.Subject;

import java.util.List;

/**
 * Builds sample POJO data used by the application.
 */
public final class SampleDataFactory {

    private SampleDataFactory() {
    }

    /**
     * Creates a student with at least 10 dependent subject objects.
     *
     * @return populated student instance
     */
    public static Student createStudent() {
        List<Subject> subjects = List.of(
                new Subject("SUB001", "Mathematics", 6, 9.5f, true),
                new Subject("SUB002", "Physics", 5, 8.7f, true),
                new Subject("SUB003", "Chemistry", 5, 8.9f, true),
                new Subject("SUB004", "Biology", 4, 9.1f, false),
                new Subject("SUB005", "History", 3, 8.4f, false),
                new Subject("SUB006", "Programming", 7, 10.0f, true),
                new Subject("SUB007", "Databases", 6, 9.8f, true),
                new Subject("SUB008", "Web Services", 5, 9.6f, true),
                new Subject("SUB009", "English", 3, 8.8f, false),
                new Subject("SUB010", "Software Testing", 4, 9.2f, true)
        );

        return new Student(1001, "John", "Miller", 21, 9.2f, true, "M", subjects);
    }
}
