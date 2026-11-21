package org.example.parkingLot_old;

public class Spot {
    private final String spotId;
    private final VehicleSize spotSize;
    private boolean isFree = true;

//     it's not allowed that the constructor not initialized final fields

    //    public Spot(){
//
//    }
    public Spot(String spotId, VehicleSize spotSize) {

        if (spotId.isBlank() || spotSize.toString().isBlank()) {
            throw new IllegalArgumentException("license plate cannot be empty.");
        }
        this.spotId = spotId;
        this.spotSize = spotSize;
    }

    // Methods
    /*
     * "SpotManager is the caller to spot public methods"
     * 1. what will the caller command(do write operations) the spot
     * on non-final fields
     * 2. what will the caller read from spot => final fields => getter methods
     *
     * */

    // getters & read operations
    public String getSpotId() {
        return this.spotId;
    }

    public VehicleSize getSpotSize() {
        return spotSize;
    }

    // special read operation : validation & checking
    public boolean isFree() {
        return isFree;
    }

    // command methods
    protected void vacate() {
        System.out.println("log info : spot with id" + this.spotId + "has been vacated.");
        this.isFree = true;
    }

    protected void occupy() {
        System.out.println("log info : spot with id" + this.spotId + "has been occupied.");
        this.isFree = false;
    }


}
