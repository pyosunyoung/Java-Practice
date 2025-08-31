package static1;

public class DataCountMain3 {

    public static void main(String[] args) {
        Data3 data1 = new Data3("A");
        System.out.println("A count=" + Data3.count); //static시 클래스에 직접 접근해야함, data1.count가 아님

        Data3 data2 = new Data3("B");
        System.out.println("B count=" + Data3.count);

        Data3 data3 = new Data3("C");
        System.out.println("C count=" + Data3.count);

        //추가
        //인스턴스를 통한 접근
        Data3 data4 = new Data3("D");
        System.out.println(data4.count); //인스턴스에 접근했더니 count가 힙영역에 없네? => 메서드 영역 이렇게 가는거임, 권장x
        //코드를 읽을 때 마치 인스턴스에 접근하는 것처럼 보이니 안 좋음

        //클래스를 통한 접근
        System.out.println(Data3.count); //여기는 바로 static이 있는 메서드 영역으로 감.
    }
}
