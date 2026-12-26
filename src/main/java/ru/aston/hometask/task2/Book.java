package ru.aston.hometask.task2;

import java.util.Objects;

public record Book(String title, String author, int pages, int year) {
    public Book {
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(author, "author");
        if (pages <= 0) {
            throw new IllegalArgumentException("pages must be positive");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("year must be positive");
        }
    }
}