package com.aurionpro.model;

import java.sql.Timestamp;

public class Transaction {
    private long txnId;
    private long fromAccount;
    private long toAccount;
    private double amount;
    private String type;
    private Timestamp txnDate;

    // Constructors
    public Transaction() {}

    public Transaction(long txnId, long fromAccount, long toAccount, double amount, String type, Timestamp txnDate) {
        this.txnId = txnId;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.type = type;
        this.txnDate = txnDate;
    }

    // Getters & Setters
    public long getTxnId() {
        return txnId;
    }

    public void setTxnId(long txnId) {
        this.txnId = txnId;
    }

    public long getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(long fromAccount) {
        this.fromAccount = fromAccount;
    }

    public long getToAccount() {
        return toAccount;
    }

    public void setToAccount(long toAccount) {
        this.toAccount = toAccount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Timestamp getTxnDate() {
        return txnDate;
    }

    public void setTxnDate(Timestamp txnDate) {
        this.txnDate = txnDate;
    }
}
