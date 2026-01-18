package object_class_constructor;

public class StudentAdmission {
	String type;

    StudentAdmission(){
        this.type="General Admission";
    }

    StudentAdmission(String t){
        this.type=t;
    }

    void display(){
        System.out.println(this.type);
    }

}
