package com.has_a;

public class Laptop {
	private String Os;
	private int kiran;
	public Laptop(String os, int kiran) {
		super();
		Os = os;
		this.kiran = kiran;
	}
	public Laptop() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getOs() {
		return Os;
	}
	public void setOs(String os) {
		Os = os;
	}
	public int getKiran() {
		return kiran;
	}
	public void setKiran(int kiran) {
		this.kiran = kiran;
	}
	@Override
	public String toString() {
		return "Laptop [Os=" + Os + ", kiran=" + kiran + "]";
	}
	
	

}
