import java.util.ArrayList;

/**
 * Represents a rideable attraction in the park (such as a roller coaster,
 * dark ride, or flat ride) that queues guests, estimates wait times, and
 * runs ride cycles.
 */
public interface Ridable {

    /**
     * Adds a guest to the ride's waiting line.
     *
     * @param guest the guest joining the ride line
     */
    void addGuestLine(Guest guest);

    /**
     * Removes and returns the next guest from the ride's waiting line.
     *
     * @return the removed guest, or {@code null} if the line is empty
     */
    Guest removeGuestLine();

    /**
     * Runs one ride cycle and returns the list of guests who boarded.
     *
     * @return the list of guests who rode during the cycle
     */
    ArrayList<Guest> cycle();

    /**
     * Calculates or updates estimated wait times for guests in the ride line.
     */
    void calculateWaits();

    /**
     * Returns the display name of the ride.
     *
     * @return the ride name
     */
    String getName();
}