package static2.ex.test;

public class CarMain {
    public static void main(String[] args) {
        Car car1 = new Car("K3");
        Car car2 = new Car("G80");
        Car car3 = new Car("Model Y");

        Car.getShowTotalCaRrs(); //클래스로 바로 접근하기떄문에 static으로 접근
    }
}
