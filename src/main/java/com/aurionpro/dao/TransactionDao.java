package com.aurionpro.dao;

import com.aurionpro.model.Transaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDao {

    // Record a transaction
    public boolean addTransaction(Transaction txn) {
        String sql = "INSERT INTO transactions (from_account, to_account, amount, type, txn_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, txn.getFromAccount());
            ps.setLong(2, txn.getToAccount());
            ps.setDouble(3, txn.getAmount());
            ps.setString(4, txn.getType());
            ps.setTimestamp(5, txn.getTxnDate());

            int rows = ps.executeUpdate();
            return rows > 0;   
        } catch (SQLException e) {
            e.printStackTrace();
            return false;       
        }
    }

    //  Get all transactions for an account
    public List<Transaction> getTransactionsByAccount(long accountNo) {
        List<Transaction> txns = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE from_account=? OR to_account=? ORDER BY txn_date DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, accountNo);
            ps.setLong(2, accountNo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                txns.add(extractTransaction(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return txns;
    }

    // Get transactions date range
    public List<Transaction> getTransactionsByDateRange(long accountNo, Timestamp start, Timestamp end) {
        List<Transaction> txns = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE (from_account=? OR to_account=?) AND txn_date BETWEEN ? AND ? ORDER BY txn_date DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, accountNo);
            ps.setLong(2, accountNo);
            ps.setTimestamp(3, start);
            ps.setTimestamp(4, end);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                txns.add(extractTransaction(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return txns;
    }

    //  Get all transactions  admin
    public List<Transaction> getAllTransactions() {
        List<Transaction> txns = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY txn_date DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                txns.add(extractTransaction(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return txns;
    }

    //  Helper to map ResultSet Transaction
    private Transaction extractTransaction(ResultSet rs) throws SQLException {
        Transaction t = new Transaction();
        t.setTxnId(rs.getLong("txn_id"));
        t.setFromAccount(rs.getLong("from_account"));
        t.setToAccount(rs.getLong("to_account"));
        t.setAmount(rs.getDouble("amount"));
        t.setType(rs.getString("type"));
        t.setTxnDate(rs.getTimestamp("txn_date"));
        return t;
    }
}
