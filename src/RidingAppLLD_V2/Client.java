package RidingAppLLD_V2;



public class Client {

public static void main(String[] args) {
		
		//create locations
		Location loc1 =new Location(12.61,13.62);
		Location loc2 =new Location(22.61,23.62);
		Location loc3 =new Location(42.61,73.62);
		
		//create Vehicles
		Vehicle vehicle1=new Car("ABC123");
		Vehicle vehicle2=new Bike("BCX864");
		
		//Create Drivers
		Driver driver1=new Driver("Alice","abc@gmail.com",loc1,vehicle1);
		Driver driver2=new Driver("Bob","csv@email.com",loc3,vehicle2);
		
		//Create passenger and test
		Passenger passenger1=new Passenger("raghav","raghavspb12@gmail.com", loc3); 
		
		RideMatchingService app=new RideMatchingService();
		
		//add drivers
		app.addDriver(driver1);
		app.addDriver(driver2);
		
		app.RequestRide(passenger1, 10, new StandardFareStrategy());
		}
}
