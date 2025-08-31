package static1;

public class DataCountMain1 {

    public static void main(String[] args) {
        Data1 data1 = new Data1("A");  //생성자를 따로 각각 만들어서 각각 새로운 인스턴스를 생성시킴
        System.out.println("A count=" + data1.count);//즉 멤버 변수 count값은 인스턴스끼리 공유 x
        //그래서 생성될 때 마다 각 멤버 변수를 공유할 수 있게 설정해야함
        Data1 data2 = new Data1("B");
        System.out.println("B count=" + data2.count);

        Data1 data3 = new Data1("C");
        System.out.println("C count=" + data3.count);
    }
}
