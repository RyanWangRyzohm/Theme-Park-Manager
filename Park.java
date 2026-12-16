import java.util.*;
public class Park{
    private String name;
    private ArrayList<Guest> guests;
    private ArrayList<Ridable> rides;
    private ArrayList<Purchasable> stalls;
    private ArrayList<Restroom> restrooms; // Optional if Restroom isn't Purchasable

    public Park(String name) {
        this.name=name;
        guests = new ArrayList<>();
        rides = new ArrayList<>();
        stalls = new ArrayList<>();
        restrooms = new ArrayList<>();
    }
    public Park(){
        this("no name given");
    }

    // --- Guest Management ---
    public void add(Guest guest) {
        if (guest != null) {
            guests.add(guest);
        }
    }

    public void remove(Guest guest) {
        if (guest != null) {
            guests.remove(guest);
        }
    }
    // --- RollerCoaster Methods ---
    public void addRollerCoaster(RollerCoaster rollerCoaster) {
        if (rollerCoaster != null) {
            rides.add(rollerCoaster);
        }
    }

    public void removeRollerCoaster(RollerCoaster rollerCoaster) {
        if (rollerCoaster != null) {
            rides.remove(rollerCoaster);
        }
    }

    // --- DarkRide Methods ---
    public void addDarkRide(DarkRide darkRide) {
        if (darkRide != null) {
            rides.add(darkRide);
        }
    }

    public void removeDarkRide(DarkRide darkRide) {
        if (darkRide != null) {
            rides.remove(darkRide);
        }
    }

    // --- FlatRide Methods ---
    public void addFlatRide(FlatRide flatRide) {
        if (flatRide != null) {
            rides.add(flatRide);
        }
    }

    public void removeFlatRide(FlatRide flatRide) {
        if (flatRide != null) {
            rides.remove(flatRide);
        }
    }
    // --- Stalls & Restrooms ---
    public void addFoodStall(FoodStall foodStall) {
        if (foodStall != null) {
            stalls.add(foodStall);
        }
    }

    public void removeFoodStall(FoodStall foodStall) {
        if (foodStall != null) {
            stalls.remove(foodStall);
        }
    }

    public void addDrinkStall(DrinkStall drinkStall) {
        if (drinkStall != null) {
            stalls.add(drinkStall);
        }
    }

    public void removeDrinkStall(DrinkStall drinkStall) {
        if (drinkStall != null) {
            stalls.remove(drinkStall);
        }
    }

    public void addSouvenirStore(SouvenirStore store) {
        if (store != null) {
            stalls.add(store);
        }
    }

    public void removeSouvenirStore(SouvenirStore store) {
        if (store != null) {
            stalls.remove(store);
        }
    }

    public void addRestroom(Restroom restroom) {
        if (restroom != null) {
            restrooms.add(restroom);
        }
    }

    public void removeRestroom(Restroom restroom) {
        if (restroom != null) {
            restrooms.remove(restroom);
        }
    }
    // Instatiation helpers
    public static Guest createGuest() {
        Scanner input = new Scanner(System.in);
        System.out.print("Guest name: ");
        String name = input.nextLine();
        return new Guest(name);
    }
    // instantiates rollercoaster using scanner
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
        input.nextLine();

        return new RollerCoaster(name, cycleCap, height, speed, length);
    }
    // instantiates dark ride using scanner
    public static DarkRide createDarkRide() {
        Scanner input = new Scanner(System.in);
        System.out.print("DarkRide name: ");
        String name = input.nextLine();
        System.out.print("Cycle capacity: ");
        int cycleCap = input.nextInt();
        System.out.print("Length: ");
        double length = input.nextDouble();
        input.nextLine();

        return new DarkRide(name, cycleCap, length);
    }
    // instantiates flat ride using scanner
    public static FlatRide createFlatRide() {
        Scanner input = new Scanner(System.in);
        System.out.print("FlatRide name: ");
        String name = input.nextLine();
        System.out.print("Cycle capacity: ");
        int cycleCap = input.nextInt();
        input.nextLine();

        return new FlatRide(name, cycleCap);
    }

    public static FoodStall createFoodStall() {
        Scanner input = new Scanner(System.in);
        System.out.print("FoodStall name: ");
        String name = input.nextLine();

        return new FoodStall(name);
    }

    public static DrinkStall createDrinkStall() {
        Scanner input = new Scanner(System.in);
        System.out.print("DrinkStall name: ");
        String name = input.nextLine();

        return new DrinkStall(name);
    }

    public static SouvenirStore createSouvenirStore() {
        Scanner input = new Scanner(System.in);
        System.out.print("SouvenirStore name: ");
        String name = input.nextLine();

        return new SouvenirStore(name);
    }

    public static Restroom createRestroom() {
        Scanner input = new Scanner(System.in);
        System.out.print("Restroom name/location: ");
        String name = input.nextLine();

        return new Restroom(name);
    }

    public static void main(String[] args){

    }
}
