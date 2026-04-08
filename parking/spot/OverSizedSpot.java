package parking.spot;

import parking.vehicle.VehicleSize;

public class OverSizedSpot extends AbstractParkingSpot {

    public OverSizedSpot(int spotNumber) {
        super(spotNumber);
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.LARGE;
    }

    @Override
    public ParkingSpot cloneSpot(int newSpotNumber) {
        return new OverSizedSpot(newSpotNumber);
    }
}
