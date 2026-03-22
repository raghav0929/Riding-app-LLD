package RidingAppLLD_V2;

import java.util.ArrayList;
import java.util.List;


public class RideMatchingService {

	//Matching Service
		private List<Driver>availableDrivers=new ArrayList<>();;
		private List<Passenger>passengers=new ArrayList<>();

		//methods to add drivers and passengers
		public void addDriver(Driver driver)
		{
			availableDrivers.add(driver);
		}
		
		public void addPaassenger(Passenger passenger)
		{
			passengers.add(passenger);
		}
		
		public void RequestRide(Passenger passenger,double distance,FareStrategy fareStrategy)
		{
			if(availableDrivers.isEmpty())
			{
				passenger.notify("No Drivers are Available");
				return;
			}
			
			//find nearest driver available
			
			Driver nearestDriver=findNearestDriver(passenger.getLocation());

			availableDrivers.remove(nearestDriver);
			
			Ride ride=new Ride(nearestDriver,passenger,distance,fareStrategy);
			ride.calcFare();
			
			//Notify the users
			passenger.notify("Ride is scheduled successfully with Fare "+ride.getFare());
			nearestDriver.notify("You have a new Ride for "+ride.getFare());
			
			//change the status of Ride
			ride.updateStatus(RideStatus.ONGOING);
			
			
			//Change status of ride after finishing
			ride.updateStatus(RideStatus.COMPLETED);
			availableDrivers.add(nearestDriver);
			return;
		}

		private Driver findNearestDriver(Location loc) {
			Driver assignedDriver=null;
			double minDistance=Double.MAX_VALUE;
			
			for(Driver driver:availableDrivers)
			{
				double currentDriverDistance=loc.calcDistance(driver.getLocation());
				if(currentDriverDistance<minDistance)
				{
					minDistance=currentDriverDistance;
					assignedDriver=driver;
				}
			}
			return assignedDriver;
		}
		
}
