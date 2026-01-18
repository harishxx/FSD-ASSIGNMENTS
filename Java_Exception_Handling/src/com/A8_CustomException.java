package com;

class InvalidBalanceException extends Exception
{
    InvalidBalanceException(String msg){
        super(msg);
    }
}

public class A8_CustomException
{
    public static void main(String[] args) {
        try{
            int balance=500;
            if(balance<1000){
                throw new InvalidBalanceException("Insufficient balance");
            }
        }catch(InvalidBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}
