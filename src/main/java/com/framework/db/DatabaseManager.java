package com.framework.db;

import com.framework.utils.ConfigReader;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Database Manager for executing queries and managing connections
 * Uses JDBC for database operations
 */
public class DatabaseManager {
    private Connection connection;
    private final ConfigReader config;

    public DatabaseManager() {
        this.config = ConfigReader.getInstance();
    }

    public void connect() throws SQLException {
        String url = config.getProperty("db.url");
        String username = config.getProperty("db.username", "");
        String password = config.getProperty("db.password", "");

        if (username.isEmpty()) {
            connection = DriverManager.getConnection(url);
        } else {
            connection = DriverManager.getConnection(url, username, password);
        }
    }

    public void disconnect() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    public void executeUpdate(String sql) throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    public List<Map<String, Object>> executeQuery(String sql) throws SQLException {
        List<Map<String, Object>> results = new ArrayList<>();

        try (Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.put(metaData.getColumnName(i), rs.getObject(i));
                }
                results.add(row);
            }
        }

        return results;
    }

    public int getRowCount(String tableName) throws SQLException {
        String sql = "SELECT COUNT(*) as count FROM " + tableName;
        List<Map<String, Object>> results = executeQuery(sql);
        return results.isEmpty() ? 0 : ((Number) results.get(0).get("count")).intValue();
    }

    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
