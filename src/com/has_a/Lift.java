package com.has_a;

public class Lift {
	private double liftcapacity;

	public Lift(double liftcapacity) {
		super();
		this.liftcapacity = liftcapacity;
	}

	public Lift() {
		super();
		// TODO Auto-generated constructor stub
	}

	public double getLiftcapacity() {
		return liftcapacity;
	}

	public void setLiftcapacity(double liftcapacity) {
		this.liftcapacity = liftcapacity;
	}

	@Override
	public String toString() {
		return "Lift [liftcapacity=" + liftcapacity + "]";
	}
	
	

}
