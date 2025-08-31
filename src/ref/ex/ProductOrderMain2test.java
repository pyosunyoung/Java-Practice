package ref.ex;

public class ProductOrderMain2test {
    public static void main(String[] args) {
        ProductOrder[] Orders = new ProductOrder[4];
        Orders[0] = createOrder("두부", 2000, 2);
        Orders[1] = createOrder("김치", 5000, 1);
        Orders[2] = createOrder("콜라", 1500, 2);

        printOrder(Orders);
        int totalAmount = getTotalPrice(Orders);
        System.out.println("총 결제 금액: " + totalAmount);
    }

    static ProductOrder createOrder(String productName, int price, int quantity) {
        ProductOrder productOrders = new ProductOrder();
        productOrders.productName = productName;
        productOrders.price = price;
        productOrders.quantity = quantity;
        return productOrders;
    }
    static void printOrder(ProductOrder[] orders) {
        for (ProductOrder order : orders) {
            System.out.println("상품명: " + order.productName + "가격: " + order.price + "수량" + order.quantity);
        }

    }
    static int getTotalPrice(ProductOrder[] orders) {
        int totalPrice = 0;
        for (ProductOrder order : orders) {
            totalPrice += order.price * order.quantity;

        }
        return totalPrice;
    }
}
