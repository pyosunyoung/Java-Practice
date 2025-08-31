package memory;

public class JavaMemoryMain1 {

    public static void main(String[] args) {
        System.out.println("main start");
        method1(10);
        System.out.println("main end");
    }

    static void method1(int m1) {
        System.out.println("method1 start");
        int cal = m1 * 2;
        method2(cal);
        System.out.println("method1 end");
    }

    static void method2(int m2) {
        System.out.println("method2 start");
        System.out.println("method2 end");
    } //main을 먼저 실행했을 떄 가장 나중에 main이 마무리됨 즉 스택구조임
     //그리고 가장 늦게 들어온 method2가 가장 먼저 나감 즉 스택구조
    //이것이 스택 프레임, 메서드를 호출하면 스택 프레임에 메서드가 계속 쌓임
}
