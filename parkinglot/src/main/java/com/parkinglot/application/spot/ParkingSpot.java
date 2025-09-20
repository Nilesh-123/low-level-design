package com.parkinglot.application.spot;

import com.parkinglot.application.vehicle.Vehicle;
import com.parkinglot.application.vehicle.VehicleSize;

public interface ParkingSpot {
    boolean isAvailable();
    void occupy(Vehicle vehicle);
    void vacate();
    int getSpotNumber();
    VehicleSize getSize();
}
