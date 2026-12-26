package ru.aston.hometask.task3.builder;

import java.time.LocalDate;

public class Student {
    private String name;
    private LocalDate birthDay;

    public Student() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDay() {
        return birthDay;
    }

    public void setBirthDay(LocalDate birthDay) {
        this.birthDay = birthDay;
    }

    public static StudentBuilder builder() {
        return new StudentBuilder();
    }

    public static class StudentBuilder {
        private String name;
        private LocalDate birthDay;

        public StudentBuilder name(String name) {
            this.name = name;
            return this;
        }

        public StudentBuilder birthDay(LocalDate birthDay) {
            this.birthDay = birthDay;
            return this;
        }

        public Student build() {
            Student student = new Student();
            student.setName(name);
            student.setBirthDay(birthDay);
            return student;
        }
    }
}