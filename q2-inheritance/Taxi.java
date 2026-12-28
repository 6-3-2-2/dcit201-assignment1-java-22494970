/* Name: Michelle Dzidzor Borlor-Boatrie 
 * Student ID: 22494970 
 * Question: Question 2 - Inheritance (Taxi Subclass) 
 */

public class Taxi extends Vehicle{
	private boolean airConditioned;

	public Taxi(String registrationNumber, double baseFare, boolean airConditioned){
		super(registrationNumber, 4, baseFare);
		this.airConditioned = airConditioned;
	}
	public boolean isAirConditioned(){
		return airConditioned;
	}
	@Override
	public double calculateFare(double distanceKm){
		double standardFare = super.calculateFare(distanceKm);
		return airConditioned ? standardFare * 1.20 : standardFare;
	}
	@Override public String getDetails(){
		return super.getDetails() + "| A/C: " + (airConditioned ? "Yes" : "No");
	}
}