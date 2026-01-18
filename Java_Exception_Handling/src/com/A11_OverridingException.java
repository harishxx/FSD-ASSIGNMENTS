package com;

import java.io.*;

class Parent
{
    void show() throws IOException{
        throw new IOException();
    }
}

class Child extends Parent
{
    void show() throws IOException{
        System.out.println("Child method");
    }
}

public class A11_OverridingException
{
    public static void main(String[] args) {
        try{
            Parent p=new Child();
            p.show();
        }catch(Exception e){
            System.out.println("Exception handled");
        }
    }
}

