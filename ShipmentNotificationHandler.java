public class ShipmentNotificationHandler implements Subscriber {
    private static final int LOW_STOCK = 10;

     @Override
     public void onStockAvailable(String item, int requested, String zone){
         System.out.println("Your order has been processed and "+ requested + item+
                 " is on its way from "+ zone + ". ");;
     }

    @Override
    public void onOutOfStock(String item, int requested,int remaining, String zone){
        System.out.println("Your order for "+ item +" could not be fulfilled due to either" +
                "being either low or completely out of stock.  ");
    }

    @Override
    public void onLowStock(String item, int remaining, String zone) {
        if(remaining <= LOW_STOCK && remaining>0){
            System.out.println("Your item "+item+" is currently running low in stock ("+remaining+")" +
                    "your item is likely going to remain completely unavailable until stock is replenished.");
        }
    }
}
