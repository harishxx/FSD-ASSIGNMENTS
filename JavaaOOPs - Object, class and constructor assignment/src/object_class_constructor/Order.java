package object_class_constructor;

public class Order {
	int orderId;
    String customerName;
    double amount;
    double tax;

    Order(){
        this.orderId=0;
        this.customerName="Guest";
        this.amount=0;
        this.tax=0;
    }

    Order(int i,String c,double a){
        this.orderId=i;
        this.customerName=c;
        this.amount=a;
        this.tax=this.amount*0.18;
    }

    void display(){
        System.out.println("OrderId="+this.orderId);
        System.out.println("Customer="+this.customerName);
        System.out.println("Amount="+this.amount);
        System.out.println("Tax="+this.tax);
    }
}
