
public class ShipmentNotifHandler {

    private Storage storage;

    public Shipping(Storage storage) {
        this.storage = storage;
    }

    //Receive and process an order
    public void sendOrder(String companyName, OrderItem[] order) {

        System.out.println(
            " SHIPPING ORDER FOR " + companyName + " ====="
        );

        if (order == null) {
            System.out.println("This order is empty.");
            return;
        }

        System.out.println("Receiving order from " + companyName);

        //send order storage
        storage.receiveOrderList(order);

        System.out.println(
            "Finished processing order for " + companyName
        );
    }


        //Your order is on the way!

        /*Your items are low in stock and may not be available for a short period of time. Do not
          worry though, they will be back in full stock soon. */

        /*Your items are currently unavailable. As soon as they are available again you will receive
          a notification letting you know that your shipment is on its way.         */

}
