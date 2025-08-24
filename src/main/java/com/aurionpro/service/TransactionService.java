package com.aurionpro.service;

import com.aurionpro.dao.TransactionDao;
import com.aurionpro.dao.UserDao;
import com.aurionpro.model.Transaction;
import com.aurionpro.model.User;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

public class TransactionService {

    private TransactionDao transactionDao;
    private UserDao userDao;

    public TransactionService() throws SQLException {
        this.transactionDao = new TransactionDao();
        this.userDao = new UserDao();
    }

    // Deposit money
    public boolean deposit(long accountNo, double amount) throws SQLException {
        if (amount <= 0) return false;

        // update balance
        boolean balanceUpdated = userDao.updateBalance(accountNo, amount, true);
        if (!balanceUpdated) return false;

        // record transaction
        Transaction txn = new Transaction();
        txn.setFromAccount(accountNo); 
        txn.setToAccount(accountNo);
        txn.setAmount(amount);
        txn.setType("CREDIT"); 
        txn.setTxnDate(new Timestamp(System.currentTimeMillis()));

        return transactionDao.addTransaction(txn);
    }

    //  Withdraw money 
    public boolean withdraw(long accountNo, double amount) throws SQLException {
        if (amount <= 0) return false;

        // check balance 
        User user = userDao.getUserByAccountNo(accountNo);
        if (user == null || user.getBalance() < amount) {
            return false; // insufficient bal
        }

        // update balance
        boolean balanceUpdated = userDao.updateBalance(accountNo, amount, false);
        if (!balanceUpdated) return false;

        // record transaction
        Transaction txn = new Transaction();
        txn.setFromAccount(accountNo);
        txn.setToAccount(accountNo); 
        txn.setAmount(amount);
        txn.setType("DEBIT"); 
        txn.setTxnDate(new Timestamp(System.currentTimeMillis()));

        return transactionDao.addTransaction(txn);
    }

    public boolean transfer(long fromAccount, long toAccount, double amount) throws SQLException {
        if (amount <= 0) return false;

        User sender = userDao.getUserByAccountNo(fromAccount);
        User receiver = userDao.getUserByAccountNo(toAccount);

        if (sender == null || receiver == null) {
            return false; // invalid accounts
        }

        if (sender.getBalance() < amount) {
            return false; // insufficient funds
        }

        // deduct sender
        boolean senderUpdated = userDao.updateBalance(fromAccount, amount, false);
        if (!senderUpdated) return false;

        // credit receiver
        boolean receiverUpdated = userDao.updateBalance(toAccount, amount, true);
        if (!receiverUpdated) {
            // rollback
            userDao.updateBalance(fromAccount, amount, true);
            return false;
        }

        // insert DEBIT txn for sender
        Transaction debitTxn = new Transaction();
        debitTxn.setFromAccount(fromAccount);
        debitTxn.setToAccount(toAccount);
        debitTxn.setAmount(amount);
        debitTxn.setType("DEBIT");
        debitTxn.setTxnDate(new Timestamp(System.currentTimeMillis()));
        boolean debitSaved = transactionDao.addTransaction(debitTxn);

        if (!debitSaved) {
            userDao.updateBalance(fromAccount, amount, true);
            userDao.updateBalance(toAccount, amount, false);
            return false;
        }

        // insert CREDIT txn for receiver
        Transaction creditTxn = new Transaction();
        creditTxn.setFromAccount(toAccount);   // <- notice direction
        creditTxn.setToAccount(fromAccount);
        creditTxn.setAmount(amount);
        creditTxn.setType("CREDIT");
        creditTxn.setTxnDate(new Timestamp(System.currentTimeMillis()));
        boolean creditSaved = transactionDao.addTransaction(creditTxn);

        if (!creditSaved) {
            userDao.updateBalance(fromAccount, amount, true);
            userDao.updateBalance(toAccount, amount, false);
            return false;
        }

        return true;
    }



    // Get transactions for customer
    public List<Transaction> getTransactionsByAccount(long accountNo) {
        return transactionDao.getTransactionsByAccount(accountNo);
    }

    // Get transactions within a date range
    public List<Transaction> getTransactionsByDateRange(long accountNo, Timestamp start, Timestamp end) {
        return transactionDao.getTransactionsByDateRange(accountNo, start, end);
    }

    //  Get all transactions 
    public List<Transaction> getAllTransactions() {
        return transactionDao.getAllTransactions();
    }
}

