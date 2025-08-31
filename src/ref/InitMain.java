package ref;

public class InitMain {
    public static void main(String[] args) {
        InitData data = new InitData();
        System.out.println("value1 = " + data.value1); //0 멤버변수 자동 초기화
        System.out.println("value2 = " + data.value2); // 수동 지정
    } //지역변수는 수동 초기화 해야함
}
