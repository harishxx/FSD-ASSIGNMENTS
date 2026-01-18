package object_class_constructor;

public class Product {
	 int productId;
	 String productName;
	 double price;
	public Product(int productId, String productName, double price) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	}
	void displayDetails(){
        System.out.println("ProductId ="+productId);
        System.out.println("productName ="+productName);
        System.out.println("Price ="+price);
    }
}
