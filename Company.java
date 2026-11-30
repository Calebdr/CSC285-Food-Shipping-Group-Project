
public class Company {

    private Storage storage;
    private Receiveable receiveable;
    private Shipping shipping;

    public Company() {

        //create receiveable
        receiveable = new Receiveable();

        //create storage and connect receiveable
        storage = new Storage(20, receiveable);

        //create shipping system
        shipping = new Shipping(storage);
    }

    //setup inventory
    public void setupInventory() {

        System.out.println("===== INITIALIZING STORAGE =====");

        //Room
        storage.stockItem("Buns", 100, Storage.ROOM);
        storage.stockItem("Fries", 50, Storage.ROOM);
        storage.stockItem("Napkins", 200, Storage.ROOM);

        //Cold 
        storage.stockItem("Beef", 40, Storage.COLD);
        storage.stockItem("Chicken", 20, Storage.COLD);
        storage.stockItem("Cheese", 15, Storage.COLD);
    }

    //McDonald's Order Template
    public OrderItem[] mcdonaldsOrder() {

        return new OrderItem[] {
            new OrderItem("Buns", 20, Storage.ROOM),
            new OrderItem("Beef", 10, Storage.COLD)
        };
    }

    //BK Order Template
    public OrderItem[] burgerKingOrder() {

        return new OrderItem[] {
            new OrderItem("Chicken", 30, Storage.COLD),
            new OrderItem("Buns", 10, Storage.ROOM)
        };
    }

    //Wendy's Order Template
    public OrderItem[] wendysOrder() {

        return new OrderItem[] {
            new OrderItem("Cheese", 10, Storage.COLD),
            new OrderItem("Fries", 45, Storage.ROOM)
        };
    }

    // Send orders through shipping
    public void processOrders() {

        System.out.println(SHIPPING CATALOG);

        shipping.sendOrder("McDonald's", mcdonaldsOrder());

        shipping.sendOrder("Burger King", burgerKingOrder());

        shipping.sendOrder("Wendy's", wendysOrder());
    }

    public static void main(String[] args) {

        Company company = new Company();

        company.setupInventory();

        company.processOrders();
    }


 public static void main(String[] args) {
        //Orders
        //Order order = new Order(new mcdonaldsOrder()); Have preset company orders?
        //order
        //order.SendOrder();

        //Notification

        //InventoryState

    }

}

/* This project will consist of # parts.
The goal is to create a Shipping Catalog program that will...

Receive an Order from a Order Template ==> Check To See If Stock Is Available ==> If Available ==> Take The Requested Items Out Of Storage
                                                          |                                                           |
                                                          v                                                           v
                                If Not Available Send A Message That It Can't Be Done              Send A Message To Company For Success

OUR GOAL, We will recieve 3 orders from 3 fast food companies, 1 one of them will be unable to be fulfilled, 1 will be able to,
and 1 will recieve a "Low Stock" notification.

Storage will have two different subsections that it will store different items based on whether they can be stored at room temperature
or be put in cold storage. Drawing from a standard "Item" archetype, "RoomTemp" items will have what they are and how many there are,
"ColdTemp" items will have what they are, how many they are, and what temperature they need to be preserved on.

 */
