package oop1.ex;

public class AccountTest {
    int balance;

    void dsposit(int amount) {
        balance += amount;
    }
    void withdraw(int amount) {
        if(balance < amount) {
            System.out.println("Insufficient Balance");
        }else{
            balance -= amount;
        }

    }
}
