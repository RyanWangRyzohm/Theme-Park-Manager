import java.util.*;
public class Park{
    private String name;
    private ArrayList<Guest> guests;
    private ArrayList<Ridable> rides;
    private ArrayList<Purchasable> stalls;
    private ArrayList<Restroom> restrooms;
    private static Scanner input = new Scanner(System.in);// Optional if Restroom isn't Purchasable

    /**
     * Constructs a Park with a specified name.
     * Initializes all ArrayLists used to store park objects.
     *
     * @param name the name of the park
     */
    public Park(String name) {
        this.name = name;
        guests = new ArrayList<>();
        rides = new ArrayList<>();
        stalls = new ArrayList<>();
        restrooms = new ArrayList<>();
    }

    /**
     * Default constructor.
     * Assigns a default name when no name is provided.
     */
    public Park() {
        this("no name given");
    }

// ================= GUEST MANAGEMENT =================

    /**
     * Adds a guest to the park.
     *
     * @param guest the guest being added
     */
    public void add(Guest guest) {
        // Prevents null guests from being added
        if (guest != null) {
            guests.add(guest);
        }
    }

    /**
     * Removes a guest from the park.
     *
     * @param guest the guest being removed
     */
    public void remove(Guest guest) {
        // Prevents attempting to remove a null guest
        if (guest != null) {
            guests.remove(guest);
        }
    }

// ================= ROLLERCOASTER METHODS =================

    /**
     * Adds a roller coaster to the park's ride list.
     *
     * @param rollerCoaster the roller coaster being added
     */
    public void addRollerCoaster(RollerCoaster rollerCoaster) {
        if (rollerCoaster != null) {
            rides.add(rollerCoaster);
        }
    }

    /**
     * Removes a roller coaster from the park's ride list.
     *
     * @param rollerCoaster the roller coaster being removed
     */
    public void removeRollerCoaster(RollerCoaster rollerCoaster) {
        if (rollerCoaster != null) {
            rides.remove(rollerCoaster);
        }
    }

// ================= DARK RIDE METHODS =================

    /**
     * Adds a dark ride to the park's ride list.
     *
     * @param darkRide the dark ride being added
     */
    public void addDarkRide(DarkRide darkRide) {
        if (darkRide != null) {
            rides.add(darkRide);
        }
    }

    /**
     * Removes a dark ride from the park's ride list.
     *
     * @param darkRide the dark ride being removed
     */
    public void removeDarkRide(DarkRide darkRide) {
        if (darkRide != null) {
            rides.remove(darkRide);
        }
    }

// ================= FLAT RIDE METHODS =================

    /**
     * Adds a flat ride to the park's ride list.
     *
     * @param flatRide the flat ride being added
     */
    public void addFlatRide(FlatRide flatRide) {
        if (flatRide != null) {
            rides.add(flatRide);
        }
    }

    /**
     * Removes a flat ride from the park's ride list.
     *
     * @param flatRide the flat ride being removed
     */
    public void removeFlatRide(FlatRide flatRide) {
        if (flatRide != null) {
            rides.remove(flatRide);
        }
    }

// ================= STALLS AND RESTROOMS =================

    /**
     * Adds a food stall to the park's purchasable list.
     *
     * @param foodStall the food stall being added
     */
    public void addFoodStall(FoodStall foodStall) {
        if (foodStall != null) {
            stalls.add(foodStall);
        }
    }

    /**
     * Removes a food stall from the park's purchasable list.
     *
     * @param foodStall the food stall being removed
     */
    public void removeFoodStall(FoodStall foodStall) {
        if (foodStall != null) {
            stalls.remove(foodStall);
        }
    }

    /**
     * Adds a drink stall to the park's purchasable list.
     *
     * @param drinkStall the drink stall being added
     */
    public void addDrinkStall(DrinkStall drinkStall) {
        if (drinkStall != null) {
            stalls.add(drinkStall);
        }
    }

    /**
     * Removes a drink stall from the park's purchasable list.
     *
     * @param drinkStall the drink stall being removed
     */
    public void removeDrinkStall(DrinkStall drinkStall) {
        if (drinkStall != null) {
            stalls.remove(drinkStall);
        }
    }

    /**
     * Adds a souvenir store to the park's purchasable list.
     *
     * @param store the souvenir store being added
     */
    public void addSouvenirStore(SouvenirStore store) {
        if (store != null) {
            stalls.add(store);
        }
    }

    /**
     * Removes a souvenir store from the park's purchasable list.
     *
     * @param store the souvenir store being removed
     */
    public void removeSouvenirStore(SouvenirStore store) {
        if (store != null) {
            stalls.remove(store);
        }
    }

    /**
     * Adds a restroom to the park.
     *
     * @param restroom the restroom being added
     */
    public void addRestroom(Restroom restroom) {
        if (restroom != null) {
            restrooms.add(restroom);
        }
    }

    /**
     * Removes a restroom from the park.
     *
     * @param restroom the restroom being removed
     */
    public void removeRestroom(Restroom restroom) {
        if (restroom != null) {
            restrooms.remove(restroom);
        }
    }

// ================= INSTANTIATION HELPERS =================

    /**
     * Creates a Guest object using user input.
     *
     * @return the newly created Guest
     */
    public static Guest createGuest() {
        Scanner input = new Scanner(System.in);

        System.out.print("Guest name: ");
        String name = input.nextLine();

        return new Guest(name);
    }

    /**
     * Creates a RollerCoaster object using user input.
     *
     * @return the newly created RollerCoaster
     */
    public static RollerCoaster createRollerCoaster() {
        Scanner input = new Scanner(System.in);

        System.out.print("RollerCoaster name: ");
        String name = input.nextLine();

        System.out.print("Cycle capacity: ");
        int cycleCap = input.nextInt();

        System.out.print("Height: ");
        double height = input.nextDouble();

        System.out.print("Speed: ");
        double speed = input.nextDouble();

        System.out.print("Length: ");
        double length = input.nextDouble();

        // Consumes the leftover newline after numeric input
        input.nextLine();

        return new RollerCoaster(name, cycleCap, height, speed, length);
    }

    /**
     * Creates a DarkRide object using user input.
     *
     * @return the newly created DarkRide
     */
    public static DarkRide createDarkRide() {
        Scanner input = new Scanner(System.in);

        System.out.print("DarkRide name: ");
        String name = input.nextLine();

        System.out.print("Cycle capacity: ");
        int cycleCap = input.nextInt();

        System.out.print("Length: ");
        double length = input.nextDouble();

        // Consumes the leftover newline after numeric input
        input.nextLine();

        return new DarkRide(name, cycleCap, length);
    }

    /**
     * Creates a FlatRide object using user input.
     *
     * @return the newly created FlatRide
     */
    public static FlatRide createFlatRide() {
        Scanner input = new Scanner(System.in);

        System.out.print("FlatRide name: ");
        String name = input.nextLine();

        System.out.print("Cycle capacity: ");
        int cycleCap = input.nextInt();

        // Consumes the leftover newline after numeric input
        input.nextLine();

        return new FlatRide(name, cycleCap);
    }

    /**
     * Creates a FoodStall object using user input.
     *
     * @return the newly created FoodStall
     */
    public static FoodStall createFoodStall() {
        Scanner input = new Scanner(System.in);

        System.out.print("FoodStall name: ");
        String name = input.nextLine();

        return new FoodStall(name);
    }

    /**
     * Creates a DrinkStall object using user input.
     *
     * @return the newly created DrinkStall
     */
    public static DrinkStall createDrinkStall() {
        Scanner input = new Scanner(System.in);

        System.out.print("DrinkStall name: ");
        String name = input.nextLine();

        return new DrinkStall(name);
    }

    /**
     * Creates a SouvenirStore object using user input.
     *
     * @return the newly created SouvenirStore
     */
    public static SouvenirStore createSouvenirStore() {
        Scanner input = new Scanner(System.in);

        System.out.print("SouvenirStore name: ");
        String name = input.nextLine();

        return new SouvenirStore(name);
    }

    /**
     * Creates a Restroom object using user input.
     *
     * @return the newly created Restroom
     */
    public static Restroom createRestroom() {
        Scanner input = new Scanner(System.in);

        System.out.print("Restroom name/location: ");
        String name = input.nextLine();

        return new Restroom(name);
    }

// ==================== GUEST MANAGEMENT ====================

    /**
     * Displays the guest management menu.
     */
    public void guestMenu() {
        while (true) {
            System.out.println("\n===== Guest Management =====");
            System.out.println("1. Add Guest");
            System.out.println("2. Remove Guest");
            System.out.println("3. View Guests");
            System.out.println("4. Change Guest Name");
            System.out.println("5. Back");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    add(createGuest());
                    break;

                case 2:
                case 4: {
                    if (guests.isEmpty()) {
                        System.out.println("There are no guests.");
                        break;
                    }

                    for (Guest guest : guests) {
                        System.out.println(guest.getId() + ". " + guest.getName());
                    }

                    System.out.print("Enter guest ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    boolean found = false;

                    for (Guest guest : guests) {
                        if (guest.getId() == id) {
                            found = true;

                            if (choice == 2) {
                                remove(guest);
                                System.out.println("Guest removed.");
                            } else {
                                System.out.print("Enter new name: ");
                                guest.changeName(input.nextLine());
                                System.out.println("Guest name changed.");
                            }
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Guest not found.");
                    }
                    break;
                }

                case 3:
                    for (Guest guest : guests) {
                        System.out.println(guest.getId() + ". " + guest.getName());
                    }
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }


// ==================== RIDE MANAGEMENT ====================

    /**
     * Displays the ride management menu.
     */
    public void rideMenu() {
        while (true) {
            System.out.println("\n===== Ride Management =====");
            System.out.println("1. Add Roller Coaster");
            System.out.println("2. Add Dark Ride");
            System.out.println("3. Add Flat Ride");
            System.out.println("4. Remove Ride");
            System.out.println("5. Add Guest to Ride Line");
            System.out.println("6. Remove Guest from Ride Line");
            System.out.println("7. Cycle Ride");
            System.out.println("8. Calculate Wait");
            System.out.println("9. View Rides");
            System.out.println("10. Back");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addRollerCoaster(createRollerCoaster());
                    break;

                case 2:
                    addDarkRide(createDarkRide());
                    break;

                case 3:
                    addFlatRide(createFlatRide());
                    break;

                case 4:
                case 5:
                case 6:
                case 7:
                case 8: {
                    if (rides.isEmpty()) {
                        System.out.println("There are no rides.");
                        break;
                    }

                    for (int i = 0; i < rides.size(); i++) {
                        System.out.println((i + 1) + ". " + rides.get(i).getName());
                    }

                    System.out.print("Select a ride: ");
                    int selection = input.nextInt();
                    input.nextLine();

                    if (selection < 1 || selection > rides.size()) {
                        System.out.println("Invalid selection.");
                        break;
                    }

                    Ridable ride = rides.get(selection - 1);

                    switch (choice) {
                        case 4:
                            rides.remove(ride);
                            System.out.println("Ride removed.");
                            break;

                        case 5: {
                            if (guests.isEmpty()) {
                                System.out.println("There are no guests.");
                                break;
                            }

                            for (Guest guest : guests) {
                                System.out.println(guest.getId() + ". " + guest.getName());
                            }

                            System.out.print("Enter guest ID: ");
                            int id = input.nextInt();
                            input.nextLine();

                            boolean found = false;

                            for (Guest guest : guests) {
                                if (guest.getId() == id) {
                                    ride.addGuestLine(guest);
                                    System.out.println("Guest added to line.");
                                    found = true;
                                    break;
                                }
                            }

                            if (!found) {
                                System.out.println("Guest not found.");
                            }
                            break;
                        }

                        case 6: {
                            Guest removed = ride.removeGuestLine();

                            if (removed != null) {
                                System.out.println(removed.getName() + " removed from line.");
                            } else {
                                System.out.println("The line is empty.");
                            }
                            break;
                        }

                        case 7: {
                            ArrayList<Guest> riders = ride.cycle();
                            System.out.println("Ride cycled with " + riders.size() + " guest(s).");
                            break;
                        }

                        case 8:
                            ride.calculateWaits();
                            break;
                    }
                    break;
                }

                case 9:
                    for (Ridable ride : rides) {
                        System.out.println("- " + ride.getName());
                    }
                    break;

                case 10:
                    return;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }


// ==================== PURCHASABLE MANAGEMENT ====================

    /**
     * Displays the purchasable management menu.
     */
    public void purchasableMenu() {
        while (true) {
            System.out.println("\n===== Purchasable Management =====");
            System.out.println("1. Add Food Stall");
            System.out.println("2. Add Drink Stall");
            System.out.println("3. Add Souvenir Store");
            System.out.println("4. Remove Purchasable");
            System.out.println("5. Add Guest to Line");
            System.out.println("6. Serve Next Guest");
            System.out.println("7. View Purchasables");
            System.out.println("8. Back");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addFoodStall(createFoodStall());
                    break;

                case 2:
                    addDrinkStall(createDrinkStall());
                    break;

                case 3:
                    addSouvenirStore(createSouvenirStore());
                    break;

                case 4:
                case 5:
                case 6: {
                    if (stalls.isEmpty()) {
                        System.out.println("There are no purchasables.");
                        break;
                    }

                    for (int i = 0; i < stalls.size(); i++) {
                        System.out.println((i + 1) + ". " + stalls.get(i).getName());
                    }

                    System.out.print("Select a purchasable: ");
                    int selection = input.nextInt();
                    input.nextLine();

                    if (selection < 1 || selection > stalls.size()) {
                        System.out.println("Invalid selection.");
                        break;
                    }

                    Purchasable stall = stalls.get(selection - 1);

                    if (choice == 4) {
                        stalls.remove(stall);
                        System.out.println("Purchasable removed.");
                    } else if (choice == 5) {
                        if (guests.isEmpty()) {
                            System.out.println("There are no guests.");
                            break;
                        }

                        for (Guest guest : guests) {
                            System.out.println(guest.getId() + ". " + guest.getName());
                        }

                        System.out.print("Enter guest ID: ");
                        int id = input.nextInt();
                        input.nextLine();

                        boolean found = false;

                        for (Guest guest : guests) {
                            if (guest.getId() == id) {
                                stall.addGuestLine(guest);
                                System.out.println("Guest added to line.");
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Guest not found.");
                        }
                    } else {
                        Guest served = stall.serveGuest();

                        if (served != null) {
                            System.out.println(served.getName() + " has been served.");
                        } else {
                            System.out.println("The line is empty.");
                        }
                    }
                    break;
                }

                case 7:
                    for (Purchasable stall : stalls) {
                        System.out.println("- " + stall.getName());
                    }
                    break;

                case 8:
                    return;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }


// ==================== RESTROOM MANAGEMENT ====================

    /**
     * Displays the restroom management menu.
     */
    public void restroomMenu() {
        while (true) {
            System.out.println("\n===== Restroom Management =====");
            System.out.println("1. Add Restroom");
            System.out.println("2. Remove Restroom");
            System.out.println("3. Add Guest to Line");
            System.out.println("4. Process Next Guest");
            System.out.println("5. View Restrooms");
            System.out.println("6. Back");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addRestroom(createRestroom());
                    break;

                case 2:
                case 3:
                case 4: {
                    if (restrooms.isEmpty()) {
                        System.out.println("There are no restrooms.");
                        break;
                    }

                    for (int i = 0; i < restrooms.size(); i++) {
                        System.out.println((i + 1) + ". " + restrooms.get(i).getName());
                    }

                    System.out.print("Select a restroom: ");
                    int selection = input.nextInt();
                    input.nextLine();

                    if (selection < 1 || selection > restrooms.size()) {
                        System.out.println("Invalid selection.");
                        break;
                    }

                    Restroom restroom = restrooms.get(selection - 1);

                    if (choice == 2) {
                        restrooms.remove(restroom);
                        System.out.println("Restroom removed.");
                    } else if (choice == 3) {
                        if (guests.isEmpty()) {
                            System.out.println("There are no guests.");
                            break;
                        }

                        for (Guest guest : guests) {
                            System.out.println(guest.getId() + ". " + guest.getName());
                        }

                        System.out.print("Enter guest ID: ");
                        int id = input.nextInt();
                        input.nextLine();

                        boolean found = false;

                        for (Guest guest : guests) {
                            if (guest.getId() == id) {
                                restroom.addGuestLine(guest);
                                System.out.println("Guest added to line.");
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Guest not found.");
                        }
                    } else {
                        Guest finished = restroom.useRestroom();

                        if (finished != null) {
                            System.out.println(finished.getName() + " finished.");
                        } else {
                            System.out.println("The line is empty.");
                        }
                    }
                    break;
                }

                case 5:
                    for (Restroom restroom : restrooms) {
                        System.out.println("- " + restroom.getName());
                    }
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }


// ==================== PARK INFORMATION ====================

    /**
     * Displays information about the park.
     */
    public void infoMenu() {
        while (true) {
            System.out.println("\n===== Park Information =====");
            System.out.println("1. View Guests");
            System.out.println("2. View Rides");
            System.out.println("3. View Purchasables");
            System.out.println("4. View Restrooms");
            System.out.println("5. Back");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    for (Guest guest : guests) {
                        System.out.println(guest.getId() + ". " + guest.getName());
                    }
                    break;

                case 2:
                    for (Ridable ride : rides) {
                        System.out.println("- " + ride.getName());
                    }
                    break;

                case 3:
                    for (Purchasable stall : stalls) {
                        System.out.println("- " + stall.getName());
                    }
                    break;

                case 4:
                    for (Restroom restroom : restrooms) {
                        System.out.println("- " + restroom.getName());
                    }
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }


    /**
     * Main method that runs the theme park management system.
     * Creates a Park object and repeatedly displays the main menu
     * until the user chooses to exit.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        // Creates the park
        Park park = new Park("My Theme Park");

        // Repeats the main menu until the user exits
        while (true) {

            System.out.println("\n===== " + park.name + " =====");
            System.out.println("1. Guest Management");
            System.out.println("2. Ride Management");
            System.out.println("3. Purchasable Management");
            System.out.println("4. Restroom Management");
            System.out.println("5. Park Information");
            System.out.println("6. Exit");

            System.out.print("Choose an option: ");
            int choice = input.nextInt();
            input.nextLine(); // Consumes leftover newline

            // Directs the user to the selected menu
            switch (choice) {

                case 1:
                    park.guestMenu();
                    break;

                case 2:
                    park.rideMenu();
                    break;

                case 3:
                    park.purchasableMenu();
                    break;

                case 4:
                    park.restroomMenu();
                    break;

                case 5:
                    park.infoMenu();
                    break;

                case 6:
                    System.out.println("Exiting park management...");
                    return;

                default:
                    System.out.println("Invalid selection. Try again.");
            }
        }
    }
}
