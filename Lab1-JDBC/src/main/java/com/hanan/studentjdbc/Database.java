
package com.hanan.studentjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    private static final String HOST = setting("DB_HOST", "localhost");
    private static final String PORT = setting("DB_PORT", "3306");
    private static final String NAME = setting("DB_NAME", "hanan_students_db");
    private static final String USER = setting("DB_USER", "root");
    private static final String PASSWORD = setting("DB_PASSWORD", "");

    private static final String SERVER_URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/?serverTimezone=UTC";
    private static final String DATABASE_URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + NAME + "?serverTimezone=UTC";

    private Database() {
    }

    private static String setting(String key, String fallback) {
        String value = System.getenv(key);
        return value == null || value.trim().isEmpty() ? fallback : value;
    }

    public static void initialize() throws SQLException {
        if (PASSWORD.trim().isEmpty()) {
            throw new IllegalStateException(
                    "DB_PASSWORD is missing. Set your local MySQL password as an environment variable."
            );
        }

        try (Connection connection = DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
             Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + NAME + "`");
        }

        String createTableSql =
                "CREATE TABLE IF NOT EXISTS students (" +
                        "student_id INT PRIMARY KEY, " +
                        "first_name VARCHAR(60) NOT NULL, " +
                        "last_name VARCHAR(60) NOT NULL, " +
                        "grade DECIMAL(5,2) NOT NULL" +
                        ")";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(createTableSql);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL, USER, PASSWORD);
    }
}
