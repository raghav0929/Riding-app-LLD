package RidingAppLLD_V2;

public class Passenger extends User {

	public Passenger(String name, String email, Location location) {
		super(name, email, location);
		// TODO Auto-generated constructor stub
	}

	public void notify(String msg)
	{
		System.out.println("Passengers "+msg);
	}
}
