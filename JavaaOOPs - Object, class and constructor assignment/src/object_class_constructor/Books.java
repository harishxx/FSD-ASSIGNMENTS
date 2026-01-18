package object_class_constructor;

public class Books {
		int id;
		String title;
		double price;
		public Books() {
			id = 1;
			title="Java Bascis";
			price =290;
		}
		 public Books(int id, String title, double price) {
				super();
				this.id = id;
				this.title = title;
				this.price = price;
			}
		    void displayDetails(){
		        System.out.println("ID="+id);
		        System.out.println("Title="+title);
		        System.out.println("Price="+price);
		    }

}
