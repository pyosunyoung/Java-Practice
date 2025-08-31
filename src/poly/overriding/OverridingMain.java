package poly.overriding;

public class OverridingMain {

    public static void main(String[] args) {
        //자식 변수가 자식 인스턴스 참조
        Child child = new Child();
        System.out.println("Child -> Child");
        System.out.println("value = " + child.value); // child
        child.method(); // child.method

        //부모 변수가 부모 인스턴스 참조
        Parent parent = new Parent();
        System.out.println("Parent -> Parent");
        System.out.println("value = " + parent.value); // parent
        parent.method(); // parent.method

        //부모 변수가 자식 인스턴스 참조(다형적 참조)
        Parent poly = new Child();
        System.out.println("Parent -> Child");
        System.out.println("value = " + poly.value); //변수는 오버라이딩X //parent!!
        poly.method(); //메서드 오버라이딩! // child.method!!

        //poly변수는 parent타입임. 그래서 parent로 가서 value를 찾음
        //근데 method같은 경우는 우선 parent로 가 근데 어? method()가 오버라이딩 되어있네?
        //그러면 오버라이딩 메서드가 우선권을 가지기 때문에 자식 method()가 호출이 됨.
    }
}
