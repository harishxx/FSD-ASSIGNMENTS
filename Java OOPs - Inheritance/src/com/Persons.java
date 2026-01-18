package com;

public class Persons {
    String name;

    Persons(String n){
        this.name=n;
    }
 }

class Students extends Persons
{
    int rollNo;

    Students(String n,int r){
        super(n);
        this.rollNo=r;
    }

    void display(){
        System.out.println("Name="+this.name);
        System.out.println("RollNo="+this.rollNo);
    }
}
