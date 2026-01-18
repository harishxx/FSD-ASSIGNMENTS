package object_class_constructor;

public class Mobile {
	String brand;	
	int ram, storage;
	double price;
	
	Mobile(String b){
        brand=b;
        ram=4;
        storage=64;
        price=15000;
    }

    Mobile(String b,int r,int s){
        brand=b;
        ram=r;
        storage=s;
        price=20000;
    }

    Mobile(String b,int r,int s,int p){
        brand=b;
        ram=r;
        storage=s;
        price=p;
    }
    void display(){
        System.out.println("Brand="+brand);
        System.out.println("RAM="+ram+"GB");
        System.out.println("Storage="+storage+"GB");
        System.out.println("Price="+price);
		 System.out.println("---------------------");

    }
	
	
}
