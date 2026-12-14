import java.util.*
public class Park{
    private ArrayList<Guest> guests;
    public Park(){
    }
    public void add(Guest guest){
        guests.add(guest);
    }
    public static void main(String[] args){
        Park parkdron = new Park();
        for(int i=0; i<1000; i++){
            Guest tempGuest=new Guest();
            parkdron.add(tempGuest);
            System.out.println(tempGuest.getId())
        }
    }
}
