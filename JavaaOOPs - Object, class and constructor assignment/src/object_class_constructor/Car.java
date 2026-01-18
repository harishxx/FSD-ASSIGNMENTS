package object_class_constructor;

public class Car {
	String brand;
	String model;
	double price;
	Car(String brand, String model, double price) {
		super();
		this.brand = brand;
		this.model = model;
		this.price = price;
	}
	 void displayDetails(){
	        System.out.println("Brand="+brand);
	        System.out.println("Model="+model);
	        System.out.println("Price="+price);
	    }
}
	