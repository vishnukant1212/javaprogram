package com.has_a;

public class Bricks {
	private String bricksname;

	public Bricks(String bricksname) {
		super();
		this.bricksname = bricksname;
	}

	public String getBricksname() {
		return bricksname;
	}

	public void setBricksname(String bricksname) {
		this.bricksname = bricksname;
	}

	@Override
	public String toString() {
		return "Bricks [bricksname=" + bricksname + "]";
	}
	
	

}
