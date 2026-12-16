public class Souvenir implements Holdable{
    private String name;
    private int price;

    public Souvenir(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public void changeName(String name) {
        if (this.name != null) {
            this.name = name;
        }
    }

    public void changePrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }
}
