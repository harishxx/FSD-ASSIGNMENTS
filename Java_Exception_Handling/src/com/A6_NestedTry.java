package com;

public class A6_NestedTry
{
    public static void main(String[] args) {
        try{
            try{
                int a=10/0;
            }catch(ArithmeticException e){
                System.out.println("Inner Arithmetic Exception");
            }
        }catch(Exception e){
            System.out.println("Outer Exception");
        }
    }
}
