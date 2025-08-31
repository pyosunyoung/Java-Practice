package extends1.super2;

public class ClassB extends ClassA {

    public ClassB(int a) {
        this(a, 0); //기본 생성자 생략 가능
        //예외로 super대신 this를 사용할 수 있지만 언젠간 super를 호출해야함.
        //this()는 내 생성자를 호출하는 것이기 때문에 밑에 매개변수 2개짜리를 호출
        //나말고 다른애를 호출해줘. 이런느낌. super는 반드시 호출해야함!!
        System.out.println("ClassB 생성자 a=" + a);
    }

    public ClassB(int a, int b) {
        super(); //기본 생성자 생략 가능 => ClassA 생성자가 실행됨
        //현재 classA에 매개변수가 없기때문에 기본생성자임 매개변수 있는 생성자면 생략x
        System.out.println("ClassB 생성자 a=" + a + " b=" + b);
    }
}
