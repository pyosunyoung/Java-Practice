package construct;

public class MemberInit {
    String name;
    int age;
    int grade;

    //MemberInit(){} 이렇게 매개변수가 없다면 자동으로 자바가 생성해줌
    //추가
    void initMember(String name, int age, int grade) {
        this.name = name; // 이 this는 나의 인스턴스의 name을 가리킴, this는 자기자신의 인스턴스 참조를 뜻함
        this.age = age;
        this.grade = grade;

    }
    //그냥 name이라고 하면 위 매개변수 값 name이 우선순위를 가짐
    //그래서 name = name; 하면 스코프에 가까운 매개변수에 접근됨 위 멤버변수에 접근하지 않고, 그래서 멤버변수값 변경 x
    //그래서 멤버변수에 접근하려면 this를 붙여준것, x001.name = name; 이런 느낌
}
