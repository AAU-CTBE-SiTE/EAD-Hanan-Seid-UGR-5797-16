package com.hanan.studentjdbc;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentRepository {

    public void insert(Student student) throws SQLException {
        String sql = "INSERT INTO students (student_id, first_name, last_name, grade) VALUES (?, ?, ?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, student.id());
            statement.setString(2, student.firstName());
            statement.setString(3, student.lastName());
            statement.setBigDecimal(4, student.grade());
            statement.executeUpdate();
        }
    }

    public List<Student> findAll() throws SQLException {
        List<Student> result = new ArrayList<>();
        String sql = "SELECT student_id, first_name, last_name, grade FROM students ORDER BY student_id";
        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery(sql)) {
            while (rows.next()) result.add(map(rows));
        }
        return result;
    }

    public Optional<Student> findById(int id) throws SQLException {
        String sql = "SELECT student_id, first_name, last_name, grade FROM students WHERE student_id = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet rows = statement.executeQuery()) {
                if (rows.next()) return Optional.of(map(rows));
            }
        }
        return Optional.empty();
    }

    public boolean updateFirstName(int id, String firstName) throws SQLException {
        String sql = "UPDATE students SET first_name = ? WHERE student_id = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, firstName);
            statement.setInt(2, id);
            return statement.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    public Optional<BigDecimal> averageGrade() throws SQLException {
        String sql = "SELECT AVG(grade) AS average_grade FROM students";
        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery(sql)) {
            if (rows.next()) return Optional.ofNullable(rows.getBigDecimal("average_grade"));
        }
        return Optional.empty();
    }

    private Student map(ResultSet row) throws SQLException {
        return new Student(
                row.getInt("student_id"),
                row.getString("first_name"),
                row.getString("last_name"),
                row.getBigDecimal("grade")
        );
    }
}
