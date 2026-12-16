import java.util.LinkedList;

public interface Purchasable{
    Guest serveGuest();
    void addGuestLine(Guest guest);
    String getName();
}
