package construct;

public class MemberThis {
    String nameField;

    void initMember(String nameParameter) {
        nameField = nameParameter;
    }
} //스코프상 nameField에 스코프에 해당 스코프가 없으니 위 스코프로 올라가서 nameField멤버 변수를 사용할 수 있기됨 이런 경우는 this생략 가능
// 하지만 코드 스타일상 멤버변수에 접근할 때 this를 붙이는 것이 가독성에 좋을것? 하지만 지역 변수 색상을 구분해줘서 안해줘도 될듯
// 이름이 중복일 경우에만 this를 붙여주면 될 것