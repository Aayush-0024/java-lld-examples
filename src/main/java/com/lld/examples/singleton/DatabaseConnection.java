package com.lld.examples.singleton;

import lombok.extern.slf4j.Slf4j;

/**
 * Thread-safe Singleton pattern implementation for Database Connection
 * Uses Double-Checked Locking for optimal performance
 */
@Slf4j
public class DatabaseConnection {
    
    private static volatile DatabaseConnection instance;
    private final String connectionString;
    private final long connectionId;
    
    // Private constructor to prevent instantiation
    private DatabaseConnection() {
        this.connectionString = "jdbc:mysql://localhost:3306/mydb";
        this.connectionId = System.currentTimeMillis();
        log.info("Database connection created with ID: {}", connectionId);
    }
    
    /**
     * Returns the singleton instance of DatabaseConnection
     * Uses double-checked locking for thread safety
     * 
     * @return DatabaseConnection instance
     */
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }
    
    /**
     * Gets the connection string
     * 
     * @return connection string
     */
    public String getConnectionString() {
        return connectionString;
    }
    
    /**
     * Gets the unique connection ID
     * 
     * @return connection ID
     */
    public long getConnectionId() {
        return connectionId;
    }
    
    /**
     * Simulates database connection
     */
    public void connect() {
        log.info("Connecting to database: {} with ID: {}", connectionString, connectionId);
    }
    
    /**
     * Simulates database disconnection
     */
    public void disconnect() {
        log.info("Disconnecting from database: {} with ID: {}", connectionString, connectionId);
    }
}
