package parking.spot;

import parking.vehicle.Vehicle;

/**
 * Template Method — shared occupy/vacate/isAvailable logic lives here once.
 * Subclasses only define getSize() and cloneSpot().
 */
public abstract class AbstractParkingSpot implements ParkingSpot {
    protected final int spotNumber;
    protected Vehicle vehicle;

    protected AbstractParkingSpot(int spotNumber) {
        this.spotNumber = spotNumber;
        this.vehicle = null;
    }

    @Override
    public int getSpotNumber() {
        return this.spotNumber;
    }

    @Override
    public boolean isAvailable() {
        return vehicle == null;
    }

    @Override
    public void occupy(Vehicle vehicle) {
        if (!isAvailable()) {
            throw new IllegalStateException("Spot " + spotNumber + " is already occupied");
        }
        if (!vehicle.getSize().fitsIn(getSize())) {
            throw new IllegalArgumentException(
                "Vehicle size " + vehicle.getSize() + " doesn't fit in spot size " + getSize());
        }
        this.vehicle = vehicle;
    }

    @Override
    public void vacate() {
        this.vehicle = null;
    }
}
