import java.util.LinkedList;
import java.util.Queue;

/**
 * Represents a food stall in the theme park that serves guests in a FIFO queue.
 */
public class FoodStall implements Purchasable {
    private Queue<Guest> line;
    private String name;

    /**
     * Constructs a new FoodStall with the given name and an empty waiting line.
     *
     * @param name the name of the food stall
     */
    public FoodStall(String name) {
        this.line = new LinkedList<>();
        this.name = name;
    }
    public FoodStall() {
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
     * Adds a guest to the back of the food stall's waiting line.
     *
     * @param guest the guest joining the line
     */
    public void addGuestLine(Guest guest) {
        if (guest != null) {
            line.add(guest);
        }
    }

    /**
     * Returns the name of the food stall.
     *
     * @return the food stall's name
     */
    public String getName() {
        return name;
    }
}