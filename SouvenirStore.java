import java.util.LinkedList;
import java.util.Queue;

/**
 * Represents a souvenir store in the theme park that serves guests in a FIFO queue.
 */
public class SouvenirStore implements Purchasable {
    private Queue<Guest> line;
    private String name;

    /**
     * Constructs a new souvenirStore with the given name and an empty waiting line.
     *
     * @param name the name of the souvenir store
     */
    public SouvenirStore(String name) {
        this.line = new LinkedList<>();
        this.name = name;
    }
    public SouvenirStore() {
        this.line = new LinkedList<>();
        this.name = "no name given";
    }

    /**
     * Removes and returns the next guest at the front of the line.
     *
     * @return the guest being served, or null if the line is empty
     */
    public Guest serveGuest() {
        if (!line.isEmpty()) {
            return line.poll();
        } else {
            return null;
        }
    }

    /**
     * Adds a guest to the back of the souvenir store's waiting line.
     *
     * @param guest the guest joining the line
     */
    public void addGuestLine(Guest guest) {
        if (guest != null) {
            line.add(guest);
        }
    }

    /**
     * Returns the name of the souvenir store.
     *
     * @return the souvenir store's name
     */
    public String getName() {
        return name;
    }
}