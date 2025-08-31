package extends1.super2;

public class ClassC extends ClassB {

    public ClassC() {
        super(10, 20);
        System.out.println("ClassC 생성자");
        //기본 생성자가 아니기 떄문에 즉 생성자가 ClassB에 정의가 되어있음 이럴떈
        //super생략할 수 없음.
    }
}
