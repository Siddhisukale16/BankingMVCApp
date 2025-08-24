package com.aurionpro.model;

public class User {
    private long accountNo;
    private String username;
    private String password;
    private String role;
    private double balance;
    private boolean mustChangePassword;

    // Constructors
    public User() {}

    public User(long accountNo, String username, String password, String role, double balance, boolean mustChangePassword) {
        this.accountNo = accountNo;
        this.username = username;
        this.password = password;
        this.role = role;
        this.balance = balance;
        this.mustChangePassword = mustChangePassword;
    }

    // Getters & Setters
    public long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(long accountNo) {
        this.accountNo = accountNo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isMustChangePassword() {
        return mustChangePassword;
    }

    public void setMustChangePassword(boolean mustChangePassword) {
        this.mustChangePassword = mustChangePassword;
    }

}
