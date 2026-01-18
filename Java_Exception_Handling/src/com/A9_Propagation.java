package com;

public class A9_Propagation
{
    static void demo() throws ArithmeticException{
        int a=10/0;
    }

    public static void main(String[] args) {
        try{
            demo();
        }catch(Exception e){
            System.out.println("Exception propagated to main");
        }
    }
}
