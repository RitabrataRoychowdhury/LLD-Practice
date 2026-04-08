package parking.spot;

import parking.vehicle.VehicleSize;
import java.util.ArrayList;
import java.util.List;

/**
 * Factory Pattern — creates spots by size.
 * Also supports Prototype-based bulk creation from a template spot.
 */
public class ParkingSpotFactory {

    public static ParkingSpot createSpot(VehicleSize size, int spotNumber) {
        switch (size) {
            case SMALL:  return new CompactSpot(spotNumber);
            case MEDIUM: return new RegularSpot(spotNumber);
            case LARGE:  return new OverSizedSpot(spotNumber);
            default:
                throw new IllegalArgumentException("Unknown spot size: " + size);
        }
    }

    /** Prototype-based bulk creation — clone a template spot N times */
    public static List<ParkingSpot> createSpots(ParkingSpot prototype, int count, int startNumber) {
        List<ParkingSpot> spots = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            spots.add(prototype.cloneSpot(startNumber + i));
        }
        return spots;
    }
}
