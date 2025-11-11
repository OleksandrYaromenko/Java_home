package Delivery;

import NotFound.CourierNotFoundException;

public class CourierDelivery extends DeliveryGlobal {
    private String name;

    public CourierDelivery (String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void delivery(String recipientName, String address) {
        if(name == null || name.isBlank()){
            throw new CourierNotFoundException("Courier not found!");
        }
        super.delivery(recipientName, address);
        System.out.println("Courier" + name + "is delivery package to " + recipientName + " at " + address);
    }
}
