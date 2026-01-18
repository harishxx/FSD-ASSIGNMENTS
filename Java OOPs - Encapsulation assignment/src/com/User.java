package com;

public class User {
		private String email;
		private String password;
		
		public void setPassword(String password) {
			char ch[]=password.toCharArray();
			if(ch.length>=8) {
				this.password=password;
			}else {
				System.out.println("Please enter atleast 8 character");
			}
		}
		public String getPassword() {
			return password;
		}
}
