package construct;

public class MemberConstruct {
    String name;
    int age;
    int grade;

    //추가 오버로딩 느낌
    MemberConstruct(String name, int age) {
        this(name, age, 50); //변경
    }
    //this()는 해당 삽입된 값에 밑에 생성자를 호출해서 생성자 내부에서 자신의 생성자을 호출할 수 있음
    // MemberConstruct(String name, int age) -> MemberConstruct(String name, int age,
    //int grade)
    //this()는 생성자 코드의 첫줄에만 작성가능함.
    MemberConstruct(String name, int age, int grade) {
        System.out.println("생성자 호출 name=" + name + ",age=" + age + ",grade=" + grade);
        this.name = name;
        this.age = age;
        this.grade = grade;
    }//이것이 생성자, 반환 타입이 없고, 클래스 이름과 같아야한다.
    //생성하자 마자 위 코드를 호출하는 것 개꿀
}
