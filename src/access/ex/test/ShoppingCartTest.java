package access.ex.test;

public class ShoppingCartTest {
    private ItemTest[] items = new ItemTest[10];
    private int itemCount;

    public void addItem(ItemTest item) {
        if(itemCount >= items.length) {
            System.out.println("장바구니가 가득 찼습니다.");
            return;
        }
        items[itemCount] = item;
        itemCount++;
    }


    public void displayItems() {
        System.out.println("장바구니 상품 출력");
        for (int i = 0; i < itemCount; i++) {

            System.out.println("상품명" + items[i].getName() + "가격: " + items[i].getTotalPrice());
        }
        System.out.println("최종상품가격"+calculateTotalPrice());
    }

    private int calculateTotalPrice() {
        int totalPrice = 0;
        for (int i = 0; i < itemCount; i++) {
            totalPrice += items[i].getTotalPrice();

        }
        return totalPrice;

    }
}
