package org.example.parkingLot;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class Ticket {
    private final String ticketId;
    private final LocalDateTime entyTime;
    private final String spotId;
    private final VehicleSize vehicleSize;
    private final String vehicleNumber;
    LocalDateTime existTime;
    BigDecimal totalPrice;
    boolean isActive = true;

    // Starts at 1000 and safely increments across threads
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(1000);

    public Ticket(LocalDateTime entyTime,String spotId,VehicleSize vehicleSize,String vehicleNumber){
        // Automatically generates "TKT-1001", "TKT-1002", etc.
        this.ticketId = "TKT-" + ID_GENERATOR.incrementAndGet();
        this.entyTime = entyTime;
        this.spotId = spotId;
        this.vehicleSize = vehicleSize;
        this.vehicleNumber = vehicleNumber;
    }

    public void setExistTime(LocalDateTime existTime){
        this.existTime = existTime;
    }
    public void setTotalPrice(BigDecimal totalPrice){
        this.totalPrice = totalPrice;
    }
    public boolean checkTicketStatus(){
        return isActive;
    }
    public void changeTicketStatus(){
        isActive = false;
    }

    public LocalDateTime getEntyTime() {
        return entyTime;
    }

    public LocalDateTime getExistTime() {
        return existTime;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String entryStr = (entyTime != null) ? entyTime.format(fmt) : "N/A";
        String exitStr = (existTime != null) ? existTime.format(fmt) : "Still Parked";
        String priceStr = (totalPrice != null) ? "$" + totalPrice : "Pending";

        return """
           ==============================
                  PARKING TICKET
           ==============================
           Spot ID     : %s
           Vehicle     : %s [%s]
           Entry Time  : %s
           Exit Time   : %s
           Total Price : %s
           ==============================
           """.formatted(spotId, vehicleNumber, vehicleSize, entryStr, exitStr, priceStr);
    }
}

/*
*
* 1. isActive boolean
	2. entyTime
	3. existTime
	4. spot id
	5. vehicleSize
	6. license plate
	7. total price
	8. setExitTime()
	9. checkTicketStatus()
	10. changeTicketStatus()
*
* */