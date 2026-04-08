package parking.spot;

import parking.vehicle.VehicleSize;

public class CompactSpot extends AbstractParkingSpot {

    public CompactSpot(int spotNumber) {
        super(spotNumber);
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.SMALL;
    }

    @Override
    public ParkingSpot cloneSpot(int newSpotNumber) {
        return new CompactSpot(newSpotNumber);
    }
}
