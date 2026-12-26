package ru.aston.hometask.task2;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class StudentStreamProcessor {
    public static final int MIN_YEAR_EXCLUSIVE = 2000;
    public static final int LIMIT = 3;

    private StudentStreamProcessor() {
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
                .filter(book -> book.year() > MIN_YEAR_EXCLUSIVE)
                .limit(LIMIT)
                .map(Book::year)
                .findFirst();
    }
}