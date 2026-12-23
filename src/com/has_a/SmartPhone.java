package com.has_a;

public class SmartPhone extends Phone {
	private String operatingSystem;
    private int ram;
    private int storage;
    private int camera;
    
	public SmartPhone(String simName, double battery, String operatingSystem, int ram, int storage, int camera) {
		super(simName, battery);
		this.operatingSystem = operatingSystem;
		this.ram = ram;
		this.storage = storage;
		this.camera = camera;
	}

	public SmartPhone() {
		super();
	}

	public String getOperatingSystem() {
		return operatingSystem;
	}

	public void setOperatingSystem(String operatingSystem) {
		this.operatingSystem = operatingSystem;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

	public int getStorage() {
		return storage;
	}

	public void setStorage(int storage) {
		this.storage = storage;
	}

	public int getCamera() {
		return camera;
	}

	public void setCamera(int camera) {
		this.camera = camera;
	}
	public void acceptSmartPhoneDetails() {

	    acceptPhoneDetails();

	    scanner.nextLine();

	    System.out.println("SmartPhone Operating System -:");
	    setOperatingSystem(scanner.nextLine());

	    System.out.println("SmartPhone Ram -:");
	    setRam(scanner.nextInt());

	    System.out.println("SmartPhone Storage -:");
	    setStorage(scanner.nextInt());

	    System.out.println("SmartPhone Camera -:");
	    setCamera(scanner.nextInt());
	}

	@Override
	public String toString() {
		return super.toString()+ " SmartPhone [operatingSystem=" + operatingSystem + ", ram=" + ram + ", storage=" + storage
				+ ", camera=" + camera + "]";
	}
		
}


