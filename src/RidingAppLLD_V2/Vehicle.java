package RidingAppLLD_V2;

abstract class Vehicle {

	protected String numberPlate;

	public Vehicle(String numberPlate) {
		super();
		this.numberPlate = numberPlate;
	}
	
	public abstract double getFarePerKm();
}
