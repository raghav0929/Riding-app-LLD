package RidingAppLLD_V1;

public  class Vehicle {

	private String numberPlate;
	private String type;
	
	public Vehicle(String numberPlate, String type) {
		super();
		this.numberPlate = numberPlate;
		this.type = type;
	}

	public String getNumberPlate() {
		return numberPlate;
	}

	public void setNumberPlate(String numberPlate) {
		this.numberPlate = numberPlate;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
	
}
