import java.util.LinkedList;
import java.util.Queue;

 public class FoodStall implements Purchasable { 
   private Queue<Guest> line;
   private double price;

 public FoodStall() { 
   this.line = new LinkedList<>();
  
   }
  
 public void FoodStallLine(Name name, Guest guest) {
    Guest newGuest  = new Guest(name, guest);
    line.add(newGuest);
   }

   public int calculateOrderPrice(int amount) {
      return amount * this.price;
   }
   
   public Guest serveGust() {
       return line.poll();
   }

   public void addGuestLine(Guest guest) {
       if(name.removeGuest(guest)) {
            line.add(guest);
       }

   }
   
}
