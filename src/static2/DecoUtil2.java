package static2;

public class DecoUtil2 {

    public static String deco(String str) {
        String result = "*" + str + "*";
        return result;
    } //static을 붙여버림 바로 메서드 영역에서 호출 가능 인스턴스 생성할 필요가 없음
}
