package parking.ticket;

import parking.fare.FareStrategy;
import parking.fare.HourlyFareStrategy;
import parking.spot.ParkingSpot;
import parking.vehicle.Vehicle;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Builder Pattern — Ticket has many fields, some optional (exitTime, fareStrategy).
 * Builder makes construction readable and safe.
 */
public class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private final FareStrategy fareStrategy;

    private Ticket(Builder builder) {
        this.ticketId = builder.ticketId;
        this.vehicle = builder.vehicle;
        this.parkingSpot = builder.parkingSpot;
        this.entryTime = builder.entryTime;
        this.exitTime = builder.exitTime;
        this.fareStrategy = builder.fareStrategy;
    }

    public BigDecimal calculateDurationMinutes() {
        LocalDateTime end = Objects.requireNonNullElseGet(exitTime, LocalDateTime::now);
        return new BigDecimal(Duration.between(entryTime, end).toMinutes());
    }

    public BigDecimal calculateFare() {
        return fareStrategy.calculateFare(calculateDurationMinutes(), vehicle.getSize());
    }

    public void markExit() {
        this.exitTime = LocalDateTime.now();
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getParkingSpot() { return parkingSpot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }

    // ---- Builder ----
    public static class Builder {
        private String ticketId;
        private Vehicle vehicle;
        private ParkingSpot parkingSpot;
        private LocalDateTime entryTime;
        private LocalDateTime exitTime;
        private FareStrategy fareStrategy;

        public Builder vehicle(Vehicle vehicle) {
            this.vehicle = vehicle;
            return this;
        }

        public Builder parkingSpot(ParkingSpot parkingSpot) {
            this.parkingSpot = parkingSpot;
            return this;
        }

        public Builder entryTime(LocalDateTime entryTime) {
            this.entryTime = entryTime;
            return this;
        }

        public Builder exitTime(LocalDateTime exitTime) {
            this.exitTime = exitTime;
            return this;
        }

        public Builder fareStrategy(FareStrategy fareStrategy) {
            this.fareStrategy = fareStrategy;
            return this;
        }

        public Ticket build() {
            if (this.ticketId == null) {
                this.ticketId = UUID.randomUUID().toString();
            }
            if (this.entryTime == null) {
                this.entryTime = LocalDateTime.now();
            }
            if (this.fareStrategy == null) {
                this.fareStrategy = new HourlyFareStrategy();
            }
            Objects.requireNonNull(vehicle, "Vehicle is required");
            Objects.requireNonNull(parkingSpot, "ParkingSpot is required");
            return new Ticket(this);
        }
    }
}
