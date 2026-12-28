/* Name: Michelle Dzidzor Borlor-Boatrie 
 * Student ID: 22494970 
 * Question: Question 2 - Inheritance (Trotro Subclass) 
 */ 

public class Trotro extends Vehicle{
	private String route;

	public Trotro(String registrationNumber, int capacity, double baseFare, String route){
		super(registrationNumber, capacity, baseFare);
		this.route = route;
	}
	public String getRoute(){
		return route;
	}
	@Override
	public double calculateFare(double distanceKm){
		return baseFare + (0.80 * distanceKm);
	}
	@Override
	public String getDetails(){
		return super.getDetails() + "| Route: " + route;
	}
}