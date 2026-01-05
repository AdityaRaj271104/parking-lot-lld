package model;

public class Slot {
    private final int slotNumber;
    private final SlotType slotType;
    private Vehicle parkedVehicle;

    public Slot(int slotNumber, SlotType slotType){
        this.slotNumber = slotNumber;
        this.slotType = slotType;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public boolean isFree() {
        return parkedVehicle == null;
    }
    public void park(Vehicle v){
        this.parkedVehicle = v;
    }

    public Vehicle unpark(){
        Vehicle v = this.parkedVehicle;
        this.parkedVehicle = null;
        return v;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

}
