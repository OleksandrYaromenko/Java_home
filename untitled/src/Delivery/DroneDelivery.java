package Delivery;


import NotFound.DroneCrashException;

public class DroneDelivery extends DeliveryGlobal {
    private int flightAltitude;

    public DroneDelivery(int flightAltitude){
        this.flightAltitude = flightAltitude;
    }

    public int getFlightAltitude() {
        return flightAltitude;
    }

    public void setFlightAltitude(int flightAltitude) {
        this.flightAltitude = flightAltitude;
    }

    @Override
    public void delivery(String recipientName, String address) {
        if (flightAltitude <= 0){
            throw new DroneCrashException("Drone cannot start: wrong altitude " + flightAltitude);
        }

        System.out.println("Drone flying at " + flightAltitude
                + " meters delivers package to " + recipientName + " at " + address);
    }
}
