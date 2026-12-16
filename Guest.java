public class Guest{
    private String name;
    private int id;
    private static int totalID = 1;
    private double money;
    public Guest(String name){
        this.name=name;
        id=totalID;
        totalID++;
    }
    public Guest(){
        this("no name provided");
    }
    public String getName(){
        return name;
    }
    public void changeName(String newName){
        if(newName==null){
            System.out.println("no name provided");
        }
        else{
            name=newName;
            System.out.println("name changed to: "+name);
        }

    }
    public int getId(){
        return id;
    }


}
