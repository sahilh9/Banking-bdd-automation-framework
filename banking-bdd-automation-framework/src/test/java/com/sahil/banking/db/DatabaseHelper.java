package com.sahil.banking.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class DatabaseHelper {

    private static final String JDBC_URL = "jdbc:h2:mem:banking;DB_CLOSE_DELAY=-1";

    private DatabaseHelper() {
    }

    public static void initSchema() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS fund_transfers (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        from_account VARCHAR(20) NOT NULL,
                        to_account VARCHAR(20) NOT NULL,
                        amount DECIMAL(12,2) NOT NULL,
                        status VARCHAR(20) NOT NULL
                    )
                    """);
            stmt.execute("DELETE FROM fund_transfers");
            stmt.execute("INSERT INTO fund_transfers (from_account, to_account, amount, status) VALUES ('ACC-1001', 'ACC-2002', 250.00, 'COMPLETED')");
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to initialize H2 schema", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, "sa", "");
    }

    public static int countTransfersForAccount(String account) throws SQLException {
        String sql = "SELECT COUNT(*) FROM fund_transfers WHERE from_account = ? OR to_account = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, account);
            ps.setString(2, account);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    public static double getLatestTransferAmount(String fromAccount) throws SQLException {
        String sql = "SELECT amount FROM fund_transfers WHERE from_account = ? ORDER BY id DESC LIMIT 1";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fromAccount);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getDouble(1);
            }
        }
    }
}
