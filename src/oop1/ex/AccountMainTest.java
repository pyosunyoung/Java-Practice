package oop1.ex;

public class AccountMainTest {
    public static void main(String[] args) {
        AccountTest test = new AccountTest();
        test.dsposit(10000);
        test.withdraw(9000);
        test.withdraw(2000);
        System.out.println("잔고:" + test.balance);
    }
}
