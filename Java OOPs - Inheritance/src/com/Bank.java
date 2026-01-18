package com;

public class Bank {
	int interestRate;

    Bank(int r){
        this.interestRate=r;
    }
}
 class SavingAccount extends Bank
{
    SavingAccount(int r){
        super(r);
    }
    void calculateInterest(int amount){
        int interest=amount*this.interestRate/100;
        System.out.println("Interest="+interest);
    }
}