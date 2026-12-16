import java.util.ArrayDeque;
import java.util.Queue;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Represents a dark ride which contains a rider queue
 */
public class DarkRide implements Ridable{
    private String name;
    private int cycleCap;
    private double length;
    private Queue<Guest> queue;

    /**
     * instantiates a dark ride
     * @param name the name of the ride
     * @param cycleCap how many riders per cycle
     * @param length track length
     */
    public DarkRide(String name, int cycleCap, double length){
        this.name=name;
        this.cycleCap=cycleCap;
        this.length=length;
        queue=new ArrayDeque<>();
    }
    public DarkRide(String name, int cycleCap){
        this(name, cycleCap, 0);
    }
    public DarkRide(String name){
        this(name, 0, 0);
    }
    public DarkRide(){
        this("no name given", 0, 0);
    }

    /**
     * Adds guest to line unless null
     * @param guest     the guest added to the line
     */
    @Override
    public void addGuestLine(Guest guest){
        if(guest!=null){
            queue.offer(guest);
            System.out.println("guest added to the queue of "+name);
        }
        else{
            System.out.println("guest offered does not exist");
        }
    }

    /**
     * Removes a guest from the line
     * @return      the removed guest
     */
    @Override
    public Guest removeGuestLine(){
        if(!queue.isEmpty()){
            Guest tempGuest = queue.poll();
            System.out.println("guest removed from the queue of "+name);
            return tempGuest;
        }
        else{
            System.out.println("queue is empty, no guest to remove");
            return null;
        }



    }

    /**
     * Removes a ride cycle worth of guests if queue has more guests than capacity or all leftover guests from the queue if insufficient
     * @return      the arraylist of removed guests
     */
    @Override
    public ArrayList<Guest> cycle(){
        ArrayList<Guest> removedGuests = new ArrayList<>();
        if(cycleCap>0){
            if(cycleCap<=queue.size()){
                for(int i=0; i<cycleCap; i++){
                    removedGuests.add(removeGuestLine());
                }
                System.out.println("Cycled full train: "+cycleCap+" riders");
            }
            else if(!queue.isEmpty()){
                int remainingGuests = queue.size();
                for(int i=0; i<remainingGuests; i++){
                    removedGuests.add(removeGuestLine());
                }
                System.out.println("Cycled partially full train: "+remainingGuests+" riders");
            }
            else{
                System.out.println("Not cycled: empty queue");
            }
        }
        else{
            System.out.println("Not cycled: invalid cycle capacity");
        }


        return removedGuests;
    }

    /**
     * Calculates the wait time of a line in cycle count
     */
    @Override
    public void calculateWaits(){
        double waitTime=0;
        if(cycleCap>0){
            waitTime = ((double)queue.size()/cycleCap);
            System.out.println("Estimated wait time in cycles: "+waitTime);
        }
        else{
            System.out.println("Cycle capacity invalid");
            Scanner input = new Scanner(System.in);
            System.out.println("Enter cycle capacity to use: ");
            int tempCycleCap=input.nextInt();
            input.nextLine();
            if(tempCycleCap>0){
                waitTime = ((double)queue.size()/tempCycleCap);
                System.out.println("Estimated wait time in cycles: "+waitTime);
                System.out.println("Would you like to set the wait time to the new time? (y/n): ");
                String ans = input.nextLine();
                if(ans.equalsIgnoreCase("y")){
                    cycleCap=tempCycleCap;
                }
            }
            else{
                System.out.println("Invalid cycle capacity entered");
            }


        }

    }

    /**
     * returns the name of the ride
     * @return      the name of the ride
     */
    public String getName(){
        return name;
    }

    /**
     * returns the per-cycle capacity of the ride
     * @return      the cycle cap of the ride
     */
    public int getCycleCap(){
        return cycleCap;
    }

    /**
     * returns the length of the ride
     * @return      the length of the ride
     */
    public double getLength(){
        return length;
    }

}
