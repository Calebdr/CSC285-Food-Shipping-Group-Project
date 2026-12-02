public class ShipmentNotificationHandler implements Subscriber {
    private static final int LOW_STOCK = 10;
    private final Receiveable receiveable;

    public ShipmentNotificationHandler(){
        this.receiveable = new Receiveable();
    }
    public ShipmentNotificationHandler(Receiveable receiveable){
        this.receiveable = receiveable;
    }
     @Override
     public void onStockAvailable(String item, int requested, String zone){
         System.out.println("[Shipment in Progress] An order has been processed and "+ requested +" "+ item+
                 " is currently being loading and shipped from "+ zone + ". ");
         receiveable.onStockAvailable(item,requested,zone);
     }

    @Override
    public void onOutOfStock(String item, int requested,int remaining, String zone){
        System.out.println("[Failed Order] "+ item +" could not be fulfilled due to either" +
                "being either low or completely out of stock. Restock Needed. ");
        receiveable.onOutOfStock(item,requested,remaining,zone);
    }

    @Override
    public void onLowStock(String item, int remaining, String zone) {
        if(remaining <= LOW_STOCK && remaining>0){
            System.out.println("[Stock Low Replenish ASAP] "+item+" is currently running low in stock ("+remaining+")\n");
        }
    }
}
