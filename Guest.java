/**
 * Represents a visitor in the theme park with a unique ID, name, and balance.
 */
public class Guest {
    private String name;
    private int id;
    private static int totalID = 1;
    private double money;

    /**
     * Constructs a Guest with the specified name and assigns a unique ID.
     *
     * @param name the name of the guest
     */
    public Guest(String name) {
        this.name = name;
        id = totalID;
        totalID++;
    }

    /**
     * Constructs a Guest with a default name ("no name provided") and assigns a unique ID.
     */
    public Guest() {
        this("no name provided");
    }

    /**
     * Returns the guest's current name.
     *
     * @return the guest's name
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the guest's name if the provided name is not null.
     *
     * @param newName the new name to assign to the guest
     */
    public void changeName(String newName) {
        if (newName == null) {
            System.out.println("no name provided");
        } else {
            name = newName;
            System.out.println("name changed to: " + name);
        }
    }

    /**
     * Returns the guest's unique ID.
     *
     * @return the guest's ID
     */
    public int getId() {
        return id;
    }
}