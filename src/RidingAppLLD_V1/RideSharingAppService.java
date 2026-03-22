package RidingAppLLD_V1;

import java.util.ArrayList;
import java.util.List;

public class RideSharingAppService {
	//Matching Service
	private List<Driver>drivers=new ArrayList<>();;
	private List<Passenger>passengers=new ArrayList<>();

	//methods to add drivers and passengers
	public void addDriver(Driver driver)
	{
		drivers.add(driver);
	}
	
	public void addPaassenger(Passenger passenger)
	{
		passengers.add(passenger);
	}
	
	//Booking Ride
	public void BookRide(Passenger passenger,double distance)
	{
		//corner cases
		if(drivers.isEmpty())
		{
			System.out.println("No drivers Available for "+passenger.getName());
			return;
		}
		//hard-coded assignment logic 
		//find the nearest driver
		
		Driver assignedDriver=null;
		double minDistance=Double.MAX_VALUE;
		
		for(Driver driver:drivers)
		{
			double currentDriverDistance=calcDistance(driver.getLocation(),passenger.getLocation());
			if(currentDriverDistance<minDistance)
			{
				minDistance=currentDriverDistance;
				assignedDriver=driver;
			}
		}
		//fare calculation
		double expectedFare=calcFare(assignedDriver.getVehicle(),distance);
		
		//Track the driver State (Booked/Free)
		//Do it yourself TODO
		
		//show the driver and Fare to the passenger
		System.out.println("Ride Booked for "+passenger.getName()+" with this driver "+assignedDriver.getName()+" with Expected Fare "+expectedFare);
		System.out.println("Driver is on the way "+assignedDriver.getName());
	}

	private double calcFare(Vehicle vehicle, double distance) {
		if(vehicle.getType().equalsIgnoreCase("car"))
		{
			return distance*20;
		}
		if(vehicle.getType().equalsIgnoreCase("bike"))
		{
			return distance*10;
		}
		else
		return distance*8;
	}

	private double calcDistance(Location one, Location two) {
		// Euclidean Distance
		double dx=one.getLatitude()-two.getLatitude();
		double dy=one.getLongitude()-two.getLongitude();
		return Math.sqrt((dx*dx) + (dy*dy));
	}
}
