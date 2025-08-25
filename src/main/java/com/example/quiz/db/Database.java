package com.example.quiz.db;

import java.sql.*;

public final class Database {
    private static final String URL = "jdbc:sqlite:quiz.db";

    static {
        try (Connection c = DriverManager.getConnection(URL);
             Statement s = c.createStatement()) {
            s.execute("PRAGMA foreign_keys = ON");
        } catch (SQLException e) {
            throw new RuntimeException("DB init failed", e);
        }
    }

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    private Database() {}
}
