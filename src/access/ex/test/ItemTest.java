package access.ex.test;

public class ItemTest {
    private String name;
    private int price;
    private int quantity;

    public ItemTest(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getTotalPrice() {
        return price * quantity;
    }
}
