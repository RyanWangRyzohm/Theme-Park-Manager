import java.util.LinkedList;
import java.util.Queue;

/**
 * Represents a restroom facility in the theme park with a FIFO queue for guests.
 */
public class Restroom {
    private Queue<Guest> line;
    private String name;

    /**
     * Constructs a new Restroom with the given name and an empty waiting line.
     *
     * @param name the name or location of the restroom
     */
    public Restroom(String name) {
        this.line = new LinkedList<>();
        this.name = name;
    }

    /**
     * Adds a guest to the back of the restroom line.
     *
     * @param guest the guest joining the line
     */
    public void addGuestLine(Guest guest) {
        if (guest != null) {
            line.add(guest);
        }
    }

    /**
     * Removes and returns the next guest at the front of the restroom line.
     *
     * @return the guest who used the restroom, or null if the line is empty
     */
    public Guest useRestroom() {
        return line.poll();
    }

    /**
     * Returns the name of the restroom.
     *
     * @return the restroom's name
     */
    public String getName() {
        return name;
    }
}