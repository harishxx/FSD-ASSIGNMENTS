package com;

public class A10_ReThrow
{
    static void demo() throws Exception{
        try{
            int a=10/0;
        }catch(Exception e){
            System.out.println("Logging exception");
            throw e;
        }
    }

    public static void main(String[] args) {
        try{
            demo();
        }catch(Exception e){
            System.out.println("Exception handled again");
        }
    }
}
