package parking.manager;

import parking.fare.FareStrategy;
import parking.spot.ParkingSpot;
import parking.spot.ParkingSpotFactory;
import parking.ticket.Ticket;
import parking.vehicle.Vehicle;
import parking.vehicle.VehicleSize;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

/**
 * Optimized ParkingManager:
 * - ConcurrentLinkedDeque per size for O(1) poll/add of available spots
 * - ConcurrentHashMap for thread-safe vehicle-to-spot and vehicle-to-ticket lookups
 * - Uses Factory + Builder internally
 */
public class ParkingManager {
    private final Map<VehicleSize, ConcurrentLinkedDeque<ParkingSpot>> availableSpots;
    private final Map<String, ParkingSpot> vehicleToSpotMap;
    private final Map<String, Ticket> vehicleToTicketMap;
    private final FareStrategy fareStrategy;

    public ParkingManager(FareStrategy fareStrategy) {
        this.availableSpots = new EnumMap<>(VehicleSize.class);
        for (VehicleSize size : VehicleSize.values()) {
            availableSpots.put(size, new ConcurrentLinkedDeque<>());
        }
        this.vehicleToSpotMap = new ConcurrentHashMap<>();
        this.vehicleToTicketMap = new ConcurrentHashMap<>();
        this.fareStrategy = fareStrategy;
    }

    /** Bulk-add spots using Prototype pattern */
    public void addSpots(ParkingSpot prototype, int count, int startNumber) {
        List<ParkingSpot> spots = ParkingSpotFactory.createSpots(prototype, count, startNumber);
        for (ParkingSpot spot : spots) {
            availableSpots.get(spot.getSize()).add(spot);
        }
    }

    /** Add a single spot via Factory */
    public void addSpot(VehicleSize size, int spotNumber) {
        ParkingSpot spot = ParkingSpotFactory.createSpot(size, spotNumber);
        availableSpots.get(size).add(spot);
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        String plate = vehicle.getLicensePlate();
        if (vehicleToSpotMap.containsKey(plate)) {
            throw new IllegalStateException("Vehicle " + plate + " is already parked");
        }

        ParkingSpot spot = findAvailableSpot(vehicle.getSize());
        if (spot == null) {
            return null;
        }

        spot.occupy(vehicle);
        vehicleToSpotMap.put(plate, spot);

        Ticket ticket = new Ticket.Builder()
                .vehicle(vehicle)
                .parkingSpot(spot)
                .fareStrategy(fareStrategy)
                .build();

        vehicleToTicketMap.put(plate, ticket);
        return ticket;
    }

    public Ticket unparkVehicle(Vehicle vehicle) {
        String plate = vehicle.getLicensePlate();
        ParkingSpot spot = vehicleToSpotMap.remove(plate);
        Ticket ticket = vehicleToTicketMap.remove(plate);

        if (spot == null || ticket == null) {
            throw new IllegalStateException("Vehicle " + plate + " is not parked here");
        }

        spot.vacate();
        availableSpots.get(spot.getSize()).add(spot);
        ticket.markExit();
        return ticket;
    }

    private ParkingSpot findAvailableSpot(VehicleSize vehicleSize) {
        for (VehicleSize size : VehicleSize.values()) {
            if (vehicleSize.fitsIn(size)) {
                ParkingSpot spot = availableSpots.get(size).poll();
                if (spot != null) return spot;
            }
        }
        return null;
    }

    public int getAvailableCount(VehicleSize size) {
        return availableSpots.get(size).size();
    }
}
