package parking.fare;

import parking.vehicle.VehicleSize;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Charges per hour with different rates per vehicle size.
 */
public class HourlyFareStrategy implements FareStrategy {
    private static final BigDecimal MINUTES_PER_HOUR = new BigDecimal(60);
    private static final BigDecimal BIKE_RATE = new BigDecimal("10");
    private static final BigDecimal CAR_RATE = new BigDecimal("20");
    private static final BigDecimal TRUCK_RATE = new BigDecimal("40");

    @Override
    public BigDecimal calculateFare(BigDecimal durationInMinutes, VehicleSize vehicleSize) {
        BigDecimal hours = durationInMinutes.divide(MINUTES_PER_HOUR, 2, RoundingMode.CEILING);
        switch (vehicleSize) {
            case SMALL:  return hours.multiply(BIKE_RATE);
            case MEDIUM: return hours.multiply(CAR_RATE);
            case LARGE:  return hours.multiply(TRUCK_RATE);
            default:     return BigDecimal.ZERO;
        }
    }
}
