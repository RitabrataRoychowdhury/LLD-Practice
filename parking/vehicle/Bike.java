package parking.vehicle;

public class Bike implements Vehicle {
    private final String licensePlate;

    public Bike(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    @Override
    public String getLicensePlate() {
        return this.licensePlate;
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.SMALL;
    }

    @Override
    public Vehicle clone(String newLicensePlate) {
        return new Bike(newLicensePlate);
    }
}
