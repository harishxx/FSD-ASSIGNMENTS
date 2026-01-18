package object_class_constructor;
public class Employee {
	 int empid;
	 String empName;
	 double salary;
	 
	Employee() {
		 empid=1;
		 empName="Jhon";
		 salary=34000;
	}
	
	  void displayDetails(){
	        System.out.println("id = "+empid);
	        System.out.println("Name = "+empName);
	        System.out.println("Salary = "+salary);
	    }
}
