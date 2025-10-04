package com.lld.examples.singleton;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for DatabaseConnection Singleton
 */
class DatabaseConnectionTest {
    
    @Test
    void testSingletonInstance() {
        // Get two instances
        DatabaseConnection instance1 = DatabaseConnection.getInstance();
        DatabaseConnection instance2 = DatabaseConnection.getInstance();
        
        // They should be the same instance
        assertSame(instance1, instance2, "Both instances should be the same");
    }
    
    @Test
    void testConnectionProperties() {
        DatabaseConnection instance = DatabaseConnection.getInstance();
        
        // Test connection properties
        assertNotNull(instance.getConnectionString(), "Connection string should not be null");
        assertTrue(instance.getConnectionString().contains("jdbc:mysql"), "Should contain JDBC MySQL connection");
        assertTrue(instance.getConnectionId() > 0, "Connection ID should be positive");
    }
    
    @Test
    void testMultipleInstancesSameProperties() {
        DatabaseConnection instance1 = DatabaseConnection.getInstance();
        DatabaseConnection instance2 = DatabaseConnection.getInstance();
        
        // Both instances should have the same connection ID
        assertEquals(instance1.getConnectionId(), instance2.getConnectionId(), 
                   "Both instances should have the same connection ID");
        assertEquals(instance1.getConnectionString(), instance2.getConnectionString(), 
                   "Both instances should have the same connection string");
    }
    
    @Test
    void testConnectionOperations() {
        DatabaseConnection instance = DatabaseConnection.getInstance();
        
        // Test that operations don't throw exceptions
        assertDoesNotThrow(() -> instance.connect(), "Connect should not throw exception");
        assertDoesNotThrow(() -> instance.disconnect(), "Disconnect should not throw exception");
    }
}
