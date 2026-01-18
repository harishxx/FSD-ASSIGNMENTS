package object_class_constructor;

public class Person {
	 String name;
	    int age;

	    Person(String n){
	        this.name=n;
	        this.age=0;
	    }

	    Person(String n,int a){
	        this(n);
	        this.age=a;
	    }

	    void display(){
	        System.out.println("Name="+this.name);
	        System.out.println("Age="+this.age);
	    }
}
