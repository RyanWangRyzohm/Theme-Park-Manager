import java.util.ArrayList;
public interface Ridable{
    void addGuestLine(Guest guest);
    Guest removeGuestLine();
    ArrayList<Guest> cycle();
    void calculateWaits();
    String getName();
}
