package parking.fare;

import parking.vehicle.VehicleSize;
import java.math.BigDecimal;

/**
 * Flat rate regardless of duration — useful for daily/event parking.
 */
public class FlatFareStrategy implements FareStrategy {
    private final BigDecimal flatRate;

    public FlatFareStrategy(BigDecimal flatRate) {
        this.flatRate = flatRate;
    }

    @Override
    public BigDecimal calculateFare(BigDecimal durationInMinutes, VehicleSize vehicleSize) {
        return flatRate;
    }
}
