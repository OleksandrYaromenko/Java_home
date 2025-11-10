import Delivery.CourierDelivery;
import Delivery.DeliveryGlobal;
import Delivery.DroneDelivery;
import HomeworkAbstrat.SimpleGreeter;


public class Main {
    public static void main(String[] args) {
        DeliveryGlobal d = new DeliveryGlobal();
        CourierDelivery cd = new CourierDelivery("Tome");
        DroneDelivery dd = new DroneDelivery(32);

        d.delivery("Alice", "Main Street 5");
        cd.delivery("Bob", "Park Ave 12");
        dd.delivery("Kate", "Sunset Blvd 7");

        System.out.println(cd.getName());
        SimpleGreeter SG = new SimpleGreeter();



    }
}