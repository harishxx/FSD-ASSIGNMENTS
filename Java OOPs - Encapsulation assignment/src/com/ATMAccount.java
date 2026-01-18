package com;

public class ATMAccount
{
    private int pin;
    private int balance;

    public void setPin(int p){
        if(p>=1000 && p<=9999){
            this.pin=p;
        }else{
            this.pin=0;
        }
    }

    public void setBalance(int b){
        this.balance=b;
    }

    public void withdraw(int amt){
        if(amt<=this.balance){
            this.balance=this.balance-amt;
            System.out.println("Balance="+this.balance);
        }else{
            System.out.println("Insufficient Balance");
        }
    }
}
