package object_class_constructor;

public class User {
	String email, password;

	public User(String email, String password) {
		super();
		this.email = email;
		this.password = password;
	}

	public User(String email) {
		super();
		this.email = email;
	}
	void displayDetails(){
        System.out.println("email ="+email);
        System.out.println("password ="+password);
    }
}
