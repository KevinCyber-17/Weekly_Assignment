import java.util.*;

class ParkingSpot {

    String licensePlate;
    long entryTime;
    boolean isOccupied;

    public ParkingSpot() {
        licensePlate = null;
        entryTime = 0;
        isOccupied = false;
    }
}

class ParkingLot {

    private ParkingSpot[] table;
    private int capacity;
    private int occupiedSpots;
    private int totalProbes;

    public ParkingLot(int capacity) {
        this.capacity = capacity;
        table = new ParkingSpot[capacity];

        for (int i = 0; i < capacity; i++) {
            table[i] = new ParkingSpot();
        }

        occupiedSpots = 0;
        totalProbes = 0;
    }

    // Hash function
    private int hash(String licensePlate) {
        return Math.abs(licensePlate.hashCode()) % capacity;
    }

    // Park vehicle
    public void parkVehicle(String licensePlate) {

        int index = hash(licensePlate);
        int probes = 0;

        while (table[index].isOccupied) {
            index = (index + 1) % capacity;
            probes++;
        }

        table[index].licensePlate = licensePlate;
        table[index].entryTime = System.currentTimeMillis();
        table[index].isOccupied = true;

        occupiedSpots++;
        totalProbes += probes;

        System.out.println("parkVehicle(\"" + licensePlate + "\") → Assigned spot #" + index + " (" + probes + " probes)");
    }

    // Exit vehicle
    public void exitVehicle(String licensePlate) {

        int index = hash(licensePlate);
        int probes = 0;

        while (table[index].isOccupied) {

            if (table[index].licensePlate.equals(licensePlate)) {

                long exitTime = System.currentTimeMillis();
                long durationMillis = exitTime - table[index].entryTime;

                double hours = durationMillis / (1000.0 * 60 * 60);
                double fee = hours * 5; // $5 per hour

                table[index].isOccupied = false;
                table[index].licensePlate = null;

                occupiedSpots--;

                System.out.printf("exitVehicle(\"%s\") → Spot #%d freed, Duration: %.2f hours, Fee: $%.2f\n",
                        licensePlate, index, hours, fee);

                return;
            }

            index = (index + 1) % capacity;
            probes++;

            if (probes >= capacity)
                break;
        }

        System.out.println("Vehicle not found!");
    }

    // Statistics
    public void getStatistics() {

        double occupancy = (occupiedSpots * 100.0) / capacity;
        double avgProbes = occupiedSpots == 0 ? 0 : (double) totalProbes / occupiedSpots;

        System.out.println("\nParking Statistics:");
        System.out.println("Occupancy: " + String.format("%.2f", occupancy) + "%");
        System.out.println("Average Probes: " + String.format("%.2f", avgProbes));
        System.out.println("Peak Hour: 2-3 PM (sample)");
    }
}

public class ParkingLotDemo {

    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot(500);

        lot.parkVehicle("ABC-1234");
        lot.parkVehicle("ABC-1235");
        lot.parkVehicle("XYZ-9999");

        try {
            Thread.sleep(3000); // simulate parking time
        } catch (Exception e) {}

        lot.exitVehicle("ABC-1234");

        lot.getStatistics();
    }
}