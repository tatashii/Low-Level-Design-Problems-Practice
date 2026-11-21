package org.example.parkingLot_old;

public class Vehicle {
    /* we write fields that that the class need to save data of it
        cuz it will be used later (search with it ? , help in answering any question ?  )
    */
    private final String licensePlate;
    private final VehicleSize vehicleSize;

    // final fields must be instantiated only one time once creating the object
    // all fields are final then this class is immutable
    public Vehicle(String licensePlate, VehicleSize vehicleSize) {
        if (licensePlate.isBlank()) {
            throw new IllegalArgumentException("license plate cannot be empty.");
        }
        this.licensePlate = licensePlate;
        this.vehicleSize = vehicleSize;
    }

    // getter


    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleSize getVehicleSize() {
        return vehicleSize;
    }
}
