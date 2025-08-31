package static2;

//import static static2.DecoData.staticCall; // 이것을 통해서 클래스명을 생략하고도 작성할 수 있음
//import static static2.DecoData.*; // 모든 스태틱 메서드들의 클래스명을 생략하고 작성

public class DecoDataMain {

    public static void main(String[] args) { //main 메서드도 스태틱이기 떄문에 따로 객체를 생성하지 않아도 사용가능한것
        System.out.println("1. 정적 호출");   //그래서 메인에서 메서드를 만들 떄 꼭 static을 붙인 것 static을 static만 호출가능하니
        DecoData.staticCall();

        System.out.println("2. 인스턴스 호출1");
        DecoData data1 = new DecoData();
        data1.instanceCall();

        System.out.println("3. 인스턴스 호출2");
        DecoData data2 = new DecoData();
        data2.instanceCall();

        //추가
        //인스턴스를 통한 접근
        DecoData data3 = new DecoData();
        data3.staticCall();

        //클래스를 통한 접근
        DecoData.staticCall();
    }
}
