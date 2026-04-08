package parking.vehicle;

/**
 * Core vehicle interface.
 * Supports Prototype pattern via clone().
 */
public interface Vehicle {
    String getLicensePlate();
    VehicleSize getSize();
    Vehicle clone(String newLicensePlate);
}
