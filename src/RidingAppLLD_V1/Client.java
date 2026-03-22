package RidingAppLLD_V1;

public class Client {

	public static void main(String[] args) {
		
		//create locations
		Location loc1 =new Location(12.61,13.62);
		Location loc2 =new Location(22.61,23.62);
		Location loc3 =new Location(42.61,73.62);
		
		//create Vehicles
		Vehicle vehicle1=new Vehicle("ABC123","car");
		Vehicle vehicle2=new Vehicle("BCX864","bike");
		
		//Create Drivers
		Driver driver1=new Driver("Alice",loc1,vehicle1);
		Driver driver2=new Driver("Bob",loc3,vehicle2);
		
		//Create passenger and test
		Passenger passenger1=new Passenger("raghav", loc1); 
		Passenger passenger2=new Passenger("Rahul", loc3); 
		Passenger passenger3=new Passenger("Sagar", loc2); 
		
		RideSharingAppService app=new RideSharingAppService();
		
		app.addDriver(driver1);
		app.addDriver(driver2);
		
		app.addPaassenger(passenger1);
		app.addPaassenger(passenger2);
		app.addPaassenger(passenger3);
		
		//Book the ride
		
		app.BookRide(passenger1, 10);
		app.BookRide(passenger2, 10);
		app.BookRide(passenger2, 10);
	}
	
}
