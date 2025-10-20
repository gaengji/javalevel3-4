package oop.ex;

public class AccountMain {
    public static void main(String[] args) {
        Account account = new Account();

        account.deposit(10000);
        account.widthraw(9000);
        account.widthraw(2000);
        System.out.println("잔고 :" + account.balance);
    }
}
