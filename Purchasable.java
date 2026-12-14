import java.util.LinkedList;

public interface Purchasable{
    int calculateOrderPrice(int orderCount);
    void serveGuest();
    void addGuestLine(Guest guest, int orderCount);
}
