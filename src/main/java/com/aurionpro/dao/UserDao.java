package com.aurionpro.dao;

import com.aurionpro.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    private Connection conn;

    public UserDao() throws SQLException {
        conn = DBConnection.getConnection();
    }

    // Add new user
    public boolean addUser(User user) throws SQLException {
        String sql = "INSERT INTO users (username, password, role, balance, must_change_password) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());  
            ps.setString(3, user.getRole());
            ps.setDouble(4, user.getBalance());
            ps.setBoolean(5, true);  
            return ps.executeUpdate() > 0;
        }
    }

    //  Update existing user
    public boolean updateUser(User user) {
        String sql = "UPDATE users SET username=?, password=?, role=?, balance=?, must_change_password=? WHERE account_no=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getRole());
            stmt.setDouble(4, user.getBalance());
            stmt.setBoolean(5, user.isMustChangePassword());
            stmt.setLong(6, user.getAccountNo());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Specific password update
    public boolean updatePassword(long accountNo, String password, boolean mustChangePassword) {
        String sql = "UPDATE users SET password=?, must_change_password=? WHERE account_no=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, password);
            stmt.setBoolean(2, mustChangePassword);
            stmt.setLong(3, accountNo);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    //  Delete user
    public boolean deleteUser(long accountNo) {
        String sql = "DELETE FROM users WHERE account_no=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, accountNo);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Fetch user by account number
    public User getUserByAccountNo(long accountNo) {
        String sql = "SELECT * FROM users WHERE account_no=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, accountNo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return extractUser(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Fetch user by username
    public User getUserByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return extractUser(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    //  Get all users
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                users.add(extractUser(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
  //  Update only balance (for transactions)
    public boolean updateBalance(long accountNo, double amount, boolean isCredit) {
        String sql;
        if (isCredit) {
            // deposit or receiving transfer
            sql = "UPDATE users SET balance = balance + ? WHERE account_no = ?";
        } else {
            // withdrawal or sending transfer
            sql = "UPDATE users SET balance = balance - ? WHERE account_no = ?";
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, amount);
            stmt.setLong(2, accountNo);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    //  Helper method
    private User extractUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setAccountNo(rs.getLong("account_no"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setRole(rs.getString("role"));
        user.setBalance(rs.getDouble("balance"));
        user.setMustChangePassword(rs.getBoolean("must_change_password"));
        return user;
    }
}
