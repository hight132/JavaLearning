package ru.aston.hometask.task2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class Task2Test {

    @TempDir
    Path tempDir;

    private static Path testResource(String name) throws URISyntaxException {
        URL url = Objects.requireNonNull(
                Task2Test.class.getClassLoader().getResource("task2/" + name),
                "Test resource not found: task2/" + name);
        return Path.of(url.toURI());
    }

    private Path writeJson(String json) throws IOException {
        Path file = tempDir.resolve("students.json");
        Files.writeString(file, json);
        return file;
    }

    @Test
    void when_testResourceRead_then_returnsTwoStudentsWithFiveBooksEach() throws Exception {
        List<Student> students = Task2.read(testResource("students-test.json"));

        assertEquals(2, students.size());
        assertEquals("Антон", students.get(0).name());
        assertEquals(5, students.get(0).books().size());
        assertEquals("Петя", students.get(1).name());
        assertEquals(5, students.get(1).books().size());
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

        assertThrows(IllegalArgumentException.class, () -> Task2.read(file));
    }

    @Test
    void when_streamOnTestResource_then_returnsYearOfMinPagedBookAfter2000() throws Exception {
        Optional<Integer> year = Task2.findFirstBookYearAfter2000(
                Task2.read(testResource("students-test.json")));

        assertEquals(Optional.of(2020), year);
    }

    @Test
    void when_noBooksAfter2000_then_returnsEmptyOptional() throws IOException {
        Path file = writeJson("""
                [{"name":"Антон","books":[
                  {"title":"A","author":"X","pages":100,"year":1991},
                  {"title":"B","author":"X","pages":200,"year":1992},
                  {"title":"C","author":"X","pages":300,"year":1993},
                  {"title":"D","author":"X","pages":400,"year":1994},
                  {"title":"E","author":"X","pages":500,"year":1995}
                ]}]
                """);

        assertTrue(Task2.findFirstBookYearAfter2000(Task2.read(file)).isEmpty());
    }

    @Test
    void when_booksHaveSamePages_then_tieBreakerByTitleDecidesOrder() throws IOException {
        Path file = writeJson("""
                [{"name":"Антон","books":[
                  {"title":"B","author":"X","pages":100,"year":2010},
                  {"title":"A","author":"X","pages":100,"year":2020},
                  {"title":"C","author":"X","pages":200,"year":2005},
                  {"title":"D","author":"X","pages":300,"year":2006},
                  {"title":"E","author":"X","pages":400,"year":2007}
                ]}]
                """);

        assertEquals(Optional.of(2020),
                Task2.findFirstBookYearAfter2000(Task2.read(file)));
    }
}