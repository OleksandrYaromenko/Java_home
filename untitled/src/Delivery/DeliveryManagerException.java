package Delivery;

import NotFound.CourierNotFoundException;
import NotFound.DroneCrashException;
import NotFound.NotFoundException;

public class DeliveryManagerException {
    public void process (DeliveryGlobal delivery, String name, String address){
        try{
            delivery.delivery(name,address);
        }catch (CourierNotFoundException e){
            System.out.println("🚫 Courier error: " + e.getMessage());
        }catch (DroneCrashException e){
            System.out.println("🛑 Drone error: " + e.getMessage());
        }catch (NotFoundException e ){
            System.out.println(e.getMessage());
        }
    }
}
