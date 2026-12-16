import java.util.LinkedList;

/**
 * Represents a purchasable attraction or stall in the park (such as a food
 * stall, drink stall, or souvenir store) that maintains a guest line and
 * serves guests.
 */
public interface Purchasable {

    /**
     * Serves and removes the next guest from the waiting line.
     *
     * @return the guest who was served, or {@code null} if the line is empty
     */
    Guest serveGuest();

    /**
     * Adds a guest to the waiting line for this purchasable location.
     *
     * @param guest the guest joining the line
     */
    void addGuestLine(Guest guest);

    /**
     * Returns the display name of this purchasable location.
     *
     * @return the name of the purchasable stall or store
     */
    String getName();
}