# Parking Lot System

A parking lot management system built with clean OOP principles, multiple design patterns, and real-world performance optimizations.

## Project Structure

```
parking/
  vehicle/        → Vehicle interface, concrete types (Bike, Car, Truck), VehicleSize enum, VehicleFactory
  spot/           → ParkingSpot interface, AbstractParkingSpot, concrete spots, ParkingSpotFactory
  fare/           → FareStrategy interface, HourlyFareStrategy, FlatFareStrategy
  ticket/         → Ticket with nested Builder
  manager/        → ParkingManager (orchestrates everything)
```

## Design Patterns

### Factory Pattern
**Where:** `VehicleFactory`, `ParkingSpotFactory`

Centralizes object creation so the rest of the codebase never calls `new Bike(...)` or `new CompactSpot(...)` directly. Adding a new vehicle type (e.g., Van) or spot type means updating one switch statement in the factory — not hunting through scattered `new` calls everywhere.

```java
Vehicle v = VehicleFactory.createVehicle(VehicleSize.MEDIUM, "ABC-123");
ParkingSpot s = ParkingSpotFactory.createSpot(VehicleSize.SMALL, 1);
```

### Builder Pattern
**Where:** `Ticket.Builder`

Ticket has 6 fields, some optional (exitTime), some with sensible defaults (ticketId auto-generates, entryTime defaults to now, fareStrategy defaults to hourly). A telescoping constructor would be unreadable. The builder makes construction explicit, validates required fields, and keeps Ticket immutable from the outside.

```java
Ticket ticket = new Ticket.Builder()
    .vehicle(car)
    .parkingSpot(spot)
    .fareStrategy(new HourlyFareStrategy())
    .build();
```

### Prototype Pattern
**Where:** `Vehicle.clone()`, `ParkingSpot.cloneSpot()`, used by both factories

Allows stamping out copies from a template object without knowing its concrete class. Particularly useful for bulk spot creation — give a prototype CompactSpot and get 50 clones without the factory needing to know the type.

```java
// Clone 100 compact spots from a single template
List<ParkingSpot> spots = ParkingSpotFactory.createSpots(new CompactSpot(0), 100, 1);

// Clone a vehicle template with a new plate
Vehicle clone = VehicleFactory.createFromPrototype(existingCar, "NEW-PLATE");
```

### Strategy Pattern
**Where:** `FareStrategy` interface, `HourlyFareStrategy`, `FlatFareStrategy`

Pricing logic is decoupled from Ticket and ParkingManager. You can swap strategies at runtime — hourly for regular lots, flat rate for event parking, or add a weekend/surge strategy later without touching any existing code. The strategy is injected into ParkingManager and flows into every Ticket it creates.

```java
// Regular lot
ParkingManager weekdayLot = new ParkingManager(new HourlyFareStrategy());

// Event parking
ParkingManager eventLot = new ParkingManager(new FlatFareStrategy(new BigDecimal("50")));
```

### Template Method Pattern
**Where:** `AbstractParkingSpot`

All three spot types (Compact, Regular, OverSized) had identical `occupy()`, `vacate()`, `isAvailable()`, and `getSpotNumber()` implementations — pure copy-paste. The abstract base class holds all shared logic once. Subclasses only override `getSize()` and `cloneSpot()`, reducing each to ~15 lines.

## Optimizations

### O(1) Spot Lookup
**Before:** Linear scan through a `List<ParkingSpot>` to find an available spot — O(n) per park operation.

**After:** `ConcurrentLinkedDeque<ParkingSpot>` per size tier. `poll()` grabs an available spot in O(1). When a vehicle leaves, `add()` returns the spot to the pool in O(1).

### Thread Safety
The system uses `ConcurrentHashMap` for vehicle-to-spot and vehicle-to-ticket mappings, and `ConcurrentLinkedDeque` for spot pools. This makes it safe for concurrent entry/exit gates without external synchronization.

### EnumMap for Size Buckets
`EnumMap<VehicleSize, ...>` is used instead of `HashMap` for the size-to-spots mapping. EnumMap is backed by a plain array indexed by enum ordinal — faster lookups, less memory, no hashing overhead.

### License Plate Keying
Vehicle lookups use the license plate string as the map key instead of object identity. This avoids issues with object equality and makes lookups work correctly even if the Vehicle object is reconstructed.

### Size Compatibility via Enum Level
`VehicleSize.fitsIn()` compares numeric levels instead of using if/else chains. A SMALL vehicle (level 1) fits in any spot with level >= 1. This scales cleanly if new sizes are added between existing ones.

### Validation at the Right Layer
- `AbstractParkingSpot.occupy()` throws if the spot is taken or the vehicle doesn't fit — prevents silent failures
- `ParkingManager.parkVehicle()` throws if a vehicle is already parked — prevents double-parking
- `Ticket.Builder.build()` validates required fields with `Objects.requireNonNull` — fails fast at construction time

## UML Diagram

Open `parking-uml.drawio` with the Draw.io VS Code extension or at [app.diagrams.net](https://app.diagrams.net) to view the full class diagram with all relationships.
