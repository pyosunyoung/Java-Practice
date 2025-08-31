package static2;

public class DecoUtil1 {

    public String deco(String str) {
        String result = "*" + str + "*";
        return result;
    }
}
//인스턴스가 필요한 이유는 멤버 변수 등을 사용하는 목적이 큰데,
// 이 메서드는 사용하는 인스턴스 변수도 없고 단순히 기능만 제공함
// static을 붙여서 정적 메서드를 만들어보자 decoutil2로 ㄱㄱ