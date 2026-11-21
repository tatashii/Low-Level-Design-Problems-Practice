package org.example.parkingLot;

import org.example.parkingLot.VehicleSize;

import java.util.List;

public class Spot {
    private final VehicleSize vehicleSize;
    private final String spotId;
//    boolean isFree = true; // boolean var if not instantiated its value = false
    boolean isFree;

    public Spot(String spotId , VehicleSize vehicleSize){
        this.spotId = spotId;
        this.vehicleSize = vehicleSize;
    }

//    public boolean canFit(VehicleSize vehicleSize) {
//
//        return /*spot must be free also*/ (isFree && this.vehicleSize == vehicleSize);
//    }

    public boolean isSpotFree(){
        return isFree;
    }
    public void freeUpSpot(){
        isFree = true;
    }
    public void occupySpot(){
        isFree = false;
    }
    public String getSpotId(){
        return spotId;
    }
    public VehicleSize getVehicleSize(){
        return vehicleSize;
    }

}
