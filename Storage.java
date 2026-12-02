public class Storage {
    public static final String COLD = "AC Storage";
    public static final String ROOM = "Room Temperature";

    private final Cold coldStorage;
    private final Room roomStorage;
    private final Subscriber subscriber;

    public Storage(int capacity, Subscriber subscriber){
        this.coldStorage = new Cold(capacity);
        this.roomStorage = new Room(capacity);
        this.subscriber = subscriber; // Fixed a typo - Bryson Stroope
    }
    public void stockItem(String item, int quantity, String zone){
        if (COLD.equalsIgnoreCase(zone)){
            coldStorage.addItem(item,quantity);
        }
        else if (ROOM.equalsIgnoreCase(zone)){
            roomStorage.addItem(item,quantity);
        }
        else {
            System.out.println("It is unknown where you want to store this.");
        }
    }
    private int getStock(String item, String zone){
        if (COLD.equalsIgnoreCase(zone)){
            return coldStorage.getQuantity(item);
        } else if (ROOM.equalsIgnoreCase(zone)) {
            return roomStorage.getQuantity(item);

        }
        return 0;
    }

    public void setStock(String item, int newQuantity, String zone) {
        if (COLD.equalsIgnoreCase(zone)) {
            coldStorage.setQuantity(item, newQuantity);
        } else if (ROOM.equalsIgnoreCase(zone)) {
            roomStorage.setQuantity(item, newQuantity);
        }
    }
    public void receiveOrderList (OrderItem[] orderList) {
        if (orderList == null) {
            return;
        }
        for (int i = 0; i < orderList.length; i++){
            OrderItem order = orderList [i];
            if (order == null) {
                continue;
            }
            checkandfulfill (order);
        }
    }
//this part is whats actually taking the stuff and spitting it out the mini commands are above
    private void checkandfulfill (OrderItem order){
        String item = order.getName();
        int requested = order.getQuantity();
        String zone = COLD.equalsIgnoreCase(order.getZone()) ? COLD
            : ROOM.equalsIgnoreCase(order.getZone()) ? ROOM :null;

        if (zone == null || requested <= 0){
            subscriber.onOutOfStock(item,requested, 0, order.getZone());
            return;
        }
        int available = getStock(item,zone); // Fixed some typos screwing with the code - Bryson Stroope

        if (available >= requested){
            setStock(item, available - requested, zone);
            subscriber.onStockAvailable(item, requested,zone);

        }
        else {
            subscriber.onOutOfStock(item, requested, available, zone);
        }
    }
    public class Shipping{
        private final Storage storage;

        public Shipping(Storage storage){
            this.storage = storage;
        }

        public void sendOrder(String restaurant,OrderItem[] order) {
            System.out.println("\nOrder for " +restaurant + ";");
            storage.receiveOrderList(order);
        }
    }

}
