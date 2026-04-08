package parking.fare;

import parking.vehicle.VehicleSize;
import java.math.BigDecimal;

/**
 * Strategy Pattern — different pricing strategies can be swapped at runtime.
 */
public interface FareStrategy {
    BigDecimal calculateFare(BigDecimal durationInMinutes, VehicleSize vehicleSize);
}
