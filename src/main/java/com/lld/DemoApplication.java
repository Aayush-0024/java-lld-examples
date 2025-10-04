package com.lld;

import com.lld.examples.factory.VehicleFactory;
import com.lld.examples.observer.NewsAgency;
import com.lld.examples.observer.TVChannel;
import com.lld.examples.observer.RadioStation;
import com.lld.examples.observer.OnlineNewsPortal;
import com.lld.examples.singleton.DatabaseConnection;
import lombok.extern.slf4j.Slf4j;

/**
 * Demo application showcasing Java Low Level Design patterns
 */
@Slf4j
public class DemoApplication {
    
    public static void main(String[] args) {
        log.info("=== Java Low Level Design Patterns Demo ===");
        
        // Singleton Pattern Demo
        demonstrateSingletonPattern();
        
        // Factory Pattern Demo
        demonstrateFactoryPattern();
        
        // Observer Pattern Demo
        demonstrateObserverPattern();
        
        log.info("=== Demo completed successfully! ===");
    }
    
    /**
     * Demonstrates the Singleton pattern
     */
    private static void demonstrateSingletonPattern() {
        log.info("\n--- Singleton Pattern Demo ---");
        
        // Get multiple instances
        DatabaseConnection connection1 = DatabaseConnection.getInstance();
        DatabaseConnection connection2 = DatabaseConnection.getInstance();
        
        // Verify they are the same instance
        log.info("Connection 1 ID: {}", connection1.getConnectionId());
        log.info("Connection 2 ID: {}", connection2.getConnectionId());
        log.info("Same instance: {}", connection1 == connection2);
        
        // Use the connection
        connection1.connect();
        connection1.disconnect();
    }
    
    /**
     * Demonstrates the Factory pattern
     */
    private static void demonstrateFactoryPattern() {
        log.info("\n--- Factory Pattern Demo ---");
        
        // Create different types of vehicles
        VehicleFactory.Vehicle car = VehicleFactory.createVehicle(
            VehicleFactory.VehicleType.CAR, "Toyota", "Camry");
        VehicleFactory.Vehicle motorcycle = VehicleFactory.createVehicle(
            VehicleFactory.VehicleType.MOTORCYCLE, "Honda", "CBR600");
        VehicleFactory.Vehicle truck = VehicleFactory.createVehicle(
            VehicleFactory.VehicleType.TRUCK, "Ford", "F-150");
        
        // Display vehicle information
        log.info("Created: {}", car.getVehicleInfo());
        log.info("Created: {}", motorcycle.getVehicleInfo());
        log.info("Created: {}", truck.getVehicleInfo());
        
        // Demonstrate vehicle operations
        car.start();
        motorcycle.start();
        truck.start();
        
        car.stop();
        motorcycle.stop();
        truck.stop();
    }
    
    /**
     * Demonstrates the Observer pattern
     */
    private static void demonstrateObserverPattern() {
        log.info("\n--- Observer Pattern Demo ---");
        
        // Create news agency and observers
        NewsAgency newsAgency = new NewsAgency();
        TVChannel cnn = new TVChannel("CNN");
        RadioStation bbc = new RadioStation("BBC Radio");
        OnlineNewsPortal techCrunch = new OnlineNewsPortal("TechCrunch");
        
        // Register observers
        newsAgency.addObserver(cnn);
        newsAgency.addObserver(bbc);
        newsAgency.addObserver(techCrunch);
        
        log.info("Registered {} observers", newsAgency.getObserverCount());
        
        // Broadcast news (all observers will be notified)
        newsAgency.setNews("Breaking: Java LLD patterns are working perfectly!");
        
        // Remove one observer
        newsAgency.removeObserver(cnn);
        log.info("Removed CNN, now {} observers remain", newsAgency.getObserverCount());
        
        // Broadcast another news
        newsAgency.setNews("Update: Singleton, Factory, and Observer patterns demonstrated successfully!");
    }
}
