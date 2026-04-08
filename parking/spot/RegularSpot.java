package parking.spot;

import parking.vehicle.VehicleSize;

public class RegularSpot extends AbstractParkingSpot {

    public RegularSpot(int spotNumber) {
        super(spotNumber);
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.MEDIUM;
    }

    @Override
    public ParkingSpot cloneSpot(int newSpotNumber) {
        return new RegularSpot(newSpotNumber);
    }
}
