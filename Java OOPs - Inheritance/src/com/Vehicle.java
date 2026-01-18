package com;

public class Vehicle {
	int speed;

	public Vehicle(int speed) {
		this.speed = speed;
	}
}
	class Car extends Vehicle
	{
	    String brand;

	    Car(int s,String b){
	    	super(s);
	        this.brand=b;
	    }
	    void display(){
	        System.out.println("Speed="+this.speed);
	        System.out.println("Brand="+this.brand);
	    }
	}
	  
