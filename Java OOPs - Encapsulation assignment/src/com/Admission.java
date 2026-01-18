package com;

public class Admission
{
private int marks;
private String grade;

public void setMarks(int m){
    this.marks=m;
    if(this.marks>=80){
        this.grade="A";
    }else if(this.marks>=60){
        this.grade="B";
    }else{
        this.grade="C";
    }
}

public void display(){
    System.out.println("Grade="+this.grade);
}
}
