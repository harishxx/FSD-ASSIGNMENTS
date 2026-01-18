package com;

public class Bank {
	    int getInterestRate(){
	        return 0;
	    }
	}

	class SBI extends Bank
	{
	    int getInterestRate(){
	    	System.out.println("SBI Bank");
	        return 7;
	    }
	}

	class HDFC extends Bank
	{
	    int getInterestRate(){
	    	System.out.println("HDFC Bank");
	        return 8;
	    }
	}
