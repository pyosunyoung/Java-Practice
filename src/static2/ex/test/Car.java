package static2.ex.test;

public class Car {
    private String name;
    private static int carCount;

     public Car(String name) {
        System.out.println("차량 구입, 이름:" + name);
        this.name = name;
        carCount++;

    }

    public static void getShowTotalCaRrs(){
        System.out.println("구매한 차량의 수:" + carCount);
    }//애초에 static변수만 이 메서드에서 사용하니 static으로 ㄱㄱ
}
