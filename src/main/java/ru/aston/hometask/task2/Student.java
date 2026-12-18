package ru.aston.hometask.task2;

import java.util.List;
import java.util.Objects;

public record Student(String name, List<Book> books) {
    public Student {
        Objects.requireNonNull(name, "name");
        if (books == null || books.size() < 5) {
            throw new IllegalArgumentException("Student must have at least 5 books");
        }
        books = List.copyOf(books);
    }

    @Override
    public String toString() {
        return name + " [" + books.size() + " books]";
    }
}