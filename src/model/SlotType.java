package model;

public enum SlotType {
    CAR, BIKE, TRUCK;
    
    public static SlotType fromVehicleType(VehicleType vt){
        switch (vt) {
            case CAR:
                return CAR;
            case BIKE:
                return BIKE;
            case TRUCK:
                return TRUCK;
        
            default: throw new IllegalArgumentException("Unknown vehicle type: " + vt);
              
        }
    }
}
