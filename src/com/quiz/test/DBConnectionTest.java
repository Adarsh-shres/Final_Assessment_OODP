package com.quiz.test;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.quiz.database.DatabaseConnection; 

public class DBConnectionTest {

    private Connection conn;

    @Before
    public void setUp() {
        System.out.println("--> Setting up connection for test...");
        try {
            conn = DatabaseConnection.getConnection(); 
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    

    @After
    public void tearDown() throws SQLException {
        if (conn != null && !conn.isClosed()) {
            System.out.println("Closing connection after test...");
            conn.close();
        }
    }

    @Test
    public void testConnectionValidity() {
        System.out.println("Validity Test");
        assertNotNull("Connection object should not be null", conn);
        try {
            assertTrue("Connection should be valid and open", conn.isValid(2));
        } catch (SQLException e) {
            fail("Validation failed: " + e.getMessage());
        }
    }

    @Test
    public void testSimpleQueryExecution() {
        System.out.println("Running a dummy query");
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT 1");
            
            assertTrue("ResultSet should have data", rs.next());
            assertEquals("Database should return 1", 1, rs.getInt(1));
            
        } catch (SQLException e) {
            fail("Query execution failed: " + e.getMessage());
        }
    }
}