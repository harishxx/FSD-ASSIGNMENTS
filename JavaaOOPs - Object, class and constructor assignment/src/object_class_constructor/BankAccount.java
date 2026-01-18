package object_class_constructor;

public class BankAccount {
	int accountNumber;
    String holderName;
    int balance;

    BankAccount(int a,String h,int b){
        accountNumber=a;
        holderName=h;
        balance=b;
    }
    void showAccount(){
        System.out.println("AccountNumber="+accountNumber);
        System.out.println("HolderName="+holderName);
        System.out.println("Balance="+balance);
    }

}
