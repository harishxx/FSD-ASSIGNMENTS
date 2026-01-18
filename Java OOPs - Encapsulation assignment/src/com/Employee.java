package com;

public class Employee {
	private int empId;
	private double salary;
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public void setSalary(double salary) {
		if(salary>0) {
			this.salary = salary;
		}else {
			this.salary=0;
		}
	}
	public void displaySalary() {
		System.out.println("Salary : "+this.salary);
	}
}
