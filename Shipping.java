public class Shipping {
    private final Storage storage;

    public Shipping(Storage storage) {
        this.storage = storage;
    }

    public void sendOrder(String restaurant, OrderItem[] order) {
        System.out.println("\nOrder for " + restaurant + ";");
        storage.receiveOrderList(order);
    }
}