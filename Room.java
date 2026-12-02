public class Room {

    private final String[] items;
    private final int[] quantities;
    private int count;


    public Room(int capacity){
        this.items= new String [capacity];
        this.quantities = new int [capacity];
        this.count = 0;
    }

    private int indexOf (String item) {
        for (int i = 0; i < count; i++){
            if (items[i].equalsIgnoreCase(item)){
                return i;
            }
        }
        return -1;
    }

    public void addItem(String item,int quantity){
        int idx = indexOf(item);
        if (idx >=0){
            quantities[idx] += quantity;

        } else if (count < items.length) {
            items[count] =item;
            quantities[count] =quantity;
            count++;
        } else {
            System.out.println("Room Storage is full.");
        }
    }

    public int getQuantity(String item){
        int idx = indexOf(item);
        return (idx >=0) ? quantities[idx] : 0;
    }

    public void setQuantity( String item, int quantity) {
        int safeQty = Math.max(0, quantity);
        int idx = indexOf(item);
        if (idx >= 0) {
            quantities[idx] = safeQty;
        } else if (count < items.length) {
            items[count] = item;
            quantities[count] = safeQty;
            count++;
        }
    }
}
