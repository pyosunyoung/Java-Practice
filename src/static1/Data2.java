package static1;

public class Data2 {
    public String name;

    public Data2(String name, Counter counter) {
        this.name = name;
        counter.count++; //매개변수 counter을 받아서 생성할 떄 마다 공유된 변수를 증가시킬 수 있게됨
    }   //근데 한계가 이 데이터2의 개수를 count해야하는데 바깥쪽에서 외부에서 counter를 별도로 만들어서 가져와서 하는 것이 살짝 불편함
}       //그래서 이 데이터2안에서 공용변수를 만들 수 없을까? => 그것이 static으로 해결할 수 있음
