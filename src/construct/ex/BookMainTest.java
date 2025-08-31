package construct.ex;

public class BookMainTest {
    public static void main(String[] args) {
        BookTest book1 = new BookTest();
        book1.displayInfo();
        BookTest book2 = new BookTest("Hello Java", "Seo");
        book2.displayInfo();
        BookTest book3 = new BookTest("Hello Java", "Seo", 700);
        book3.displayInfo();


    }
}
