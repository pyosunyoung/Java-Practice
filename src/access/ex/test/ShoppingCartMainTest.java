package access.ex.test;

public class ShoppingCartMainTest {
    public static void main(String[] args) {
        ShoppingCartTest shoppingCart = new ShoppingCartTest();

        ItemTest item1 = new ItemTest("마늘", 2000, 2);
        ItemTest item2 = new ItemTest("상추", 3000, 4);

        shoppingCart.addItem(item1);
        shoppingCart.addItem(item2);

        shoppingCart.displayItems();
    }
}
