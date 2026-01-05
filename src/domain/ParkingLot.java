package domain;
import  model.*;
import java.util.*;

public class ParkingLot {
    private final String parkingLotId;
    private final int noOfFloors;
    private final int slotsPerFloor;
    private final List<Floor> floors;
    private final Map<String, Ticket> activeTickets = new HashMap<>();

    public ParkingLot(String parkingLotId, int noOfFloors, int slotsPerFloor) {
        this.parkingLotId = parkingLotId;
        this.noOfFloors = noOfFloors;
        this.slotsPerFloor = slotsPerFloor;
        this.floors = new ArrayList<>(noOfFloors);
        for (int f = 1; f <= noOfFloors; f++) {
            floors.add(new Floor(f, slotsPerFloor));
        }
    }
    public Ticket parkVehicle(Vehicle vehicle) {
        for (Floor floor : floors) {
            Optional<Slot> maybe = floor.findFirstFreeSlotForVehicle(vehicle.getType());
            if (maybe.isPresent()) {
                Slot slot = maybe.get();
                slot.park(vehicle);
                Ticket ticket = new Ticket(parkingLotId, floor.getFloorNo(), slot.getSlotNumber(), vehicle);
                activeTickets.put(ticket.getId(), ticket);
                return ticket;
            }
        }
        return null;
    }

    public Vehicle unparkVehicle(String ticketId) {
        Ticket t = activeTickets.get(ticketId);
        if (t == null) 
            return null;
        int floorNo = t.getFloorNo();
        int slotNo = t.getSlotNo();
        if (floorNo < 1 || floorNo > floors.size()) 
            return null;
        Floor floor = floors.get(floorNo - 1);
        Slot slot = floor.getSlot(slotNo);
        if (slot.isFree()) {
            activeTickets.remove(ticketId);
            return null;
        }
        Vehicle v = slot.unpark();
        activeTickets.remove(ticketId);
        return v;
    }
     public List<Integer> getFreeSlots(int floorNo, VehicleType vt) {
        return floors.get(floorNo - 1).freeSlotsForVehicle(vt);
    }

    public List<Integer> getOccupiedSlots(int floorNo, VehicleType vt) {
        return floors.get(floorNo - 1).occupiedSlotsForVehicle(vt);
    }

    public int getFreeCount(int floorNo, VehicleType vt) {
        return floors.get(floorNo - 1).countFreeForVehicle(vt);
    }

    public int getNoOfFloors() {
        return noOfFloors;
    }

    public int getSlotsPerFloor() {
        return slotsPerFloor;
    }
}



