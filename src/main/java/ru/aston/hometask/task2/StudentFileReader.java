package ru.aston.hometask.task2;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public final class StudentFileReader {
    private static final Gson GSON = new Gson();

    private StudentFileReader() {
    }

    public static List<Student> read(Path path) {
        Objects.requireNonNull(path, "path");
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            return parse(reader);
        } catch (IOException e) {
            throw new StudentFileReadException("Failed to read file: " + path, e);
        }
    }

    public static List<Student> readResource(String resourcePath) {
        Objects.requireNonNull(resourcePath, "resourcePath");
        ClassLoader classLoader = StudentFileReader.class.getClassLoader();
        InputStream inputStream = classLoader.getResourceAsStream(resourcePath);
        if (inputStream == null) {
            throw new StudentFileReadException("Resource not found: " + resourcePath, null);
        }
        try (Reader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
            return parse(reader);
        } catch (IOException e) {
            throw new StudentFileReadException("Failed to read resource: " + resourcePath, e);
        }
    }

    private static List<Student> parse(Reader reader) {
        StudentDto[] dtos;
        try {
            dtos = GSON.fromJson(reader, StudentDto[].class);
        } catch (JsonParseException e) {
            throw new StudentFileReadException("Invalid JSON", e);
        }
        if (dtos == null) {
            return List.of();
        }
        return Arrays.stream(dtos)
                .map(StudentFileReader::toStudent)
                .toList();
    }

    private static Student toStudent(StudentDto dto) {
        if (dto == null) {
            throw new StudentFileReadException("Student entry is null", null);
        }
        List<Book> books = dto.books == null
                ? List.of()
                : dto.books.stream()
                .map(StudentFileReader::toBook)
                .toList();
        return new Student(dto.name, books);
    }

    private static Book toBook(BookDto dto) {
        if (dto == null) {
            throw new StudentFileReadException("Book entry is null", null);
        }
        return new Book(dto.title, dto.author, dto.pages, dto.year);
    }

    private static class StudentDto {
        String name;
        List<BookDto> books;
    }

    private static class BookDto {
        String title;
        String author;
        int pages;
        int year;
    }
}