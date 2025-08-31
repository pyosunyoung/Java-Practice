package oop1.ex;

public class RectangleTest {
    int width;
    int height;

    void calculateArea(){
        System.out.println("넓이: " + width * height);
    }

    void calculatePerimeter(){
        System.out.println("둘레 길이: " + 2 * (width + height));
    }

    void isSquare(){
        System.out.println("정사각형 여부: " + (width == height));
    }




//    int area = calculateArea(width, height);
//        System.out.println("넓이: " + area);
//
//    int perimeter = calculatePerimeter(width, height);
//        System.out.println("둘레 길이: " + perimeter);
//
//    boolean square = isSquare(width, height);
//        System.out.println("정사각형 여부: " + square);
//
//
//    static int calculateArea(int width, int height) {
//        return width * height;
//    }
//
//    static int calculatePerimeter(int width, int height) {
//        return 2 * (width + height);
//    }
//
//    static boolean isSquare(int width, int height) {
//        return width == height;
//    }
}
