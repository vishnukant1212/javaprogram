
package com.has_a;

public class LandlinePhone extends Phone {

	private boolean callerId;
    private int extension;
    private String connectionType;
    
	public LandlinePhone(String simName, double battery, boolean callerId, int extension, String connectionType) {
		super(simName, battery);
		this.callerId = callerId;
		this.extension = extension;
		this.connectionType = connectionType;
	}

	public LandlinePhone() {
		super();
		// TODO Auto-generated constructor stub
	}

	public boolean isCallerId() {
		return callerId;
	}

	public void setCallerId(boolean callerId) {
		this.callerId = callerId;
	}

	public int getExtension() {
		return extension;
	}

	public void setExtension(int extension) {
		this.extension = extension;
	}

	public String getConnectionType() {
		return connectionType;
	}

	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}
	public void acceptLandLinePhoneDEtails() {

	    acceptPhoneDetails();

	    System.out.println("Land-Line Phone Caller-Id -:");
	    setCallerId(scanner.nextBoolean());

	    System.out.println("Land-Line Phone Extension -:");
	    setExtension(scanner.nextInt());

	    scanner.nextLine();

	    System.out.println("Land-Line Phone Connection Type:");
	    setConnectionType(scanner.nextLine());
	}
	@Override
	public String toString() {
		return super.toString()+ " LandLinePhone [callerId=" + callerId + ", extension=" + extension + ", connectionType="
				+ connectionType + "]";
	}

}

