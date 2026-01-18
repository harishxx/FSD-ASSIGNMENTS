package com;

public class Notification {
	 void send(){
	        System.out.println("Sending Notification");
	    }
	}

	class EmailNotification extends Notification
	{
	    void send(){
	        System.out.println("Sending Email Notification");
	    }
	}

	class SMSNotification extends Notification
	{
	    void send(){
	        System.out.println("Sending SMS Notification");
	    }
	}
