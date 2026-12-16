public class Drink implements Holdable {
    private String name;
    private double price;

    public Drink(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void changeName(String name) {
        if (this.name != null) {
            this.name = name;
        }
    }

    public void changePrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }
    public double getPrice(){
        return price;
    }
}