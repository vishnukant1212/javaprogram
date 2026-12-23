package com.has_a;

public class Login {
	
	private String userName;
	private int pass;
	public Login(String userName, int pass) {
		super();
		this.userName = userName;
		this.pass = pass;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public int getPass() {
		return pass;
	}
	public void setPass(int pass) {
		this.pass = pass;
	}
	
	@Override
	public String toString() {
		return "Login [userName=" + userName + ", pass=" + pass + "]";
	}
	
	
	

}
