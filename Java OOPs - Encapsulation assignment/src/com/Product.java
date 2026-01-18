package com;

public class Product {
	private double price;
	
	public void setPrice(double price) {
		if(price>=100 && 100000<=price) {
			this.price=price;
		}else {
			this.price=0;

		}
	}
	public double getPrice() {
		return this.price;
	}

}
