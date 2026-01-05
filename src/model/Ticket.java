package model;

public class Ticket {
    private final String id;
    private final String parkingLotID;
    private final int floorNo;
    private final int slotNo;
    private final Vehicle vehicle;

    public Ticket(String parkingLotID, int floorNo, int slotNo, Vehicle vehicle){
        this.parkingLotID = parkingLotID;
        this.floorNo = floorNo;
        this.slotNo = slotNo;
        this.vehicle = vehicle;
        this.id = String.format("%s_%d_%d", parkingLotID, floorNo, slotNo);
    }

    public String getId(){
        return id;
    }
    public int getFloorNo(){
        return floorNo;
    }
    public int getSlotNo() {
        return slotNo;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
    
}
