package com;

public class Person {
	String name;
	int age;
	
	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
}
 class Student extends Person{
	int roll;

	public Student(String name, int age, int roll) {
		super(name, age);
		this.roll = roll;
	}
	void display(){
        System.out.println("Name="+this.name);
        System.out.println("Age="+this.age);
        System.out.println("RollNo="+this.roll);
    }
}
