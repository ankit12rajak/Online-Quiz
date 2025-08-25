package com.example.quiz.dao;

import com.example.quiz.db.Database;
import com.example.quiz.model.User;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;
import java.util.Optional;

public class UserDao {
    public Optional<User> findByUsername(String username) throws SQLException {
        String sql = "SELECT id, username, password_hash FROM users WHERE username = ?";
        try (Connection c = Database.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.id = rs.getLong("id");
                    u.username = rs.getString("username");
                    u.passwordHash = rs.getString("password_hash");
                    return Optional.of(u);
                }
                return Optional.empty();
            }
        }
    }

    public long create(String username, String rawPassword) throws SQLException {
        String hash = BCrypt.hashpw(rawPassword, BCrypt.gensalt(12));
        String sql = "INSERT INTO users(username, password_hash) VALUES(?, ?)";
        try (Connection c = Database.get();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, username);
            ps.setString(2, hash);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getLong(1) : -1;
            }
        }
    }

    public boolean verify(String username, String rawPassword) throws SQLException {
        Optional<User> u = findByUsername(username);
        return u.isPresent() && BCrypt.checkpw(rawPassword, u.get().passwordHash);
    }
}
