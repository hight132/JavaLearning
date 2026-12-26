package ru.aston.hometask.task2;

import java.util.List;
import java.util.Objects;

public record Student(String name, List<Book> books) {
    public static final int MIN_BOOKS = 5;

    public Student {
        Objects.requireNonNull(name, "name");
        if (books == null || books.size() < MIN_BOOKS) {
            throw new IllegalArgumentException(
                    "Student must have at least " + MIN_BOOKS + " books");
        }
        books = List.copyOf(books);
    }

    @Override
    public String toString() {
        return name + " [" + books.size() + " books]";
    }
}