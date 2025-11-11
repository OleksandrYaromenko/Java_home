import Delivery.CourierDelivery;
import Delivery.DeliveryGlobal;
import Delivery.DeliveryManagerException;
import Delivery.DroneDelivery;


public class Main {
    public static void main(String[] args) {
        DeliveryManagerException manager = new DeliveryManagerException();
        DeliveryGlobal d = new DeliveryGlobal();
        CourierDelivery cd = new CourierDelivery("Tome");
        DroneDelivery dd = new DroneDelivery(32);
        DroneDelivery dd2 = new DroneDelivery(0);
        manager.process(d, "Alice", "Main Street 5");
        manager.process(cd, "Bob", "Krakow, Długa 15");
        manager.process(dd, "Kate", "Park Ave 12");
        manager.process(dd2, "", "Central Ave 7");




    }
}