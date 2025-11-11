package Delivery;

import NotFound.NotFoundException;

public class DeliveryGlobal {
    public String recipientName;
    public String  address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public void delivery(String recipientName,String address) {
        if (recipientName == null || recipientName.isBlank()){
            throw new NotFoundException("Name Client", "please write name");
        }
        if(address == null || address.isBlank()){
            throw new NotFoundException("Address", ". please write address");
        }
        System.out.println("Delivering package to " + recipientName+ " at " + address);
    }
}
