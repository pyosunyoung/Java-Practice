package access.ex.test;

public class MaxCounterTest {
    private int count;
    private int max;

    public MaxCounterTest(int max) { // 다른 패키지에서 호출 가능하게
        this.max = max;
    }

    public void increment() {
        if(count < max){
            count++;
        }else{
            System.out.println("최대값을 초과할 수 없습니다.");
        }
    }

    public int getCount() {
        return count;
    }

}
