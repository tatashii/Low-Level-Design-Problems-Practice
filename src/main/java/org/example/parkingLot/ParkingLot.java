package org.example.parkingLot;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    List<Ticket> tickets = new ArrayList<>();

    List<Spot> spots = List.of(
            new Spot("101", VehicleSize.MOTORCYCLE),
            new Spot("102", VehicleSize.CAR),
            new Spot("103", VehicleSize.LARGE),
            new Spot("104", VehicleSize.MOTORCYCLE),
            new Spot("105", VehicleSize.CAR),
            new Spot("106", VehicleSize.LARGE),
            new Spot("107", VehicleSize.MOTORCYCLE),
            new Spot("108", VehicleSize.CAR),
            new Spot("109", VehicleSize.LARGE),
            new Spot("1010", VehicleSize.MOTORCYCLE),
            new Spot("1011", VehicleSize.CAR)
    );
    int capacity = spots.size();

    synchronized public void parkingRequest(String vehicleNumber, VehicleSize vehicleSize) {
        // validate all mandatory data is provided
        // check parkingLot capacity not full
        if (!(capacity < 1)) {
            Spot avaialbleSpot = freeMatchSpot(spots, vehicleSize);
            if (avaialbleSpot != null) {
                // why not write => avaialbleSpot.setOccupied(true); => to respect encapsulation
                // here i need to handle concurrency => what if 2 requests fight for same spot
                avaialbleSpot.occupySpot();
                // update[decrease] parkingLot capacity
                capacity -= 1;
                Ticket ticket = createTicket(avaialbleSpot.getSpotId(), vehicleSize, vehicleNumber);
                // maybe later we can convert list to map to enhance accessing / serching
                tickets.add(ticket);
                // parking ticket prove
                generateTicketInfo(ticket);
            } else {
                System.out.println("there is no free spot matching your vehicle");
            }
        } else {
            System.out.println("the parkingLot is full now");
        }
    }

//    private Spot freeMatchSpot(List<Spot> spots, VehicleSize vehicleSize) {
//        Spot availableSpot = null;
//        for (Spot spot : spots){
//            if(spot.canFit(vehicleSize)){
//                availableSpot = spot;
//                return spot;
//            }
//        }
//        return availableSpot;
//    }

    private Spot freeMatchSpot(List<Spot> spots, VehicleSize vehicleSize) {
        Spot availableSpot = null;
        for (Spot spot : spots) {
            if (spot.getVehicleSize() == vehicleSize) {
                availableSpot = spot;
                return spot;
            }
        }
        return availableSpot;
    }

    private Ticket createTicket(String spotId, VehicleSize vehicleSize, String vehicleNumber) {
        Ticket ticket = new Ticket(LocalDateTime.now(), spotId, vehicleSize, vehicleNumber);
        return ticket;
    }

    private void generateTicketInfo(Ticket ticket) {
        ticket.toString();
    }

    // here should i send spot or get its id from ticket then return it and use it
    // what is good impl and why , im thinking to get it from ticket since who will call this method
    // the machine that generate ticket and it doesn't know ticket to provide it , right?
    public void closeExitRequest(Spot spot, Ticket ticket) {
        // close ticket
        closeTicket(ticket);
        // calc price
        BigDecimal totalPrice = calcPrice(ticket);
        ticket.setTotalPrice(totalPrice);
        // free spot
        spot.freeUpSpot();
        // change[increase] parkingLot capacity
        capacity += 1;

    }

    private void closeTicket(Ticket ticket) {
        ticket.setExistTime(LocalDateTime.parse(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm"))));
    }

    private BigDecimal calcPrice(Ticket ticket) {
        // every minute will cost 0.5
        // calculate total minutes
        long totalMinutes = Duration.between(ticket.getEntyTime(), ticket.getExistTime()).toMinutes();
        return BigDecimal.valueOf(totalMinutes * 0.5);
    }

}
