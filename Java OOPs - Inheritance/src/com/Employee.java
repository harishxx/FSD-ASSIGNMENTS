package com;

public class Employee {
  double salary;
  Employee(double salary){
	  this.salary=salary;
  }
}
class Manager extends Employee{
	double bonus;
	Manager(double s,double b){
		super(s);
		this.bonus=b;
	}
	 void totalSalary(){
	        double total=this.salary+this.bonus;
	        System.out.println("Total Salary="+total);
	    }
}
