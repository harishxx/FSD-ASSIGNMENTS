package object_class_constructor;

public class LibraryBook {
	   int bookId;
	    String title;
	    String author;
	    boolean available;

	    LibraryBook(int i,String t,String a){
	        this.bookId=i;
	        this.title=t;
	        this.author=a;
	    }
	    boolean isAvailable(){
	    	if(this.bookId==1 && this.title.equals("Java") && this.author.equals("James")){
	            return true;
	        }else{
	            return false;
	        }
	    }

}
