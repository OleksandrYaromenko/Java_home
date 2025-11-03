package Delivery;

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

    public void delivery(String recipientName,String address){
        System.out.println("Delivering package to " + recipientName+ " at " + address);
    }
}
