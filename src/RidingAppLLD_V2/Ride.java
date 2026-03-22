package RidingAppLLD_V2;

 enum RideStatus{
	SCHEDULED,ONGOING,COMPLETED;
}
public class Ride {

	private Driver driver;
	private Passenger passenger;
	private double distance;
	private double fare;
	private FareStrategy fareStrategy;
	private RideStatus status;
	public Ride(Driver driver, Passenger passenger, double distance, FareStrategy fareStrategy) {
		super();
		this.driver = driver;
		this.passenger = passenger;
		this.distance = distance;
		this.fareStrategy = fareStrategy;
		this.status=RideStatus.SCHEDULED;
	}
	
	public void calcFare()
	{
		this.fare= fareStrategy.calcfare(driver.getVehicle(), distance);
	}
	
	public void updateStatus(RideStatus status) {
		this.status=status;
		notifyUsers(status);
	}

	private void notifyUsers(RideStatus status) {
		passenger.notify("Your Ride is "+status);
		driver.notify("Ride Status "+status);
		
	}
	
	public double getFare()
	{
		return this.fare;
	}
}
