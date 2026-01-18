package com;

public class A7_AgeValidation
{
    static void checkAge(int age) throws Exception{
        if(age<18){
            throw new Exception("Age not eligible");
        }
    }

    public static void main(String[] args) {
        try{
            checkAge(16);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
