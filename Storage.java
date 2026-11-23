public class Storage {
    public static final String COLD = "Cold Storage";
    public static final String ROOM = "Room Temperature";

    private final Cold coldStorage;
    private final Room roomStorage;


    public int getStock(String item, String zone){
        if (COLD(zone)) {
            coldStorage.setQuantity (item, new Quantity);
        }
        else if (ROOM(zone)) {
            roomStorage.setQuantity(item,new Quantity);
        }


    }



}
