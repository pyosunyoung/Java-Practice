package ref;

public class NullMain2 {
    public static void main(String[] args) {
        Data data = null;
        data.value = 10; //NullPointerException 예외 발생 <=여기서 예외 발생 밑에코드 실행 x
        System.out.println("data = " + data.value);
        //참조값이 없는곳에 접근하려고 할 때 NullPointerException 발생
    }
}
