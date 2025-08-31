package oop1.ex;

public class RectangleOopMainTest {
    public static void main(String[] args) {
        RectangleTest rect = new RectangleTest();
        rect.height = 8;
        rect.width = 8;
        rect.calculateArea();
        rect.calculatePerimeter();
        rect.isSquare();
    }
}
