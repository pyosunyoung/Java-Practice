package construct.ex;

public class BookTest {
    String title;
    String author;
    int page;

    BookTest() {
        this("", "", 0);
    }
    BookTest(String title, String author, int page) {
        this.title = title;
        this.author = author;
        this.page = page;
    }
    BookTest(String title, String author) {
        this(title, author, 50);
    }
    void displayInfo(){
        System.out.println("Title: " + title + "\nAuthor: " + author + "\nPage: " + page);
    }
}
