package com;

public class A4_MultipleCatch
{
    public static void main(String[] args) {
        try{
            int[] a=new int[2];
            System.out.println(a[5]/0);
        }catch(ArithmeticException e){
            System.out.println("Arithmetic Exception occurred");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Exception occurred");
        }
    }
}

