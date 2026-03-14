package com.codurance.lsp;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class VehicleShould {

    /**
     * Verifies that a vehicle's engine starts and reports as started.
     */
    @Test
    public void start_engine() {
        Vehicle vehicle = new TestableVehicle();

        vehicle.startEngine();

        assertThat(vehicle.engineIsStarted()).isTrue();
    }

    /**
     * Verifies that a vehicle's engine can be stopped.
     */
    @Test
    public void stop_engine() {
        Vehicle vehicle = new TestableVehicle();

        vehicle.startEngine();
        vehicle.stopEngine();

        assertThat(vehicle.engineIsStarted()).isFalse();
    }

    /**
     * Concrete implementation of Vehicle for testing purposes.
     * Provides a minimal implementation of the abstract fill() method.
     */
    public class TestableVehicle extends Vehicle {

        @Override
        public void fill() {
            // No operation for test purposes
        }
    }
}