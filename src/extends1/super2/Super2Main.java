package extends1.super2;

public class Super2Main {

    public static void main(String[] args) {
        //ClassC classC = new ClassC(); => classA => classB => classC가 실행됨
        //제일 하단 자식을 생성해도 최상위 부모에서 초기화가 이루어지며 실행됨.
        //ClssC가 먼저 호출되는것은 맞음.
        ClassB classB = new ClassB(100);
//        ClassA 생성자
//        ClassB 생성자 a=100 b=0
//        ClassB 생성자 a=100
    }
}
