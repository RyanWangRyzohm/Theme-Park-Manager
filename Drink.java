public class Drink implements Holdable {
    private String name;
    private int price;

    public Drink(String name, int price) {
        this.name = name;
        this.price = price;
    }
    public void changeName(String target, String name) {
        if(this.name != null && this.name.equals(target)) {
            this.name = name;
    }
    public int changePrice(String name, int price) {
        if (this.name != null && this.name.equals(name)) {
            this.price = price;
        }
        return this.price;
    }

    public String getName() {
      return name;
}
