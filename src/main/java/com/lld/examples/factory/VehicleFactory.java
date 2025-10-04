package com.lld.examples.factory;

import lombok.extern.slf4j.Slf4j;

/**
 * Factory Pattern implementation for creating different types of vehicles
 */
@Slf4j
public class VehicleFactory {
    
    /**
     * Creates a vehicle based on the type specified
     * 
     * @param type the type of vehicle to create
     * @param brand the brand of the vehicle
     * @param model the model of the vehicle
     * @return Vehicle instance
     * @throws IllegalArgumentException if vehicle type is not supported
     */
    public static Vehicle createVehicle(VehicleType type, String brand, String model) {
        log.info("Creating vehicle of type: {} with brand: {} and model: {}", type, brand, model);
        
        return switch (type) {
            case CAR -> new Car(brand, model);
            case MOTORCYCLE -> new Motorcycle(brand, model);
            case TRUCK -> new Truck(brand, model);
            case BUS -> new Bus(brand, model);
        };
    }
    
    /**
     * Enum for supported vehicle types
     */
    public enum VehicleType {
        CAR, MOTORCYCLE, TRUCK, BUS
    }
    
    /**
     * Abstract Vehicle class
     */
    public static abstract class Vehicle {
        protected final String brand;
        protected final String model;
        
        protected Vehicle(String brand, String model) {
            this.brand = brand;
            this.model = model;
        }
        
        public abstract void start();
        public abstract void stop();
        public abstract String getVehicleInfo();
        
        public String getBrand() {
            return brand;
        }
        
        public String getModel() {
            return model;
        }
    }
    
    /**
     * Car implementation
     */
    public static class Car extends Vehicle {
        public Car(String brand, String model) {
            super(brand, model);
        }
        
        @Override
        public void start() {
            log.info("Starting car: {} {}", brand, model);
        }
        
        @Override
        public void stop() {
            log.info("Stopping car: {} {}", brand, model);
        }
        
        @Override
        public String getVehicleInfo() {
            return String.format("Car - Brand: %s, Model: %s", brand, model);
        }
    }
    
    /**
     * Motorcycle implementation
     */
    public static class Motorcycle extends Vehicle {
        public Motorcycle(String brand, String model) {
            super(brand, model);
        }
        
        @Override
        public void start() {
            log.info("Starting motorcycle: {} {}", brand, model);
        }
        
        @Override
        public void stop() {
            log.info("Stopping motorcycle: {} {}", brand, model);
        }
        
        @Override
        public String getVehicleInfo() {
            return String.format("Motorcycle - Brand: %s, Model: %s", brand, model);
        }
    }
    
    /**
     * Truck implementation
     */
    public static class Truck extends Vehicle {
        public Truck(String brand, String model) {
            super(brand, model);
        }
        
        @Override
        public void start() {
            log.info("Starting truck: {} {}", brand, model);
        }
        
        @Override
        public void stop() {
            log.info("Stopping truck: {} {}", brand, model);
        }
        
        @Override
        public String getVehicleInfo() {
            return String.format("Truck - Brand: %s, Model: %s", brand, model);
        }
    }
    
    /**
     * Bus implementation
     */
    public static class Bus extends Vehicle {
        public Bus(String brand, String model) {
            super(brand, model);
        }
        
        @Override
        public void start() {
            log.info("Starting bus: {} {}", brand, model);
        }
        
        @Override
        public void stop() {
            log.info("Stopping bus: {} {}", brand, model);
        }
        
        @Override
        public String getVehicleInfo() {
            return String.format("Bus - Brand: %s, Model: %s", brand, model);
        }
    }
}
