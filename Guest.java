public class Guest{
    private String name;
    private int id;
    private static int totalID = 1;
    private double money;
    public Guest(String name, double money){
        this.name=name;
        this.money=money;
        id=totalID;
        totalID++;
    }
    public Guest(String name){
        this.name=name;
        money= (double) Math.round((Math.random() * 1000 * 100)) /100;
        id=totalID;
        totalID++;
    }
    public Guest(){
        this("no name provided");
    }
    public double getMoney(){
        return money;
    }
    public void changeMoney(double addedMoney){
        money+=addedMoney;
    }
    public String getName(){
        return name;
    }
    public void changeName(String newName){
        if(newName==null){
            System.out.println("no name provided")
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
