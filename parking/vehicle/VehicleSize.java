package parking.vehicle;

public enum VehicleSize {
    SMALL(1),
    MEDIUM(2),
    LARGE(3);

    private final int level;

    VehicleSize(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    /** A vehicle can fit in a spot if the spot level >= vehicle level */
    public boolean fitsIn(VehicleSize spotSize) {
        return spotSize.level >= this.level;
    }
}
