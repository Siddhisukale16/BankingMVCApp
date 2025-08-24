package com.aurionpro.service;

import java.sql.SQLException;

import com.aurionpro.dao.UserDao;
import com.aurionpro.model.User;

public class AuthService {
    private UserDao userDao;

    public AuthService() throws SQLException {
        userDao = new UserDao();
    }

    public User authenticate(String username, String password) {
        User user = userDao.getUserByUsername(username);
        if (user == null) {
            return null;
        }
        
        String hashedPassword = PasswordUtil.hashPassword(password);
        if (hashedPassword.equals(user.getPassword())) {
            return user;
        }
        return null;
    }

    public boolean mustChangePassword(User user) {
        return user.isMustChangePassword();
    }

    public void updatePassword(User user, String newPassword) {
        String hashedPassword = PasswordUtil.hashPassword(newPassword);
        userDao.updatePassword(user.getAccountNo(), hashedPassword, false);
    }
}
