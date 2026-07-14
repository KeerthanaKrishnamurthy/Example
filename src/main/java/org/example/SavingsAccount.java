package org.example;

public class SavingsAccount extends Account{

    @Override
    public void deposit(double amount) {
        super.deposit(amount);
    }

    public double interestCalc(double balance, double interestPercent){
        return balance + (balance * interestPercent/100);

    }
}
