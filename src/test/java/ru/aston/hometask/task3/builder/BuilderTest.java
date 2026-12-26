package ru.aston.hometask.task3.builder;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BuilderTest {

    @Test
    void when_builderBuildsWithName_then_studentHasName() {
        Student student = Student.builder().name("Leonid").build();

        assertEquals("Leonid", student.getName());
        assertNull(student.getBirthDay());
    }

    @Test
    void when_builderBuildsWithNameAndBirthDay_then_studentHasBoth() {
        LocalDate date = LocalDate.of(1990, 1, 1);

        Student student = Student.builder()
                .name("Leonid")
                .birthDay(date)
                .build();

        assertEquals("Leonid", student.getName());
        assertEquals(date, student.getBirthDay());
    }
}