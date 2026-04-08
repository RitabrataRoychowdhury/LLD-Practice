package parking.vehicle;

/**
 * Factory Pattern — centralizes vehicle creation logic.
 * Adding a new vehicle type only requires updating this factory.
 */
public class VehicleFactory {

    public static Vehicle createVehicle(VehicleSize size, String licensePlate) {
        switch (size) {
            case SMALL:  return new Bike(licensePlate);
            case MEDIUM: return new Car(licensePlate);
            case LARGE:  return new Truck(licensePlate);
            default:
                throw new IllegalArgumentException("Unknown vehicle size: " + size);
        }
    }

    /** Prototype-based creation — clone from an existing vehicle template */
    public static Vehicle createFromPrototype(Vehicle prototype, String newLicensePlate) {
        return prototype.clone(newLicensePlate);
    }
}
