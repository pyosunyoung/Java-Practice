package ref;

public class MethodChange2 {

    public static void main(String[] args) {
        Data dataA = new Data();
        dataA.value = 10;
        System.out.println("메서드 호출 전: dataA.value = " + dataA.value);
        System.out.println("dataA=" + dataA);
        changeReference(dataA);
        System.out.println("메서드 호출 후: dataA.value = " + dataA.value);
    }

    static void changeReference(Data dataX) {
        System.out.println("dataX=" + dataX);
        dataX.value = 20; // dataX에는 dataA와 동일한 참조값이 들어가서 바뀜 값이
    } //즉 자바에서 매개변수는 항상 값에 의해 전달됨, 근데 실제 값이냐, 참조값이냐에 따라 동작이 달라짐

    //참조형
    //메서드로 참조형 데이터를 전달하면, 참조값이 복사되어 전달된다. 이 경우, 메서드 내부에서 매개변수(파
    //라미터)로 전달된 객체의 멤버 변수를 변경하면, 호출자의 객체도 변경된다.
}
