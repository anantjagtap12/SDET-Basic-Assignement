
package com.assignment.oop;

public class Account {

    protected double balance;
    protected double interestRate = 0.05;

    public Account(double balance){
        this.balance = balance;
    }

    public void calculateInterest(){
        double interest = balance * interestRate;
        balance += interest;
    }

    public void displayBalance(){
        System.out.println("Balance: " + balance);
    }
}
