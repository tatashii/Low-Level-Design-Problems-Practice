package org.example.parkingLot_old;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;


/**
 * Stateless pricing rule. All fields are fixed settings set once in the constructor
 * and never modified, so one instance can be shared by every gate without locks.
 */
public class FareCalculator {

    private final Map<VehicleSize, BigDecimal> ratePerMinute; // immutable copy
    private final BigDecimal peakMultiplier;                  // e.g. 1.10
    private final LocalTime peakStart;                        // inclusive, e.g. 12:00
    private final LocalTime peakEnd;                          // exclusive, e.g. 18:00

    public FareCalculator( BigDecimal peakMultiplier,
                          LocalTime peakStart,
                          LocalTime peakEnd ) {

        this.peakMultiplier = peakMultiplier;
        this.peakStart = peakStart;
        this.peakEnd = peakEnd;
        ratePerMinute = new HashMap<>();
        ratePerMinute.put(VehicleSize.SMALL, BigDecimal.valueOf(2.5));
        ratePerMinute.put(VehicleSize.MEDIUM, BigDecimal.valueOf(5.5));
        ratePerMinute.put(VehicleSize.LARGE, BigDecimal.valueOf(10.5));
    }

    public BigDecimal calculateFee(Ticket ticket, LocalDateTime exitTime) {
        if (ticket == null || exitTime == null) {
            throw new IllegalArgumentException("Ticket and exit time are required.");
        }
        if (exitTime.isBefore(ticket.getEntryTime())) {
            throw new IllegalArgumentException("Exit time is before entry time.");
        }

        long seconds = Duration.between(ticket.getEntryTime(), exitTime).getSeconds();
        // Search
        long chargedMinutes = Math.max(1, (seconds + 59) / 60);  // round up, minimum 1 minute

        // if the vehicle is small then the rate = 2.5
        BigDecimal rate = ratePerMinute.get(ticket.getVehicle().getVehicleSize());
        //               2.5 * no.of.minutes
        BigDecimal fee = rate.multiply(BigDecimal.valueOf(chargedMinutes));

        if (isPeak(ticket.getEntryTime())) {                     // the entry time decides
            fee = fee.multiply(peakMultiplier);
        }
        // Search
        return fee.setScale(2, RoundingMode.HALF_UP);            // money: 2 decimals
    }

    private boolean isPeak(LocalDateTime time) {
        LocalTime t = time.toLocalTime();
        // Search
        return !t.isBefore(peakStart) && t.isBefore(peakEnd);    // [start, end)
    }

}