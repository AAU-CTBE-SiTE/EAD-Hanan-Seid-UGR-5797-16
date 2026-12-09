package com.hanan.studentjdbc;

import java.math.BigDecimal;

public class Student {
    private final int id;
    private final String firstName;
    private final String lastName;
    private final BigDecimal grade;

    public Student(int id, String firstName, String lastName, BigDecimal grade) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;
    }

    public int id() {
        return id;
    }

    public String firstName() {
        return firstName;
    }

    public String lastName() {
        return lastName;
    }

    public BigDecimal grade() {
        return grade;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", firstName='" + firstName
                + "', lastName='" + lastName + "', grade=" + grade + "}";
    }
}
