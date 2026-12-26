package ru.aston.hometask.task2;

public class Task2 {
    private static final String DEFAULT_RESOURCE = "task2/students.json";

    public static void main(String[] args) {
        StudentStreamProcessor.findFirstBookYearAfter2000(
                        StudentFileReader.readResource(DEFAULT_RESOURCE))
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска: " + year),
                        () -> System.out.println("Книга после 2000 года отсутствует")
                );
    }
}