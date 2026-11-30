public class OrderItem {
    private final String name;
    private final int quantity;
    private final String zone;


    public OrderItem(String name, int quantity, String zone){
        this.name =name;
        this.quantity =quantity;
        this.zone = zone;
    }

    public String getName(){
        return name;
    }

    public int getQuantity(){
        return quantity;
    }

    public String getZone(){
        return zone;
    }
}
