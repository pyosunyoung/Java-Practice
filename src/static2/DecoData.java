package static2;

public class DecoData {

    private int instanceValue;
    private static int staticValue;
    //static은 static을 호출할 수 있다.붕어빵 틀 즉 메서드 영역에 같이 있기 때문
    //하지만 붕어빵 틀에 없는 즉 static이 안붙은 곳엔 접근할 수 없음.
    public static void staticCall() {
        //instanceValue++; //인스턴스 변수 접근, compile error
        //instanceMethod(); //인스턴스 메서드 접근, compile error

        staticValue++; //정적 변수 접근
        staticMethod(); //정적 메서드 접근
    }
    //인스턴스에서는 둘다 접근가능, 인스턴스, 정적 메서드 영역까지
    public void instanceCall() {
        instanceValue++; //인스턴스 변수 접근
        instanceMethod(); //인스턴스 메서드 접근

        staticValue++; //정적 변수 접근
        staticMethod(); //정적 메서드 접근
    }


    private void instanceMethod() {
        System.out.println("instanceValue=" + instanceValue);
    }

    private static void staticMethod() {
        System.out.println("staticValue=" + staticValue);
    }
}
