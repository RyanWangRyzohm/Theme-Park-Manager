import java.util.LinkedList;
import java.util.Queue;

public class DrinkStall implements Purchasable { 
  private Queue<Guest> line;
  private double price;
  
  public DrinkStall() {
    this.line = new LinkedList<>();
  }

  public void DrinkStallLine(Name name, Guest guest) {
    Guest newGuest = new Guest(name, guest);
    line.add(newGuest);
  }

  public int calculateOrderPrice(int amount) {
        return amount * this.price;
  }

  public Guest serveGuest() {
    return line.poll();
  }

  public void addGuestLine(Guest guest) {
    if(name.removeGuest(guest)) {
      line.add(guest);
  }


}
