import java.util.ArrayDeque;
import java.util.Queue;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Represents a rollercoaster that lines riders in a queue
 */
public class RollerCoaster implements Ridable{
    private String name;
    private int cycleCap;
    private double height;
    private double speed;
    private double length;
    private Queue<Guest> queue;

    /**
     * instantiates a rollercoaster object
     * @param name name of the coaster
     * @param cycleCap riders cycled per run
     * @param height max height of ride
     * @param speed top speed of ride
     * @param length length of ride track
     */
    public RollerCoaster(String name, int cycleCap, double height, double speed, double length){
        this.name=name;
        this.cycleCap=cycleCap;
        this.height=height;
        this.speed=speed;
        this.length=length;
        queue=new ArrayDeque<>();
    }
    public RollerCoaster(String name, int cycleCap, double height, double speed){
        this(name, cycleCap, height, speed, 0);
    }
    public RollerCoaster(String name, int cycleCap, double height){
        this(name, cycleCap, height, 0, 0);
    }
    public RollerCoaster(String name, int cycleCap){
        this(name, cycleCap, 0, 0, 0);
    }
    public RollerCoaster(String name){
        this(name, 0, 0, 0, 0);
    }
    public RollerCoaster(){
        this("no name given", 0, 0, 0, 0);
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
    public String getName(){
        return name;
    }
    public int getCycleCap(){
        return cycleCap;
    }
    public double getHeight(){
        return height;
    }
    public double getSpeed(){
        return speed;
    }
    public double getLength(){
        return length;
    }

}
