package com.aurionpro.service;

import com.aurionpro.dao.UserDao;
import com.aurionpro.model.User;

import java.sql.SQLException;
import java.util.List;

public class UserService {
    private UserDao userDao;

    public UserService() throws SQLException {
        userDao = new UserDao();
    }


    // Reset / update password (for Admin reset)
    public boolean resetPassword(long accountNo, String newPassword) {
        String hashedPassword = PasswordUtil.hashPassword(newPassword);
        return userDao.updatePassword(accountNo, hashedPassword, false);
    }

    // CRUD operations for Admin
    public boolean addUser(User user) throws SQLException {
        return userDao.addUser(user);
    }

    public boolean updateUser(User user) throws SQLException{
        return userDao.updateUser(user);
    }

    public boolean deleteUser(long accountNo) throws SQLException {
        return userDao.deleteUser(accountNo);
    }

    public User getUserByAccountNo(long accountNo)throws SQLException {
        return userDao.getUserByAccountNo(accountNo);
    }

    public List<User> getAllUsers()throws SQLException {
        return userDao.getAllUsers();
    }

    //  Balance management
    public double getBalance(long accountNo) throws SQLException{
        User user = userDao.getUserByAccountNo(accountNo);
        return (user != null) ? user.getBalance() : 0.0;
    }

    public boolean updateBalance(long accountNo, double newBalance)throws SQLException {
        return userDao.updateBalance(accountNo, newBalance, false);
    }
}
