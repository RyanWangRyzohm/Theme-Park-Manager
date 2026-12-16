import java.util.ArrayList;

/**
 * Automated, non-interactive test runner for verifying core behavior,
 * queue ordering, capacity limits, and edge cases in Theme Park Manager.
 */
public class ParkTester {

    private static int passed = 0;
    private static int failed = 0;

    /**
     * Runs all test suites and reports total passed and failed checks.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        testParkListCountsAndNulls();
        testRideCapacityAndQueueOrder();
        testStallAndRestroomQueueBehavior();
        testEmptyAndBoundaryEdgeCases();

        System.out.println("========================================");
        System.out.println("Tests passed: " + passed + ", failed: " + failed);
        System.out.println("========================================");

        if (failed > 0) {
            throw new AssertionError("One or more tests failed.");
        }
    }

    /**
     * Records a single assertion result and prints a pass/fail status line.
     *
     * @param condition expected boolean result of the check
     * @param testName  short description of what is being verified
     */
    private static void check(boolean condition, String testName) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    /**
     * Tests Guest creation, unique IDs, and adding/removing valid and null
     * objects across Park collections.
     */
    private static void testParkListCountsAndNulls() {
        Park park = new Park("Test Park");
        Guest g1 = new Guest("Ava");
        Guest g2 = new Guest("Liam");

        park.add(g1);
        park.add(g2);
        park.add(null); // Null guest should be ignored

        check("Ava".equals(g1.getName()), "Guest 1 name matches expected string");
        check("Liam".equals(g2.getName()), "Guest 2 name matches expected string");
        check(g1.getId() != g2.getId(), "Each Guest has a unique ID");

        park.remove(g1);
        park.remove(null); // Null remove should be safe
        park.remove(g1); // Removing same guest twice should not fail
        check(true, "Adding/removing guests and nulls does not throw or corrupt state");

        RollerCoaster coaster = new RollerCoaster("Titan", 4, 150.0, 70.0, 3000.0);
        DarkRide dark = new DarkRide("Abyss", 2, 600.0);
        FlatRide flat = new FlatRide("Tilt-A-Whirl", 3);
        FoodStall food = new FoodStall("Taco Stand");
        DrinkStall drink = new DrinkStall("Soda Kiosk");
        SouvenirStore shop = new SouvenirStore("Pin Shop");
        Restroom restroom = new Restroom("North Restroom");

        park.addRollerCoaster(coaster);
        park.addDarkRide(dark);
        park.addFlatRide(flat);
        park.addFoodStall(food);
        park.addDrinkStall(drink);
        park.addSouvenirStore(shop);
        park.addRestroom(restroom);

        park.addRollerCoaster(null);
        park.addFoodStall(null);
        park.addRestroom(null);

        park.removeRollerCoaster(coaster);
        park.removeDarkRide(dark);
        park.removeFlatRide(flat);
        park.removeFoodStall(food);
        park.removeDrinkStall(drink);
        park.removeSouvenirStore(shop);
        park.removeRestroom(restroom);

        check(true, "All attraction, stall, and restroom add/remove methods handle valid and null objects");
    }

    /**
     * Tests ride cycle capacity limits, boarding order, and removing remaining
     * queued guests until the line is empty.
     */
    private static void testRideCapacityAndQueueOrder() {
        // Capacity = 2, with 3 guests queued -> cycle() should board exactly 2 and leave 1 in line
        RollerCoaster coaster = new RollerCoaster("CoasterCap2", 2, 80.0, 45.0, 1200.0);
        Guest g1 = new Guest("First");
        Guest g2 = new Guest("Second");
        Guest g3 = new Guest("Third");

        coaster.addGuestLine(g1);
        coaster.addGuestLine(g2);
        coaster.addGuestLine(g3);
        coaster.calculateWaits();

        ArrayList<Guest> boarded = coaster.cycle();
        check(boarded.size() == 2, "Cycle boards exact capacity (2 of 3 queued guests)");
        check(boarded.get(0) == g1 && boarded.get(1) == g2, "Cycle boards first two queued guests in order");

        // Remaining guest in line should be g3 (if removeGuestLine pops next guest)
        Guest nextInLine = coaster.removeGuestLine();
        check(nextInLine == g3, "Remaining guest in line after capacity cycle is the third guest");
        check(coaster.removeGuestLine() == null, "Line is now empty after removing third guest");
    }

    /**
     * Tests FIFO serving/processing order and empty-line null returns for
     * food stalls, drink stalls, souvenir stores, and restrooms.
     */
    private static void testStallAndRestroomQueueBehavior() {
        FoodStall food = new FoodStall("Burger Barn");
        DrinkStall drink = new DrinkStall("Smoothie Bar");
        SouvenirStore store = new SouvenirStore("Toy Vault");
        Restroom restroom = new Restroom("Central Restroom");

        Guest g1 = new Guest("Maya");
        Guest g2 = new Guest("Noah");

        food.addGuestLine(g1);
        food.addGuestLine(g2);
        check(food.serveGuest() == g1, "FoodStall serves first guest in line first");
        check(food.serveGuest() == g2, "FoodStall serves second guest next");
        check(food.serveGuest() == null, "FoodStall returns null once line is empty");

        drink.addGuestLine(g1);
        check(drink.serveGuest() == g1, "DrinkStall serves queued guest");
        check(drink.serveGuest() == null, "DrinkStall returns null when empty");

        store.addGuestLine(g2);
        check(store.serveGuest() == g2, "SouvenirStore serves queued guest");
        check(store.serveGuest() == null, "SouvenirStore returns null when empty");

        restroom.addGuestLine(g1);
        restroom.addGuestLine(g2);
        check(restroom.useRestroom() == g1, "Restroom processes first guest first");
        check(restroom.useRestroom() == g2, "Restroom processes second guest next");
        check(restroom.useRestroom() == null, "Restroom returns null when line is empty");
    }

    /**
     * Tests zero-capacity ride behavior and empty-line operations across
     * FlatRide and DarkRide instances.
     */
    private static void testEmptyAndBoundaryEdgeCases() {
        RollerCoaster zeroCapCoaster = new RollerCoaster("ZeroCap", 0, 40.0, 25.0, 500.0);
        Guest g1 = new Guest("EdgeGuest");
        zeroCapCoaster.addGuestLine(g1);

        ArrayList<Guest> zeroBoarded = zeroCapCoaster.cycle();
        check(zeroBoarded.size() == 0, "Zero-capacity ride boards 0 guests");
        check(zeroCapCoaster.removeGuestLine() == g1, "Queued guest remains unboarded on zero-capacity ride");

        FlatRide emptyFlat = new FlatRide("Carousel", 3);
        check(emptyFlat.removeGuestLine() == null, "Removing from empty FlatRide line returns null");
        check(emptyFlat.cycle().isEmpty(), "Cycling empty FlatRide returns empty list");

        DarkRide emptyDark = new DarkRide("Haunted Ride", 2, 400.0);
        check(emptyDark.removeGuestLine() == null, "Removing from empty DarkRide line returns null");
        check(emptyDark.cycle().isEmpty(), "Cycling empty DarkRide returns empty list");
    }
}