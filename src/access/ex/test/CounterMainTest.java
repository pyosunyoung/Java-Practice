package access.ex.test;

public class CounterMainTest {
    public static void main(String[] args) {
        MaxCounterTest counter = new MaxCounterTest(3);
        counter.increment();
        counter.increment();
        counter.increment();
        counter.increment();
        int count = counter.getCount();
        System.out.println(count);
    }
}
