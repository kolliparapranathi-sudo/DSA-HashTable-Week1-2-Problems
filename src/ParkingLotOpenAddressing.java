
public class ParkingLotOpenAddressing {

    static String[] spots = new String[10];

    static int hash(String plate) {
        return Math.abs(plate.hashCode()) % spots.length;
    }

    static void park(String plate) {

        int index = hash(plate);

        while (spots[index] != null) {
            index = (index + 1) % spots.length;
        }

        spots[index] = plate;
        System.out.println("Parked at spot " + index);
    }

    public static void main(String[] args) {

        park("ABC123");
        park("XYZ999");
    }
}