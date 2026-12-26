package ru.aston.hometask.task2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class StudentStreamProcessorTest {

    @TempDir
    Path tempDir;

    private Path writeJson(String json) throws IOException {
        Path file = tempDir.resolve("students.json");
        Files.writeString(file, json);
        return file;
    }

    @Test
    void when_streamOnTestResource_then_returnsYearOfMinPagedBookAfter2000() {
        Optional<Integer> year = StudentStreamProcessor.findFirstBookYearAfter2000(
                StudentFileReader.readResource("task2/students-test.json"));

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

        assertTrue(StudentStreamProcessor
                .findFirstBookYearAfter2000(StudentFileReader.read(file))
                .isEmpty());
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
                StudentStreamProcessor.findFirstBookYearAfter2000(StudentFileReader.read(file)));
    }
}