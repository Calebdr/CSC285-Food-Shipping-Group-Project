public interface Subscriber {

    void onStockAvailable(String item, int requested, String zone);

    void onOutOfStock(String item, int requested,int available, String zone);

    void onLowStock(String item, int remaining, String zone);
}

