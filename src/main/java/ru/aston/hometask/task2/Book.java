package ru.aston.hometask.task2;

public record Book(String title, String author, int pages, int year) {
    public Book {
        if (title == null || author == null) {
            throw new NullPointerException("title and author must not be null");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("pages must be positive");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("year must be positive");
        }
    }
}