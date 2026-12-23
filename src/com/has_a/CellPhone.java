package com.has_a;

public class CellPhone extends Phone {

	private String operatingSystem;
	private int ram ;
	private int storage;
	private int camera;
	
	public CellPhone() {
		super();
	}

	public CellPhone(String simName, double battery, String operatingSystem, int ram, int storage, int camera) {
		super(simName, battery);
		this.operatingSystem = operatingSystem;
		this.ram = ram;
		this.storage = storage;
		this.camera = camera;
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
	public void acceptCellPhoneDetails() {

	    acceptPhoneDetails();

	    scanner.nextLine(); // Consume leftover newline

	    System.out.println("Cellphone Operating System -:");
	    setOperatingSystem(scanner.nextLine());

	    System.out.println("Cellphone Ram -:");
	    setRam(scanner.nextInt());

	    System.out.println("Cellphone Storage -:");
	    setStorage(scanner.nextInt());

	    System.out.println("Cellphone Camera -:");
	    setCamera(scanner.nextInt());
	}

	@Override
	public String toString() {
		return super.toString()+" CellPhone [operatingSystem=" + operatingSystem + ", ram=" + ram + ", storage=" + storage + ", camera="
				+ camera + "]";
	}
	
	
}
	

