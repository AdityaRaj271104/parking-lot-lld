package model;

public enum VehicleType {
    CAR, BIKE, TRUCK;

    public static VehicleType fromString(String s) { 
        return VehicleType.valueOf(s.toUpperCase()); 
    }
}
