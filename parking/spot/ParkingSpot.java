package parking.spot;

import parking.vehicle.VehicleSize;
import parking.vehicle.Vehicle;

/**
 * Core parking spot interface.
 * Supports Prototype pattern via cloneSpot().
 */
public interface ParkingSpot {
    boolean isAvailable();
    void vacate();
    void occupy(Vehicle vehicle);
    VehicleSize getSize();
    int getSpotNumber();
    ParkingSpot cloneSpot(int newSpotNumber);
}
