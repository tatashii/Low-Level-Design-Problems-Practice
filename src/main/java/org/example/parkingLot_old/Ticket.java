package org.example.parkingLot_old;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ticket {
    // mutable class => half its attributes are final(initialized  once the ticket object is created)
    // & the other are non-final(it will be null at first then at exist will be initialized)

    // final attributes
    private final String id;
    private final Spot spot;
    private final Vehicle vehicle;
    private final LocalDateTime entryTime;

    // non-final attributes
    private LocalDateTime exitTime;
    private BigDecimal fee;
    // derived field is needed to be calc and print on ticket
    private Long durationInMinutes;

    public Ticket(String id, Spot spot, Vehicle vehicle, LocalDateTime entryTime) {
        this.id = id;
        this.spot = spot;
        this.vehicle = vehicle;
        this.entryTime = entryTime;
    }

    // if the ticket in the system (activeTickets map in parking lot class )
    // and no exitTime is set then the ticket is active
    public boolean isTicketActive() {
        return exitTime == null;
    }

    // close session
    public void closeSession(LocalDateTime exitTime, BigDecimal fee) {
        setExitTime(exitTime);
        setDuration();
        setTicketFee(fee);
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public void setDuration() {
        this.durationInMinutes = Duration.between(this.exitTime, this.entryTime).toMinutes();
    }

    public void setTicketFee(BigDecimal fee) {
        this.fee = fee;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
