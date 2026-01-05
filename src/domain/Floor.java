package domain;

import model.Slot;
import model.SlotType;
import model.VehicleType;
import java.util.*;

public class Floor {
    private final int floorNumber;
    private final int totalSlots;
    private final List<Slot> slots;

    public Floor(int floorNumber, int totalSlots){
        this.floorNumber = floorNumber;
        this.totalSlots = totalSlots;
        this.slots = new ArrayList<>(totalSlots);
        initSlots();
    }

    private void initSlots(){
        for(int i = 1; i<=totalSlots; i++){
            SlotType st;
            if(i == 1){
                st = SlotType.TRUCK;
            }
            else if(i == 2 || i == 3){
                st = SlotType.BIKE;
            }

            else{
                st = SlotType.CAR;
            }
            slots.add(new Slot(i, st));
        }
    }

    public int getFloorNo(){
        return floorNumber;
    }

    public Optional<Slot> findFirstFreeSlotForVehicle(VehicleType vt){
        SlotType needed = SlotType.fromVehicleType(vt);
        for(Slot s: slots){
            if(s.getSlotType() == needed && s.isFree()){
                return Optional.of(s);
            }
        }
        return Optional.empty();
    }

    public boolean isSlotOccupied(int slotNo) {
        if (slotNo < 1 || slotNo > totalSlots){
            return false;
        }
        return !slots.get(slotNo - 1).isFree();
    }

    public Slot getSlot(int slotNo) {
        return slots.get(slotNo - 1);
    }

    public int countFreeForVehicle(VehicleType vt){
        SlotType needed = SlotType.fromVehicleType(vt);

        int c = 0;
        for(Slot s: slots){
             if (s.getSlotType() == needed && s.isFree()) 
                c++;
        }

        return c;
    }

    public List<Integer> freeSlotsForVehicle(VehicleType vt) {
        SlotType needed = SlotType.fromVehicleType(vt);
        List<Integer> res = new ArrayList<>();
        for (Slot s : slots) {
            if (s.getSlotType() == needed && s.isFree()) 
                res.add(s.getSlotNumber());
        }
        return res;
    }
    public List<Integer> occupiedSlotsForVehicle(VehicleType vt) {
        SlotType needed = SlotType.fromVehicleType(vt);
        List<Integer> res = new ArrayList<>();
        for (Slot s : slots) {
            if (s.getSlotType() == needed && !s.isFree()) res.add(s.getSlotNumber());
        }
        return res;
    }

    public int getTotalSlots() {
        return totalSlots;
    }
}
