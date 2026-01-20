package com.tests.db;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.framework.db.DatabaseManager;
import com.framework.reporting.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * Database Test Suite demonstrating JDBC operations
 */
public class DatabaseTest {
    private DatabaseManager dbManager;
    private ExtentTest extentTest;

    @BeforeClass
    public void setUp() throws SQLException {
        dbManager = new DatabaseManager();
        dbManager.connect();

        // Create test table
        dbManager.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "email TEXT NOT NULL, " +
                "role TEXT NOT NULL)");

        // Insert test data
        dbManager.executeUpdate("INSERT INTO users (name, email, role) VALUES " +
                "('John Doe', 'john@example.com', 'Admin'), " +
                "('Jane Smith', 'jane@example.com', 'User'), " +
                "('Bob Johnson', 'bob@example.com', 'User')");
    }

    @Test(description = "Verify database connection is established")
    public void testDatabaseConnection() {
        extentTest = ExtentReportManager.createTest("Database Connection",
                "Verify successful database connection");
        extentTest.log(Status.INFO, "Checking database connection status");

        Assert.assertTrue(dbManager.isConnected(), "Database should be connected");
        extentTest.log(Status.PASS, "Database connection established successfully");
    }

    @Test(description = "Verify query execution returns correct data", dependsOnMethods = "testDatabaseConnection")
    public void testQueryExecution() throws SQLException {
        extentTest = ExtentReportManager.createTest("Query Execution",
                "Verify SELECT query returns expected results");
        extentTest.log(Status.INFO, "Executing SELECT query");

        List<Map<String, Object>> results = dbManager.executeQuery("SELECT * FROM users");

        extentTest.log(Status.INFO, "Query returned " + results.size() + " rows");
        Assert.assertEquals(results.size(), 3, "Should return 3 users");

        // Verify first user
        Map<String, Object> firstUser = results.get(0);
        Assert.assertEquals(firstUser.get("name"), "John Doe", "First user name should match");
        Assert.assertEquals(firstUser.get("role"), "Admin", "First user role should be Admin");

        extentTest.log(Status.PASS, "Query executed successfully and data verified");
    }

    @Test(description = "Verify row count in users table", dependsOnMethods = "testDatabaseConnection")
    public void testRowCount() throws SQLException {
        extentTest = ExtentReportManager.createTest("Row Count Verification",
                "Verify correct number of rows in table");
        extentTest.log(Status.INFO, "Counting rows in users table");

        int count = dbManager.getRowCount("users");

        extentTest.log(Status.INFO, "Found " + count + " rows");
        Assert.assertEquals(count, 3, "Users table should have 3 rows");
        extentTest.log(Status.PASS, "Row count verification successful");
    }

    @Test(description = "Verify filtered query results", dependsOnMethods = "testDatabaseConnection")
    public void testFilteredQuery() throws SQLException {
        extentTest = ExtentReportManager.createTest("Filtered Query",
                "Verify WHERE clause filtering");
        extentTest.log(Status.INFO, "Executing filtered query for Admin users");

        List<Map<String, Object>> results = dbManager.executeQuery(
                "SELECT * FROM users WHERE role = 'Admin'");

        extentTest.log(Status.INFO, "Query returned " + results.size() + " admin user(s)");
        Assert.assertEquals(results.size(), 1, "Should return 1 admin user");
        Assert.assertEquals(results.get(0).get("name"), "John Doe",
                "Admin user should be John Doe");

        extentTest.log(Status.PASS, "Filtered query executed successfully");
    }

    @AfterClass
    public void tearDown() throws SQLException {
        // Clean up
        dbManager.executeUpdate("DROP TABLE IF EXISTS users");
        dbManager.disconnect();
    }

    @AfterSuite
    public void afterSuite() {
        ExtentReportManager.flush();
    }
}
