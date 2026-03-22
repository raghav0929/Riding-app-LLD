package RidingAppLLD_V2;


public interface FareStrategy {

	double calcfare(Vehicle vehicle, double distance);
}

class StandardFareStrategy implements FareStrategy{

	@Override
	public double calcfare(Vehicle vehicle, double distance) {
		
		return vehicle.getFarePerKm()*distance;
	}
	
}

class SharedFareStrategy implements FareStrategy{
	
	@Override
	public double calcfare(Vehicle vehicle, double distance) {
		
		return vehicle.getFarePerKm()*distance*.50;
	}
	
}

class LuxuryFareStrategy implements FareStrategy{
	
	@Override
	public double calcfare(Vehicle vehicle, double distance) {
		
		return vehicle.getFarePerKm()*distance*1.50;
	}
	
}
