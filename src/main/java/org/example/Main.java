package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Account account = new Account();
        SavingsAccount savingsAccount = new SavingsAccount();
        System.out.println(account.getAccountNum());
        System.out.println(savingsAccount.interestCalc(500, 10.5));
        CheckingAccount checkingAccount = new CheckingAccount();
        System.out.println(checkingAccount.getAccountNum());
        System.out.println(checkingAccount.getBalance());
    }
}