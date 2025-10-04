package com.lld.examples.factory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for VehicleFactory
 */
class VehicleFactoryTest {
    
    @Test
    void testCreateCar() {
        VehicleFactory.Vehicle car = VehicleFactory.createVehicle(
            VehicleFactory.VehicleType.CAR, "Toyota", "Camry");
        
        assertNotNull(car, "Car should not be null");
        assertTrue(car instanceof VehicleFactory.Car, "Should be instance of Car");
        assertEquals("Toyota", car.getBrand(), "Brand should match");
        assertEquals("Camry", car.getModel(), "Model should match");
        assertTrue(car.getVehicleInfo().contains("Car"), "Vehicle info should contain 'Car'");
    }
    
    @Test
    void testCreateMotorcycle() {
        VehicleFactory.Vehicle motorcycle = VehicleFactory.createVehicle(
            VehicleFactory.VehicleType.MOTORCYCLE, "Honda", "CBR600");
        
        assertNotNull(motorcycle, "Motorcycle should not be null");
        assertTrue(motorcycle instanceof VehicleFactory.Motorcycle, "Should be instance of Motorcycle");
        assertEquals("Honda", motorcycle.getBrand(), "Brand should match");
        assertEquals("CBR600", motorcycle.getModel(), "Model should match");
        assertTrue(motorcycle.getVehicleInfo().contains("Motorcycle"), "Vehicle info should contain 'Motorcycle'");
    }
    
    @Test
    void testCreateTruck() {
        VehicleFactory.Vehicle truck = VehicleFactory.createVehicle(
            VehicleFactory.VehicleType.TRUCK, "Ford", "F-150");
        
        assertNotNull(truck, "Truck should not be null");
        assertTrue(truck instanceof VehicleFactory.Truck, "Should be instance of Truck");
        assertEquals("Ford", truck.getBrand(), "Brand should match");
        assertEquals("F-150", truck.getModel(), "Model should match");
        assertTrue(truck.getVehicleInfo().contains("Truck"), "Vehicle info should contain 'Truck'");
    }
    
    @Test
    void testCreateBus() {
        VehicleFactory.Vehicle bus = VehicleFactory.createVehicle(
            VehicleFactory.VehicleType.BUS, "Mercedes", "Sprinter");
        
        assertNotNull(bus, "Bus should not be null");
        assertTrue(bus instanceof VehicleFactory.Bus, "Should be instance of Bus");
        assertEquals("Mercedes", bus.getBrand(), "Brand should match");
        assertEquals("Sprinter", bus.getModel(), "Model should match");
        assertTrue(bus.getVehicleInfo().contains("Bus"), "Vehicle info should contain 'Bus'");
    }
    
    @Test
    void testVehicleOperations() {
        VehicleFactory.Vehicle car = VehicleFactory.createVehicle(
            VehicleFactory.VehicleType.CAR, "BMW", "X5");
        
        // Test that operations don't throw exceptions
        assertDoesNotThrow(() -> car.start(), "Start should not throw exception");
        assertDoesNotThrow(() -> car.stop(), "Stop should not throw exception");
    }
}
