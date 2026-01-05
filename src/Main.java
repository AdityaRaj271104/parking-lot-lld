import domain.ParkingLot;
import model.Vehicle;
import model.VehicleType;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;



public class Main {
    
    private static ParkingLot parkingLot = null;
    private static final String PARKING_LOT_ID = "PR1234";

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            if (line.equalsIgnoreCase("exit")) break;
            processCommand(line);
        }
    }

    private static void processCommand(String line) {
        String[] parts = line.split("\\s+");
        String cmd = parts[0].toLowerCase();

        switch (cmd) {
            case "create_parking_lot":
                handleCreate(parts);
                break;
            case "park_vehicle":
                handlePark(parts);
                break;
            case "unpark_vehicle":
                handleUnpark(parts);
                break;
            case "display":
                handleDisplay(parts);
                break;
            default:
               
                break;
        }
    }

    private static void handleCreate(String[] parts) {
        if (parts.length != 4) return;
        String id = parts[1];
        int floors = Integer.parseInt(parts[2]);
        int slots = Integer.parseInt(parts[3]);
       
        parkingLot = new ParkingLot(id, floors, slots);
        System.out.println(String.format("Created parking lot with %d floors and %d slots per floor", floors, slots));
    }

    private static void handlePark(String[] parts) {
        if (parkingLot == null) return;
        if (parts.length != 4) return;
        try {
            VehicleType vt = VehicleType.fromString(parts[1]);
            String reg = parts[2];
            String color = parts[3];
            Vehicle v = new Vehicle(vt, reg, color);
            var ticket = parkingLot.parkVehicle(v);
            if (ticket == null) {
                System.out.println("Parking Lot Full");
            } else {
                System.out.println("Parked vehicle. Ticket ID: " + ticket.getId());
            }
        } catch (Exception e) {
            
        }
    }

    private static void handleUnpark(String[] parts) {
        if (parkingLot == null) return;
        if (parts.length != 2) return;
        String ticketId = parts[1];
        var vehicle = parkingLot.unparkVehicle(ticketId);
        if (vehicle == null) {
            System.out.println("Invalid Ticket");
        } else {
            System.out.println(String.format("Unparked vehicle with Registration Number: %s and Color: %s",
                    vehicle.getRegistrationNumber(), vehicle.getColor()));
        }
    }

    private static void handleDisplay(String[] parts) {
        if (parkingLot == null) return;
        if (parts.length != 3) return;
        String displayType = parts[1];
        String vehicleTypeStr = parts[2];
        try {
            VehicleType vt = VehicleType.fromString(vehicleTypeStr);
            switch (displayType) {
                case "free_count":
                    for (int f = 1; f <= parkingLot.getNoOfFloors(); f++) {
                        int c = parkingLot.getFreeCount(f, vt);
                        System.out.println(String.format("No. of free slots for %s on Floor %d: %d",
                                vt.name(), f, c));
                    }
                    break;
                case "free_slots":
                    for (int f = 1; f <= parkingLot.getNoOfFloors(); f++) {
                        List<Integer> slots = parkingLot.getFreeSlots(f, vt);
                        String out = slots.stream()
                                .map(Object::toString)
                                .collect(Collectors.joining(","));
                        System.out.println(String.format("Free slots for %s on Floor %d: %s",
                                vt.name(), f, out));
                    }
                    break;
                case "occupied_slots":
                    for (int f = 1; f <= parkingLot.getNoOfFloors(); f++) {
                        List<Integer> slots = parkingLot.getOccupiedSlots(f, vt);
                        String out = slots.stream()
                                .map(Object::toString)
                                .collect(Collectors.joining(","));
                        System.out.println(String.format("Occupied slots for %s on Floor %d: %s",
                                vt.name(), f, out));
                    }
                    break;
                default:
                    
            }
        } catch (Exception e) {
           
        }
    }
}
