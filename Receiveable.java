
public class Receiveable {

    private static final int LOW_STOCK = 10;

    //Goodordernotif

    public void onStockAvailable(
        String item, int requested, String zone) {

        System.out.println(
            "[SUCCESS] " + requested + " " + item +
            " successfully shipped from " + zone + "."
        );

        // Low stock notification
        // The current Storage class does not expose
        // remaining inventory to this callback.
    }

    //Bad order notif

    public void onOutOfStock(
        String item, int requested, int available, String zone) {

        System.out.println(
            "[OUT OF STOCK] Unable to fulfill order for " + item +
            ". Requested: " + requested +
            ", Available: " + available + "."
        );
    }


}
