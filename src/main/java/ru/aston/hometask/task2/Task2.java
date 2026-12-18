package ru.aston.hometask.task2;

import com.google.gson.Gson;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Task2 {
    private static final Gson GSON = new Gson();

    public static void main(String[] args) throws IOException {
        findFirstBookYearAfter2000(read(Path.of("src/main/resources/task2/students.json")))
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска: " + year),
                        () -> System.out.println("Книга после 2000 года отсутствует")
                );
    }

    public static List<Student> read(Path path) throws IOException {
        try (Reader reader = Files.newBufferedReader(path)) {
            Student[] array = GSON.fromJson(reader, Student[].class);
            return array == null ? List.of() : List.of(array);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IllegalArgumentException cause) {
                throw cause;
            }
            throw e;
        }
    }

    public static Optional<Integer> findFirstBookYearAfter2000(List<Student> students) {
        return students.stream()
                .peek(System.out::println)
                .map(Student::books)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::pages)
                        .thenComparing(Book::title)
                        .thenComparing(Book::author)
                        .thenComparingInt(Book::year))
                .distinct()
                .filter(book -> book.year() > 2000)
                .limit(3)
                .map(Book::year)
                .findFirst();
    }
}