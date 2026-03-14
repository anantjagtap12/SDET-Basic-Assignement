
package com.assignment.oop;

public class CurrentAccount extends Account{

    public CurrentAccount(double balance){
        super(balance);
        interestRate = 0.03;
    }

    @Override
    public void calculateInterest(){
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Current Interest: " + interest);
    }
}
