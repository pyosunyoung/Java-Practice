package oop1;

public class ValueData {
    int value;

    void add() {
        value++;
        System.out.println("숫자 증가 value=" + value);
    }
    //여기서 add 메서드에는 static 키워드를 사용하지 않음
    // 메서드는 객체를 생성해야 호출할 수 있음
    // static이 붙으면 객체를 생성하지 않고도 메서드를 사용할 수 있음
    // 즉 static이 안 붙으면 객체를 꼭 생성해야 호출할 수 있다는 뜻인듯?
}
