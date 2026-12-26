package ru.aston.hometask.task2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentFileReaderTest {

    @TempDir
    Path tempDir;

    private Path writeJson(String json) throws IOException {
        Path file = tempDir.resolve("students.json");
        Files.writeString(file, json);
        return file;
    }

    @Test
    void when_testResourceRead_then_returnsStudentsWithAtLeastFiveBooks() {
        List<Student> students = StudentFileReader.readResource("task2/students-test.json");

        assertEquals(2, students.size());
        students.forEach(student ->
                assertTrue(student.books().size() >= Student.MIN_BOOKS));
    }

    @Test
    void when_studentHasLessThanFiveBooks_then_throwsIllegalArgumentException() throws IOException {
        Path file = writeJson("""
                [{"name":"Антон","books":[
                  {"title":"A","author":"X","pages":100,"year":2001},
                  {"title":"B","author":"X","pages":100,"year":2002},
                  {"title":"C","author":"X","pages":100,"year":2003},
                  {"title":"D","author":"X","pages":100,"year":2004}
                ]}]
                """);

        assertThrows(IllegalArgumentException.class, () -> StudentFileReader.read(file));
    }

    @Test
    void when_jsonIsInvalid_then_throwsStudentFileReadException() throws IOException {
        Path file = writeJson("not a json");

        StudentFileReadException exception = assertThrows(
                StudentFileReadException.class,
                () -> StudentFileReader.read(file));

        assertNotNull(exception.getCause());
    }

    @Test
    void when_fileDoesNotExist_then_throwsStudentFileReadException() {
        Path missing = tempDir.resolve("missing.json");

        StudentFileReadException exception = assertThrows(
                StudentFileReadException.class,
                () -> StudentFileReader.read(missing));

        assertInstanceOf(IOException.class, exception.getCause());
    }
}