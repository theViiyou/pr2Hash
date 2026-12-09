package de.bht.pr2.lab02.part1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class StudentTest {

    @Test
    void testNewStudent() throws Exception {
        Student s = new Student("Anna Alt,70001,Medieninformatik,312");
        assertEquals("Anna Alt", s.getName());
        assertEquals(70001, s.getRegistrationNumber());
        assertEquals("Medieninformatik", s.getCourseOfStudies());
    }

    @Test
    void testStudentParseException() {
        assertThrows(StudentParseException.class, () -> new Student("Anna Alt,70001,Medieninformatik"));

    }

    @Test
    void testRegistrationNumberException() {
        assertThrows(RegistrationNumberException.class, () -> new Student("Anna Alt,NUMMER,Medieninformatik,312"));

    }

    @Test
    void testRegistrationNumberLength() {
        assertThrows(RegistrationNumberException.class, () -> new Student("Anna Alt,72,Medieninformatik,312"));

    }

    @Test
    void testWrongCourseOfStudiesException() {
        assertThrows(WrongCourseOfStudiesException.class, () -> new Student("Anna Alt,70001,Medien,312"));

    }

    @Test
    void testNotPaidTuitionFeeException() {
        assertThrows(NotPaidTuitionFeeException.class, () -> new Student("Anna Alt,70002,Medieninformatik,200"));

    }

}
