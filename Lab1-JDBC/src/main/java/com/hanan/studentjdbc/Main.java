package com.hanan.studentjdbc;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        try {
            Database.initialize();
            StudentRepository repository = new StudentRepository();
            insertSampleStudents(repository);

            System.out.println("\nStudent list:");
            repository.findAll().forEach(System.out::println);

            System.out.println("\nStudent with ID 1001:");
            System.out.println(repository.findById(1001).orElse(null));

            System.out.println("\nUpdating first name for student 1001:");
            System.out.println("Updated: " + repository.updateFirstName(1001, "Abel"));

            System.out.println("\nAverage grade:");
            System.out.println(repository.averageGrade().orElse(BigDecimal.ZERO));

            System.out.println("\nDelete operation is available with repository.delete(studentId).");
        } catch (Exception error) {
            System.err.println("Database operation failed: " + error.getMessage());
            error.printStackTrace();
        }
    }

    private static void insertSampleStudents(StudentRepository repository) throws Exception {
        Student[] samples = {
                new Student(1001, "Abel", "Tesfaye", new BigDecimal("87.50")),
                new Student(1002, "Mimi", "Kebede", new BigDecimal("91.00")),
                new Student(1003, "Dawit", "Bekele", new BigDecimal("78.25")),
                new Student(1004, "Sara", "Hailu", new BigDecimal("94.00")),
                new Student(1005, "Nahom", "Tadesse", new BigDecimal("82.75")),
                new Student(1006, "Liya", "Mekonnen", new BigDecimal("89.50")),
                new Student(1007, "Samuel", "Alemu", new BigDecimal("76.00")),
                new Student(1008, "Hana", "Getachew", new BigDecimal("93.25")),
                new Student(1009, "Yonas", "Worku", new BigDecimal("85.00")),
                new Student(1010, "Ruth", "Girma", new BigDecimal("90.50")),
                new Student(1011, "Meron", "Assefa", new BigDecimal("88.00"))
        };

        for (Student student : samples) {
            if (!repository.findById(student.id()).isPresent()) {
                repository.insert(student);
            }
        }
    }
}
