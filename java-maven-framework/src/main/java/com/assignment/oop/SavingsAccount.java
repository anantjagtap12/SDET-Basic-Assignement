
package com.assignment.oop;

public class SavingsAccount extends Account{

    public SavingsAccount(double balance){
        super(balance);
        interestRate = 0.07;
    }

    @Override
    public void calculateInterest(){
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Savings Interest: " + interest);
    }
}
