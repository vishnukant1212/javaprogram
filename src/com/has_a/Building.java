package com.has_a;

public class Building {
	private Bricks bricks;
	private Lift lift;
	public Building(Bricks bricks, Lift lift) {
		super();
		this.bricks = bricks;
		this.lift = lift;
	}
	public Building() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Bricks getBricks() {
		return bricks;
	}
	public void setBricks(Bricks bricks) {
		this.bricks = bricks;
	}
	public Lift getLift() {
		return lift;
	}
	public void setLift(Lift lift) {
		this.lift = lift;
	}
	@Override
	public String toString() {
		return "Building [bricks=" + bricks + ", lift=" + lift + "]";
	}
	
	

	
	
	
	
	

}
